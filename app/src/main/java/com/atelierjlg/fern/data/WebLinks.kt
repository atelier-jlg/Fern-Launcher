package com.atelierjlg.fern.data

import java.net.URI

/*
 * Les liens web et PWA : petites fonctions pures (testées dans WebLinksTest).
 *
 * Un lien se range comme une appli, avec une clé à lui : `lien:<id>`.
 * (Les vraies applis ont des clés comme `com.exemple/.Main@0`, jamais de « : » au début.)
 */

const val LINK_PREFIX = "lien:"

fun linkKey(id: String) = LINK_PREFIX + id

/** L'identifiant du lien caché dans une clé, ou null si c'est une appli. */
fun linkIdOf(key: String?): String? = key?.takeIf { it.startsWith(LINK_PREFIX) }?.removePrefix(LINK_PREFIX)

object WebLinks {
    private val urlInText = Regex("""https?://[^\s"'<>]+""", RegexOption.IGNORE_CASE)

    /**
     * Rend une adresse propre, ou null si ce n'en est pas une.
     * « leboncoin.fr » → « https://leboncoin.fr » ; « http://… » et « https://… » restent tels quels.
     */
    fun normalizeUrl(input: String): String? {
        val text = input.trim()
        if (text.isEmpty() || text.any { it.isWhitespace() }) return null
        val withScheme = if (Regex("^[a-zA-Z][a-zA-Z0-9+.-]*://").containsMatchIn(text)) text else "https://$text"
        val uri = runCatching { URI(withScheme) }.getOrNull() ?: return null
        val scheme = uri.scheme?.lowercase() ?: return null
        if (scheme != "http" && scheme != "https") return null
        val host = uri.host ?: return null
        // Un nom d'hôte sans point (« bonjour ») n'est sûrement pas une adresse, sauf « localhost ».
        if ('.' !in host && host != "localhost") return null
        return withScheme
    }

    /** La première adresse trouvée dans un texte partagé (« Regarde ça https://… »). */
    fun findUrl(text: String?): String? =
        text?.let { urlInText.find(it)?.value?.trimEnd('.', ',', ')', ';', '!', '?') }

    /** Un nom par défaut tiré de l'adresse : « https://www.leboncoin.fr/x » → « Leboncoin ». */
    fun defaultLabel(url: String): String {
        val host = runCatching { URI(url).host }.getOrNull() ?: return url
        val parts = host.removePrefix("www.").removePrefix("m.").split('.')
        val main = if (parts.size >= 2) parts[parts.size - 2] else parts.first()
        return main.replaceFirstChar { it.uppercase() }
    }

    /** Un nom propre : le titre de la page s'il y en a un (sans « - Mon site » trop long), sinon l'adresse. */
    fun labelFrom(title: String?, url: String): String {
        val clean = title?.trim()?.takeIf { it.isNotEmpty() && findUrl(it) != it } ?: return defaultLabel(url)
        return if (clean.length > 30) defaultLabel(url) else clean
    }

    private val linkTag = Regex("""<link\b[^>]*>""", RegexOption.IGNORE_CASE)
    private fun attr(tag: String, name: String): String? =
        Regex("""\b$name\s*=\s*("([^"]*)"|'([^']*)'|([^\s>]+))""", RegexOption.IGNORE_CASE).find(tag)
            ?.let { m -> m.groups[2]?.value ?: m.groups[3]?.value ?: m.groups[4]?.value }

    /**
     * Les icônes possibles d'une page, de la meilleure à la moins bonne :
     * les « apple-touch-icon » (souvent 180 px), puis les icônes par taille décroissante,
     * et enfin /favicon.ico. Les SVG sont écartés (Android ne sait pas les décoder simplement).
     */
    fun iconCandidates(html: String, pageUrl: String): List<String> {
        val base = runCatching { URI(pageUrl) }.getOrNull() ?: return emptyList()
        data class Icon(val url: String, val score: Int)
        val found = linkTag.findAll(html).mapNotNull { m ->
            val tag = m.value
            val rel = attr(tag, "rel")?.lowercase() ?: return@mapNotNull null
            if ("icon" !in rel) return@mapNotNull null
            if ("mask-icon" in rel) return@mapNotNull null
            val href = attr(tag, "href")?.replace("&amp;", "&")?.trim()?.takeIf { it.isNotEmpty() } ?: return@mapNotNull null
            if (href.startsWith("data:")) return@mapNotNull null
            val resolved = runCatching { base.resolve(href).toString() }.getOrNull() ?: return@mapNotNull null
            if (resolved.substringBefore('?').endsWith(".svg", ignoreCase = true) || attr(tag, "type")?.contains("svg") == true) {
                return@mapNotNull null
            }
            val size = attr(tag, "sizes")?.lowercase()?.split(' ')
                ?.mapNotNull { it.substringBefore('x').toIntOrNull() }?.maxOrNull()
            val score = when {
                "apple-touch-icon" in rel -> 1000 + (size ?: 180)
                else -> size ?: 32
            }
            Icon(resolved, score)
        }.toList()
        val favicon = base.resolve("/favicon.ico").toString()
        return (found.sortedByDescending { it.score }.map { it.url } + favicon).distinct()
    }
}
