package com.atelierjlg.fern.apps

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.LauncherActivityInfo
import android.content.pm.LauncherApps
import android.graphics.Rect
import android.graphics.Bitmap
import android.graphics.drawable.AdaptiveIconDrawable
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.UserHandle
import android.os.UserManager
import android.util.Log
import android.widget.Toast
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import com.atelierjlg.fern.data.Family
import com.atelierjlg.fern.data.IconMode
import com.atelierjlg.fern.data.IconSettings
import com.atelierjlg.fern.data.WebLink
import com.atelierjlg.fern.data.linkKey
import android.content.ComponentName
import android.content.pm.ShortcutInfo
import android.os.Process
import androidx.core.graphics.drawable.toBitmap
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.Collator
import java.util.Locale
import kotlin.math.roundToInt

/**
 * Tient à jour la liste des applis installées et sait les lancer.
 *
 * On passe par `LauncherApps`, le service Android prévu pour les lanceurs :
 * il gère les profils (perso / travail) et nous prévient à chaque installation,
 * désinstallation ou mise à jour.
 *
 * `apps` est un StateFlow : une valeur observable. L'interface se redessine
 * toute seule quand la liste change (un peu comme une variable réactive en JS).
 */
class AppRepository(private val context: Context) {

    private val launcherApps = context.getSystemService(LauncherApps::class.java)
    private val userManager = context.getSystemService(UserManager::class.java)
    private val iconSizePx = (56 * context.resources.displayMetrics.density).roundToInt()
    private val collator = Collator.getInstance(Locale.FRENCH).apply { strength = Collator.PRIMARY }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var refreshJob: Job? = null

    val iconPacks = IconPackManager(context)

    /** Réglages d'icônes en cours ; les changer recharge la liste. */
    @Volatile
    private var iconSettings = IconSettings()

    fun setIconSettings(settings: IconSettings) {
        if (settings == iconSettings) return
        iconSettings = settings
        refresh()
    }

    /** Les liens web et PWA de la configuration ; les changer recharge la liste. */
    @Volatile
    private var links: List<WebLink> = emptyList()

    fun setLinks(list: List<WebLink>) {
        if (list == links) return
        links = list
        refresh()
    }

    private val _apps = MutableStateFlow<List<AppEntry>>(emptyList())
    val apps: StateFlow<List<AppEntry>> = _apps.asStateFlow()

    /** Android nous appelle ici quand une appli bouge. */
    private val callback = object : LauncherApps.Callback() {
        override fun onPackageAdded(packageName: String, user: UserHandle) = refresh()
        override fun onPackageRemoved(packageName: String, user: UserHandle) = refresh()
        override fun onPackageChanged(packageName: String, user: UserHandle) = refresh()
        override fun onPackagesAvailable(packageNames: Array<out String>, user: UserHandle, replacing: Boolean) = refresh()
        override fun onPackagesUnavailable(packageNames: Array<out String>, user: UserHandle, replacing: Boolean) = refresh()
    }

    fun start() {
        launcherApps.registerCallback(callback, Handler(Looper.getMainLooper()))
        refresh()
    }

    fun stop() {
        launcherApps.unregisterCallback(callback)
        scope.cancel()
    }

    /**
     * Recharge la liste en arrière-plan. Si plusieurs événements arrivent d'un coup
     * (mise à jour de 10 applis), on attend un peu pour ne recharger qu'une fois.
     */
    fun refresh() {
        refreshJob?.cancel()
        refreshJob = scope.launch {
            delay(150)
            _apps.value = loadApps()
        }
    }

