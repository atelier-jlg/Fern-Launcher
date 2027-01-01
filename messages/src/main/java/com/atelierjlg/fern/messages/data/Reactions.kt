package com.atelierjlg.fern.messages.data

/**
 * Réactions reçues par SMS.
 *
 * Quand quelqu'un réagit à un message depuis Google Messages (RCS) ou un iPhone (iMessage)
 * alors que toi tu n'as « que » les SMS, son téléphone t'envoie la réaction sous forme de texte :
 *   ❤️ à « Bonne année !!! 🎉 »
 *   A réagi avec 😂 à “tu viens ce soir ?”
 *   A aimé “On se voit demain”            (iPhone, réactions classiques)
 *   Loved “Happy new year”                (téléphone réglé en anglais)
 *   A retiré ❤️ de « Bonne année »         (réaction enlevée)
 *
 * Ici on reconnaît ces textes (simple analyse, aucune connexion), puis on retrouve le message cité
 * dans la conversation. Si on le trouve, la bulle de réaction disparaît et l'emoji vient se poser
 * sous le message cité. Sinon, rien ne change : la bulle reste affichée telle quelle.
 *
 * Tout est pur (pas d'Android) : testé dans ReactionsTest.
 */
data class Reaction(
    /** L'emoji, ou null pour une réaction retirée dont on ne connaît pas l'emoji (« Removed a like »). */
    val emoji: String?,
    /** Le texte cité, tel qu'envoyé (parfois tronqué avec « … »). */
    val quoted: String,
    val removed: Boolean = false,
)

/** Une réaction posée sur un message. [sender] = "" pour toi, sinon le numéro. [index] = position du SMS de réaction. */
data class AppliedReaction(val emoji: String, val sender: String, val index: Int)

/** Résultat du rattachement : les SMS de réaction à cacher, et les réactions de chaque message cité. */
data class LinkedReactions(
    /** SMS de réaction rattaché (sa position) → message cité (sa position). Ceux-là ne s'affichent pas. */
    val targetOf: Map<Int, Int> = emptyMap(),
    /** Réactions en cours sur chaque message cité (après remplacements et retraits). */
    val onTarget: Map<Int, List<AppliedReaction>> = emptyMap(),
) {
    val hidden: Set<Int> get() = targetOf.keys
    val isEmpty get() = targetOf.isEmpty()
}

object Reactions {

    // Guillemets acceptés autour de la citation : « », " ", “ ”, „ “, ‘ ’.
    private const val OPEN = "[«\"“„‘]"
    private const val CLOSE = "[»\"”“’]"
    // Fin de phrase : la citation, puis rien (ou des espaces).
    private const val QUOTE = "\\s*$OPEN\\s*(.+?)\\s*$CLOSE\\s*$"

    /** Forme emoji : « ❤️ à "…" », « A réagi avec ❤️ à "…" », « Reacted ❤️ to "…" ». */
    private val withEmoji = Regex(
        "^\\s*(?:(?:a|elle a|il a)\\s+réagi\\s+(?:avec\\s+)?|reacted\\s+(?:with\\s+)?)?(\\S{1,24}?)\\s+(?:à|a|to)$QUOTE",
        setOf(RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL),
    )

    /** Forme retrait : « A retiré ❤️ de "…" », « Removed a heart from "…" », « A retiré un j'aime de "…" ». */
    private val removal = Regex(
        "^\\s*(?:a\\s+retiré|a\\s+supprimé|removed)\\s+(.{1,40}?)\\s+(?:de|d'|d’|à|from)$QUOTE",
        setOf(RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL),
    )

    /** Réactions classiques de l'iPhone, écrites en toutes lettres (français puis anglais). */
    private val words: List<Pair<Regex, String>> = listOf(
        "a aimé|liked" to "👍",
        "a adoré|loved" to "❤️",
        "n'a pas aimé|n’a pas aimé|a désapprouvé|disliked" to "👎",
        "a ri de|a ri à|a ri|laughed at" to "😂",
        "s'est exclamé(?:e)? (?:à propos de|sur)|s’est exclamé(?:e)? (?:à propos de|sur)|a souligné|a insisté sur|emphasized|emphasised" to "‼️",
        "a mis en question|a questionné|s'est interrogé(?:e)? sur|s’est interrogé(?:e)? sur|questioned" to "❓",
    ).map { (w, e) -> Regex("^\\s*(?:$w)$QUOTE", setOf(RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL)) to e }

    /** Reconnaît un SMS de réaction. null si ce n'en est pas un (le cas de presque tous les messages). */
    fun parse(body: String): Reaction? {
        val text = body.trim()
        // Garde-fous bon marché : une citation entre guillemets, et pas un roman.
        if (text.length < 4 || text.length > 2000) return null
        val last = text.last()
        if (last != '»' && last != '"' && last != '”' && last != '“' && last != '’') return null

        removal.find(text)?.let { m ->
            val what = m.groupValues[1].trim()
            val quoted = m.groupValues[2]
            if (quoted.isBlank()) return null
            return Reaction(emoji = if (looksLikeEmoji(what)) what else null, quoted = quoted, removed = true)
        }
        withEmoji.find(text)?.let { m ->
            val emoji = m.groupValues[1]
            val quoted = m.groupValues[2]
            if (looksLikeEmoji(emoji) && quoted.isNotBlank()) return Reaction(emoji, quoted)
        }
        for ((regex, emoji) in words) {
            regex.find(text)?.let { m ->
                val quoted = m.groupValues[1]
                if (quoted.isNotBlank()) return Reaction(emoji, quoted)
            }
        }
        return null
    }

