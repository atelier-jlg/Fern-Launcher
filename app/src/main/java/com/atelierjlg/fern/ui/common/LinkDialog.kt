package com.atelierjlg.fern.ui.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.atelierjlg.fern.data.WebLinks
import com.atelierjlg.fern.ui.theme.Fern

/**
 * La fenêtre pour créer ou modifier un lien web (ou une PWA) : son nom, son adresse,
 * et le style d'icône (icône du site, ou plaque Fern avec l'initiale).
 *
 * `urlEditable = false` pour une PWA : son adresse appartient à Firefox, on ne la change pas.
 */
@Composable
fun LinkDialog(
    title: String,
    initialLabel: String = "",
    initialUrl: String = "",
    initialSiteIcon: Boolean = true,
    urlEditable: Boolean = true,
    icon: ImageBitmap? = null,
    note: String? = null,
    confirmLabel: String = "Valider",
    onConfirm: (label: String, url: String, siteIcon: Boolean) -> Unit,
    onDelete: (() -> Unit)? = null,
    onDismiss: () -> Unit,
) {
    var label by remember { mutableStateOf(initialLabel) }
    var url by remember { mutableStateOf(initialUrl) }
    var siteIcon by remember { mutableStateOf(initialSiteIcon) }
    var showError by remember { mutableStateOf(false) }
    val valid = !urlEditable || WebLinks.normalizeUrl(url) != null

    fun confirm() {
        if (!valid) {
            showError = true
            return
        }
        onConfirm(label, url, siteIcon)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                if (icon != null) {
                    Image(bitmap = icon, contentDescription = null, modifier = Modifier.size(56.dp).clip(CircleShape))
                }
                if (urlEditable) {
                    OutlinedTextField(
                        value = url,
                        onValueChange = { url = it; showError = false },
                        label = { Text("Adresse") },
                        placeholder = { Text("exemple.fr") },
                        singleLine = true,
                        isError = showError,
                        supportingText = { if (showError) Text("Ce n'est pas une adresse web") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Next),
                        modifier = Modifier.fillMaxWidth(),
                    )
                } else if (initialUrl.isNotEmpty()) {
                    Text(initialUrl, style = Fern.type.nomApp, color = Fern.colors.lichen, maxLines = 2)
                }
                OutlinedTextField(
                    value = label,
                    onValueChange = { label = it },
                    label = { Text("Nom") },
                    placeholder = { Text(WebLinks.normalizeUrl(url)?.let { WebLinks.defaultLabel(it) } ?: "Nom affiché") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    modifier = Modifier.fillMaxWidth(),
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth().clickable { siteIcon = !siteIcon },
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("Icône du site", style = Fern.type.corps)
                        Text(
                            "Sinon : une plaque Fern avec l'initiale, comme tes applis",
                            style = Fern.type.nomApp,
                            color = Fern.colors.lichen,
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Switch(
                        checked = siteIcon,
                        onCheckedChange = { siteIcon = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Fern.colors.nuit,
                            checkedTrackColor = Fern.colors.pistache,
                            uncheckedThumbColor = Fern.colors.lichen,
                            uncheckedTrackColor = Fern.colors.lierre,
                        ),
                    )
                }
                if (note != null) Text(note, style = Fern.type.nomApp, color = Fern.colors.lichen)
            }
        },
        confirmButton = { TextButton(onClick = { confirm() }) { Text(confirmLabel) } },
        dismissButton = {
            Row {
                if (onDelete != null) TextButton(onClick = onDelete) { Text("Supprimer", color = Fern.colors.roseCarmin) }
                TextButton(onClick = onDismiss) { Text("Annuler") }
            }
        },
    )
}
