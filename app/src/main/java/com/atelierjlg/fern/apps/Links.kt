package com.atelierjlg.fern.apps

import android.content.Context
import android.content.pm.LauncherApps
import android.content.pm.ShortcutInfo
import android.os.UserManager
import com.atelierjlg.fern.data.ConfigStore
import com.atelierjlg.fern.data.WebLink
import com.atelierjlg.fern.data.WebLinks
import com.atelierjlg.fern.data.addLink
import com.atelierjlg.fern.data.newId
import com.atelierjlg.fern.data.updateLink
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * Ajouter un lien web ou une PWA à Fern. Utilisé par l'accueil (Paramètres, sélecteur d'applis)
 * et par la petite fenêtre « Ajouter à Fern » (PWA installée depuis Firefox, page partagée).
 */
object Links {
    /** Les téléchargements d'icônes continuent même si l'écran qui les a lancés se ferme. */
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    /** Ajoute un lien tapé ou partagé. null si l'adresse n'en est pas une. */
    fun add(context: Context, label: String, address: String, siteIcon: Boolean = true): WebLink? {
        val url = WebLinks.normalizeUrl(address) ?: return null
        val link = WebLink(
            id = newId(),
            label = label.trim().ifEmpty { WebLinks.defaultLabel(url) },
            url = url,
            siteIcon = siteIcon,
        )
        ConfigStore.get(context).update { it.addLink(link) }
        fetchIcon(context, link.id, url)
        return link
    }

    /** Va chercher l'icône du site en arrière-plan ; la liste se recharge quand elle arrive. */
    fun fetchIcon(context: Context, id: String, url: String) {
        val app = context.applicationContext
        scope.launch {
            val bitmap = runCatching { LinkIcons.fetch(url) }.getOrNull() ?: return@launch
            if (LinkIcons.save(app, id, bitmap)) {
                ConfigStore.get(app).update { c -> c.updateLink(id) { it.copy(iconStamp = System.currentTimeMillis()) } }
            }
        }
    }

    /**
     * Garde un raccourci épinglé qu'une appli vient de proposer (PWA de Firefox…) :
     * son nom, d'où il vient, et son icône (enregistrée tout de suite, l'appli pourrait la changer).
     */
    fun addPinned(context: Context, info: ShortcutInfo, label: String? = null, siteIcon: Boolean = true): WebLink {
        val app = context.applicationContext
        val launcherApps = app.getSystemService(LauncherApps::class.java)
        val userManager = app.getSystemService(UserManager::class.java)
        val link = WebLink(
            id = newId(),
            label = label?.trim()?.takeIf { it.isNotEmpty() } ?: (info.shortLabel ?: info.longLabel ?: "Raccourci").toString(),
            url = info.intent?.dataString?.takeIf { it.startsWith("http") }.orEmpty(),
            shortcutPackage = info.`package`,
            shortcutId = info.id,
            userSerial = userManager.getSerialNumberForUser(info.userHandle),
            siteIcon = siteIcon,
        )
        runCatching { launcherApps.getShortcutIconDrawable(info, app.resources.displayMetrics.densityDpi) }
            .getOrNull()?.let { LinkIcons.save(app, link.id, it) }
        ConfigStore.get(app).update { it.addLink(link) }
        return link
    }
}
