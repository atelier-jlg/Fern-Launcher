package com.atelierjlg.fern

import android.content.Intent
import android.content.pm.LauncherApps
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.drawable.toBitmap
import com.atelierjlg.fern.apps.Links
import com.atelierjlg.fern.data.ConfigStore
import com.atelierjlg.fern.data.WebLinks
import com.atelierjlg.fern.ui.common.LinkDialog
import com.atelierjlg.fern.ui.theme.FernTheme
import com.atelierjlg.fern.ui.theme.toFernColors

/**
 * La petite fenêtre « Ajouter à Fern », par-dessus l'appli qui la demande. Deux cas :
 *
 * 1. **Une PWA ou un raccourci** : dans Firefox, menu ⋮ → « Installer » / « Ajouter à l'écran
 *    d'accueil ». Firefox demande à l'écran d'accueil (Fern) d'« épingler un raccourci » ;
 *    sans cette fenêtre, la demande n'aboutissait nulle part.
 * 2. **Une page partagée** : dans Firefox (ou ailleurs), Partager → Fern. On garde l'adresse
 *    et le titre de la page.
 *
 * Le lien arrive dans le tiroir ; appui long → « Ajouter à… » pour le poser sur l'accueil.
 */
class AddToFernActivity : ComponentActivity() {

    private val note = "Il arrive dans le tiroir · appui long → « Ajouter à… » pour le poser sur l'accueil."

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val colors = ConfigStore.get(this).config.value.effectiveTheme.colors.toFernColors()
        when (intent?.action) {
            LauncherApps.ACTION_CONFIRM_PIN_SHORTCUT -> showPinRequest(colors)
            Intent.ACTION_SEND -> showSharedPage(colors)
            else -> finish()
        }
    }

    /** Une appli (Firefox) propose un raccourci épinglé : on le montre, Jules confirme. */
    private fun showPinRequest(colors: com.atelierjlg.fern.ui.theme.FernColors) {
        val launcherApps = getSystemService(LauncherApps::class.java)
        val request = runCatching { launcherApps.getPinItemRequest(intent) }.getOrNull()
        val info = request?.shortcutInfo
        if (request == null || !request.isValid || request.requestType != LauncherApps.PinItemRequest.REQUEST_TYPE_SHORTCUT || info == null) {
            // Les demandes de widget passent par le mode édition de Fern ; le reste est ignoré.
            finish()
            return
        }
        val icon = runCatching { launcherApps.getShortcutIconDrawable(info, resources.displayMetrics.densityDpi) }
            .getOrNull()?.let { runCatching { it.toBitmap(192, 192).asImageBitmap() }.getOrNull() }
        val label = (info.shortLabel ?: info.longLabel ?: "").toString()
        val url = info.intent?.dataString?.takeIf { it.startsWith("http") }.orEmpty()
        setContent {
            FernTheme(colors = remember { colors }) {
                LinkDialog(
                    title = "Ajouter à Fern",
                    initialLabel = label,
                    initialUrl = url,
                    initialSiteIcon = true,
                    urlEditable = false,
                    icon = icon,
                    note = note,
                    confirmLabel = "Ajouter",
                    onConfirm = { name, _, siteIcon ->
                        // accept() dit à Firefox que le raccourci est bien épinglé chez nous.
                        val accepted = runCatching { request.isValid && request.accept() }.getOrDefault(false)
                        if (accepted) {
                            val link = Links.addPinned(this, info, name, siteIcon)
                            toast("« ${link.label} » ajouté au tiroir de Fern")
                        } else {
                            toast("La demande a expiré · réessaie depuis Firefox")
                        }
                        finish()
                    },
                    onDismiss = { finish() },
                )
            }
        }
    }

    /** « Partager → Fern » : une page web à garder comme lien. */
    private fun showSharedPage(colors: com.atelierjlg.fern.ui.theme.FernColors) {
        val text = intent.getStringExtra(Intent.EXTRA_TEXT)
        val url = WebLinks.findUrl(text)
        if (url == null) {
            toast("Pas de lien web à ajouter")
            finish()
            return
        }
        val title = intent.getStringExtra(Intent.EXTRA_SUBJECT) ?: intent.getStringExtra(Intent.EXTRA_TITLE)
        setContent {
            FernTheme(colors = remember { colors }) {
                LinkDialog(
                    title = "Ajouter à Fern",
                    initialLabel = WebLinks.labelFrom(title, url),
                    initialUrl = url,
                    initialSiteIcon = true,
                    note = note,
                    confirmLabel = "Ajouter",
                    onConfirm = { name, address, siteIcon ->
                        val link = Links.add(this, name, address, siteIcon)
                        toast(if (link != null) "« ${link.label} » ajouté au tiroir de Fern" else "Ce n'est pas une adresse web")
                        finish()
                    },
                    onDismiss = { finish() },
                )
            }
        }
    }

    private fun toast(message: String) = Toast.makeText(applicationContext, message, Toast.LENGTH_SHORT).show()
}