    private fun loadApps(): List<AppEntry> {
        val self = context.packageName
        val settings = iconSettings
        // Un pack vient peut-être d'être installé ou mis à jour : on relit les packs.
        iconPacks.clearCache()
        val pack = settings.packPackage?.takeIf { settings.mode == IconMode.Pack }?.let { iconPacks.load(it) }
        val glyphs = if (settings.mode == IconMode.Plaques) {
            (settings.glyphPackage ?: iconPacks.findArcticons())?.let { iconPacks.load(it) }
        } else {
            null
        }
        return userManager.userProfiles
            .flatMap { user ->
                // Un profil verrouillé (espace privé, profil travail en pause) peut refuser.
                runCatching { launcherApps.getActivityList(null, user) }.getOrDefault(emptyList())
            }
            .filter { it.componentName.packageName != self }
            .mapNotNull { info -> runCatching { info.toEntry(pack, glyphs) }.getOrNull() }
            .plus(links.mapNotNull { link -> runCatching { link.toEntry(settings) }.getOrNull() })
            .sortedWith(compareBy(collator) { it.label })
    }

    // ─── Liens web et PWA ───────────────────────────────────────────────────

    /** Un lien se range comme une appli : même liste, même icône ronde, famille « Dehors, maison & web ». */
    private fun WebLink.toEntry(settings: IconSettings): AppEntry {
        val user = if (isShortcut) userManager.getUserForSerialNumber(userSerial) ?: Process.myUserHandle() else Process.myUserHandle()
        // L'icône gardée par Fern ; pour une PWA ajoutée avant, on la redemande à Android.
        var bitmap = LinkIcons.load(context, id)
        if (bitmap == null && isShortcut) {
            shortcutInfo(this, user)?.let { info ->
                runCatching { launcherApps.getShortcutIconDrawable(info, context.resources.displayMetrics.densityDpi) }
                    .getOrNull()?.let { LinkIcons.save(context, id, it) }
            }
            bitmap = LinkIcons.load(context, id)
        }
        val icon = bitmap?.let { Bitmap.createScaledBitmap(it, iconSizePx, iconSizePx, true) }
            ?: LinkIcons.letterIcon(label, iconSizePx)
        return AppEntry(
            label = label,
            packageName = shortcutPackage ?: "web",
            // Pas de vrai écran à ouvrir : un nom fictif, unique, pour que tout le reste fonctionne.
            component = ComponentName(shortcutPackage ?: "web", linkKey(id)),
            user = user,
            icon = icon.asImageBitmap(),
            key = linkKey(id),
            family = Family.Dehors,
            kind = if (isShortcut) EntryKind.Shortcut else EntryKind.Link,
            linkId = id,
            url = url.ifEmpty { null },
            roundIcon = siteIcon && bitmap != null && settings.mode == IconMode.Plaques,
        )
    }

    /** Les infos d'un raccourci épinglé (null si l'appli l'a retiré, ou si Fern n'est pas l'accueil). */
    private fun shortcutInfo(link: WebLink, user: UserHandle): ShortcutInfo? = runCatching {
        if (!launcherApps.hasShortcutHostPermission()) return null
        val query = LauncherApps.ShortcutQuery()
            .setPackage(link.shortcutPackage)
            .setShortcutIds(listOfNotNull(link.shortcutId))
            .setQueryFlags(LauncherApps.ShortcutQuery.FLAG_MATCH_PINNED)
        launcherApps.getShortcuts(query, user)?.firstOrNull()
    }.getOrNull()

    /** Ouvre un raccourci épinglé (une PWA de Firefox par exemple). */
    fun launchShortcut(app: AppEntry, link: WebLink, sourceBounds: Rect? = null) {
        val pkg = link.shortcutPackage ?: return
        val id = link.shortcutId ?: return
        try {
            launcherApps.startShortcut(pkg, id, sourceBounds, null, app.user)
        } catch (e: Exception) {
            // Raccourci retiré par l'appli, appli désinstallée, ou Fern n'est pas l'écran d'accueil.
            Log.w(TAG, "Impossible d'ouvrir le raccourci $pkg/$id", e)
            val why = if (!launcherApps.hasShortcutHostPermission()) " · Fern doit être l'écran d'accueil" else ""
            Toast.makeText(context, "Impossible d'ouvrir ${app.label}$why", Toast.LENGTH_LONG).show()
        }
    }

