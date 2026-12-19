package com.atelierjlg.fern.apps

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import androidx.core.graphics.drawable.toBitmap
import com.atelierjlg.fern.data.Family
import com.atelierjlg.fern.data.WebLinks
import java.io.ByteArrayOutputStream
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

/**
 * Les icônes des liens web et des PWA, rangées dans le dossier privé `liens/` (une image PNG par lien).
 *
 * Pour un lien tapé à la main, Fern va chercher l'icône du site une fois (comme un navigateur
 * qui affiche le petit logo d'un onglet), puis la garde. Pour une PWA, c'est l'icône donnée par Firefox.
 */
object LinkIcons {
    private const val DIR = "liens"
    /** Taille de l'image gardée (assez pour un bel affichage, sans gaspiller de place). */
    private const val SIZE = 192
    private const val USER_AGENT = "Mozilla/5.0 (Android 15; Mobile; rv:133.0) Gecko/133.0 Firefox/133.0"

    fun file(context: Context, id: String) = File(File(context.filesDir, DIR).apply { mkdirs() }, "$id.png")

    fun load(context: Context, id: String): Bitmap? =
        file(context, id).takeIf { it.exists() }?.let { runCatching { BitmapFactory.decodeFile(it.path) }.getOrNull() }

    fun delete(context: Context, id: String) {
        file(context, id).delete()
    }

    fun save(context: Context, id: String, drawable: Drawable): Boolean =
        runCatching { save(context, id, drawable.toBitmap(SIZE, SIZE)) }.getOrDefault(false)

    /** Enregistre l'icône, recentrée dans un carré de 192 px (sans la déformer). */
    fun save(context: Context, id: String, source: Bitmap): Boolean = runCatching {
        val square = Bitmap.createBitmap(SIZE, SIZE, Bitmap.Config.ARGB_8888)
        val scale = minOf(SIZE.toFloat() / source.width, SIZE.toFloat() / source.height)
        val w = source.width * scale
        val h = source.height * scale
        val target = RectF((SIZE - w) / 2f, (SIZE - h) / 2f, (SIZE + w) / 2f, (SIZE + h) / 2f)
        Canvas(square).drawBitmap(source, null, target, Paint(Paint.FILTER_BITMAP_FLAG or Paint.ANTI_ALIAS_FLAG))
        val out = file(context, id)
        val tmp = File(out.path + ".tmp")
        tmp.outputStream().use { square.compress(Bitmap.CompressFormat.PNG, 100, it) }
        tmp.renameTo(out)
    }.getOrDefault(false)

    /**
     * Une icône de secours : un rond olive (famille « Dehors, maison & web ») avec l'initiale,
     * pour les modes « icônes d'origine » et « pack ».
     */
    fun letterIcon(label: String, sizePx: Int): Bitmap {
        val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val plate = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = android.graphics.Color.parseColor(Family.Dehors.plate) }
        canvas.drawCircle(sizePx / 2f, sizePx / 2f, sizePx / 2f, plate)
        val text = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = android.graphics.Color.parseColor(Family.Dehors.trait)
            textSize = sizePx * 0.45f
            typeface = Typeface.DEFAULT_BOLD
            textAlign = Paint.Align.CENTER
        }
        val letter = label.trim().take(1).uppercase().ifEmpty { "?" }
        val bounds = Rect()
        text.getTextBounds(letter, 0, letter.length, bounds)
        canvas.drawText(letter, sizePx / 2f, sizePx / 2f + bounds.height() / 2f, text)
        return bitmap
    }

    /**
     * Va chercher l'icône d'un site (réseau : à appeler hors du fil principal).
     * On lit la page, on essaie les icônes annoncées de la plus grande à la plus petite, puis /favicon.ico.
     */
    fun fetch(pageUrl: String): Bitmap? {
        val page = download(pageUrl, maxBytes = 512 * 1024)
        val html = page?.first?.let { runCatching { it.decodeToString() }.getOrNull() }.orEmpty()
        val candidates = WebLinks.iconCandidates(html, page?.second ?: pageUrl)
        var best: Bitmap? = null
        for (candidate in candidates.take(6)) {
            val bytes = download(candidate, maxBytes = 1024 * 1024)?.first ?: continue
            val bitmap = runCatching { BitmapFactory.decodeByteArray(bytes, 0, bytes.size) }.getOrNull() ?: continue
            if (bitmap.width >= 96) return bitmap
            if (best == null || bitmap.width > best.width) best = bitmap
        }
        return best?.takeIf { it.width >= 16 }
    }

    /** Télécharge au plus `maxBytes` octets ; rend le contenu et l'adresse finale (après redirections). */
    private fun download(address: String, maxBytes: Int): Pair<ByteArray, String>? {
        var current = address
        repeat(5) {
            val connection = runCatching { URL(current).openConnection() as HttpURLConnection }.getOrNull() ?: return null
            try {
                connection.connectTimeout = 8_000
                connection.readTimeout = 8_000
                connection.instanceFollowRedirects = false
                connection.setRequestProperty("User-Agent", USER_AGENT)
                connection.setRequestProperty("Accept-Language", "fr-FR,fr;q=0.9")
                val code = connection.responseCode
                if (code in 300..399) {
                    val location = connection.getHeaderField("Location") ?: return null
                    current = URL(URL(current), location).toString()
                    return@repeat
                }
                if (code !in 200..299) return null
                val out = ByteArrayOutputStream()
                connection.inputStream.use { input ->
                    val buffer = ByteArray(8192)
                    while (out.size() < maxBytes) {
                        val n = input.read(buffer)
                        if (n < 0) break
                        out.write(buffer, 0, n)
                    }
                }
                return out.toByteArray() to current
            } catch (e: Exception) {
                return null
            } finally {
                connection.disconnect()
            }
        }
        return null
    }
}