    /**
     * Vrai si [s] n'est fait que d'emoji (avec leurs liants : ZWJ, variantes, teintes de peau, drapeaux).
     * « ❤️ », « 👍🏽 », « 👨‍👩‍👧 », « 🇫🇷 », « ‼️ » : oui. « ok », « :) », « 1 » : non.
     */
    fun looksLikeEmoji(s: String): Boolean {
        if (s.isEmpty() || s.length > 24) return false
        var pictos = 0
        var i = 0
        while (i < s.length) {
            val cp = s.codePointAt(i)
            i += Character.charCount(cp)
            when {
                cp == 0x200D || cp in 0xFE00..0xFE0F || cp == 0x20E3 -> {} // liants et variantes
                cp in 0x1F3FB..0x1F3FF || cp in 0xE0020..0xE007F -> {}     // teintes de peau, tags
                cp >= 0x1F000 -> pictos++                                  // presque tous les emoji
                cp in 0x2190..0x21FF || cp in 0x2300..0x23FF || cp in 0x25A0..0x27BF -> pictos++
                cp in 0x2900..0x297F || cp in 0x2B00..0x2BFF -> pictos++
                cp == 0x203C || cp == 0x2049 || cp == 0x2122 || cp == 0x2139 || cp == 0x3030 || cp == 0x303D -> pictos++
                cp == 0x00A9 || cp == 0x00AE || cp == 0x3297 || cp == 0x3299 -> pictos++
                else -> return false // une lettre, un chiffre, une ponctuation ordinaire…
            }
        }
        return pictos in 1..4
    }

    /**
     * Texte lisible pour l'aperçu de la liste et la notification :
     * « A réagi ❤️ à « Bonne année !!! 🎉 » ». null si ce n'est pas une réaction.
     */
    fun describe(body: String): String? {
        val r = parse(body) ?: return null
        val flat = r.quoted.replace(Regex("\\s+"), " ").trim()
        val short = if (flat.length > 40) flat.take(39).trimEnd() + "…" else flat
        return if (r.removed) "A retiré sa réaction à « $short »" else "A réagi ${r.emoji} à « $short »"
    }

    /** Pour comparer : espaces regroupés, apostrophes et guillemets unifiés, sans différence de casse. */
    internal fun normalize(s: String): String = s
        .replace('’', '\'').replace('‘', '\'').replace('`', '\'')
        .replace('“', '"').replace('”', '"').replace('«', '"').replace('»', '"')
        .replace('\u00A0', ' ').replace('\u202F', ' ')
        .replace(Regex("\\s+"), " ")
        .trim()
        .lowercase()

    /**
     * Le message [body] est-il celui cité par [quoted] ?
     * Exactement le même texte, ou son début quand la citation a été coupée (« Bonne année à toi et… »).
     */
    fun matches(quoted: String, body: String): Boolean {
        val q = normalize(quoted)
        val b = normalize(body)
        if (q.isEmpty() || b.isEmpty()) return false
        if (q == b) return true
        val cut = when {
            q.endsWith("…") -> q.dropLast(1)
            q.endsWith("...") -> q.dropLast(3)
            else -> null
        }?.trimEnd()
        if (cut != null && cut.length >= 3 && b.startsWith(cut)) return true
        // Citation coupée sans points de suspension : on n'accepte que si elle est assez longue pour ne pas se tromper.
        return q.length >= 40 && b.startsWith(q)
    }

    /** Combien de messages on remonte au plus pour trouver le message cité. */
    private const val LOOKBACK = 400

    /**
     * Rattache les réactions d'une conversation (messages du plus ancien au plus récent).
     * [senders] : "" pour tes messages, sinon le numéro de l'expéditeur.
     *
     * Règles : une personne n'a qu'une réaction par message (une nouvelle remplace l'ancienne),
     * un retrait enlève la sienne. On cherche le message cité le plus récent avant la réaction.
     */
    fun link(bodies: List<String>, senders: List<String>): LinkedReactions {
        require(bodies.size == senders.size)
        val parsed = bodies.map { parse(it) }
        if (parsed.all { it == null }) return LinkedReactions()

        val targetOf = LinkedHashMap<Int, Int>()
        val onTarget = LinkedHashMap<Int, MutableList<AppliedReaction>>()
        parsed.forEachIndexed { i, r ->
            if (r == null) return@forEachIndexed
            var target = -1
            var j = i - 1
            val stop = maxOf(0, i - LOOKBACK)
            while (j >= stop) {
                // On ne réagit pas à une réaction : on les saute.
                if (parsed[j] == null && matches(r.quoted, bodies[j])) { target = j; break }
                j--
            }
            if (target < 0) return@forEachIndexed // introuvable : la bulle reste visible
            targetOf[i] = target
            val list = onTarget.getOrPut(target) { mutableListOf() }
            val sender = senders[i]
            if (r.removed) {
                list.removeAll { it.sender == sender && (r.emoji == null || it.emoji == r.emoji) }
            } else {
                list.removeAll { it.sender == sender }
                list += AppliedReaction(r.emoji!!, sender, i)
            }
        }
        return LinkedReactions(targetOf, onTarget.filterValues { it.isNotEmpty() })
    }
}