    /** On retire une PWA de Fern : on prévient Android qu'elle n'est plus épinglée. */
    fun unpinShortcut(link: WebLink) {
        val pkg = link.shortcutPackage ?: return
        val user = userManager.getUserForSerialNumber(link.userSerial) ?: Process.myUserHandle()
        runCatching {
            if (!launcherApps.hasShortcutHostPermission()) return
            val query = LauncherApps.ShortcutQuery().setPackage(pkg).setQueryFlags(LauncherApps.ShortcutQuery.FLAG_MATCH_PINNED)
            val remaining = launcherApps.getShortcuts(query, user).orEmpty().map { it.id }.filter { it != link.shortcutId }
            launcherApps.pinShortcuts(pkg, remaining, user)
        }.onFailure { Log.w(TAG, "Désépinglage impossible pour $pkg", it) }
    }

    private fun LauncherActivityInfo.toEntry(pack: IconPack?, glyphs: IconPack?): AppEntry {
        val appInfo = applicationInfo
        val isSystem = appInfo.flags and ApplicationInfo.FLAG_SYSTEM != 0
        // Icône : celle du pack choisi si elle existe, sinon l'icône d'origine.
        // getBadgedIcon ajoute la petite mallette sur les applis du profil travail.
        val iconDrawable = pack?.drawableFor(componentName) ?: getBadgedIcon(0)
        return AppEntry(
            label = label.toString(),
            packageName = componentName.packageName,
            component = componentName,
            user = user,
            icon = iconDrawable.toBitmap(iconSizePx, iconSizePx).asImageBitmap(),
            key = appKey(componentName, userManager.getSerialNumberForUser(user)),
            glyph = if (iconSettings.mode == IconMode.Plaques) glyphFor(this, glyphs) else null,
            family = FamilyClassifier.classify(componentName.packageName, label.toString(), appInfo.category, isSystem),
        )
    }

    /**
     * Le picto blanc d'une appli pour sa plaque : d'abord Arcticons,
     * sinon l'icône « monochrome » qu'Android 13+ fournit pour beaucoup d'applis.
     */
    private fun glyphFor(info: LauncherActivityInfo, glyphs: IconPack?): ImageBitmap? {
        glyphs?.drawableFor(info.componentName)?.let { fromPack ->
            return runCatching { fromPack.toBitmap(iconSizePx, iconSizePx).asImageBitmap() }.getOrNull()
        }
        if (Build.VERSION.SDK_INT < 33) return null
        val monochrome = (info.getIcon(0) as? AdaptiveIconDrawable)?.monochrome ?: return null
        // Les icônes adaptatives ont une grande marge : on ne garde que le centre (2/3).
        return runCatching {
            val full = monochrome.toBitmap(iconSizePx, iconSizePx)
            val margin = iconSizePx / 6
            Bitmap.createBitmap(full, margin, margin, iconSizePx - 2 * margin, iconSizePx - 2 * margin).asImageBitmap()
        }.getOrNull()
    }

    // ─── Actions ────────────────────────────────────────────────────────────

    fun launch(app: AppEntry, sourceBounds: Rect? = null) {
        try {
            launcherApps.startMainActivity(app.component, app.user, sourceBounds, null)
        } catch (e: Exception) {
            // L'appli vient d'être désinstallée, ou elle est désactivée.
            Log.w(TAG, "Impossible de lancer ${app.component}", e)
            Toast.makeText(context, "Impossible d'ouvrir ${app.label}", Toast.LENGTH_SHORT).show()
            refresh()
        }
    }

    fun openAppInfo(app: AppEntry) {
        runCatching { launcherApps.startAppDetailsActivity(app.component, app.user, null, null) }
            .onFailure { Log.w(TAG, "Infos indisponibles pour ${app.component}", it) }
    }

    fun uninstall(app: AppEntry) {
        val intent = Intent(Intent.ACTION_DELETE, Uri.fromParts("package", app.packageName, null))
            .putExtra(Intent.EXTRA_USER, app.user)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        try {
            context.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(context, "Désinstallation impossible", Toast.LENGTH_SHORT).show()
        }
    }

    private companion object {
        const val TAG = "FernApps"
    }
}
