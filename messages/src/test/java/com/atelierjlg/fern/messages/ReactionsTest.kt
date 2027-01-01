package com.atelierjlg.fern.messages

import com.atelierjlg.fern.messages.data.AppliedReaction
import com.atelierjlg.fern.messages.data.Reaction
import com.atelierjlg.fern.messages.data.Reactions
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ReactionsTest {

    @Test
    fun formeEmoji() {
        // L'exemple de Jules.
        assertEquals(Reaction("❤️", "Bonne année !!! 🎉"), Reactions.parse("❤️ à \"Bonne année !!! 🎉\""))
        assertEquals(Reaction("❤️", "Bonne année"), Reactions.parse("❤️ à « Bonne année »"))
        assertEquals(Reaction("😂", "tu viens ce soir ?"), Reactions.parse("A réagi avec 😂 à “tu viens ce soir ?”"))
        assertEquals(Reaction("👍🏽", "ok"), Reactions.parse("Reacted 👍🏽 to \"ok\""))
        assertEquals(Reaction("🇫🇷", "Allez"), Reactions.parse("🇫🇷 to “Allez”"))
        assertEquals(Reaction("👨‍👩‍👧", "photo de famille"), Reactions.parse("👨‍👩‍👧 à « photo de famille »"))
        // Citation sur plusieurs lignes.
        assertEquals(Reaction("🔥", "ligne 1\nligne 2"), Reactions.parse("🔥 à \"ligne 1\nligne 2\""))
    }

    @Test
    fun formeIphone() {
        assertEquals(Reaction("👍", "On se voit demain"), Reactions.parse("A aimé “On se voit demain”"))
        assertEquals(Reaction("❤️", "Merci"), Reactions.parse("A adoré « Merci »"))
        assertEquals(Reaction("😂", "lol"), Reactions.parse("A ri de “lol”"))
        assertEquals(Reaction("❓", "demain ?"), Reactions.parse("A mis en question “demain ?”"))
        assertEquals(Reaction("‼️", "Urgent"), Reactions.parse("S’est exclamé à propos de “Urgent”"))
        assertEquals(Reaction("👎", "Réunion à 8h"), Reactions.parse("N’a pas aimé “Réunion à 8h”"))
        assertEquals(Reaction("❤️", "Happy new year"), Reactions.parse("Loved “Happy new year”"))
        assertEquals(Reaction("😂", "haha"), Reactions.parse("Laughed at \"haha\""))
    }

    @Test
    fun retraits() {
        assertEquals(Reaction("❤️", "Bonne année", removed = true), Reactions.parse("A retiré ❤️ de « Bonne année »"))
        assertEquals(Reaction(null, "ok", removed = true), Reactions.parse("Removed a like from “ok”"))
        assertEquals(Reaction(null, "ok", removed = true), Reactions.parse("A retiré un j’aime de “ok”"))
    }

    @Test
    fun pasDesReactions() {
        // Messages ordinaires qui ressemblent de loin.
        assertNull(Reactions.parse("Bonne année !!! 🎉"))
        assertNull(Reactions.parse("Il m'a dit \"à demain\""))
        assertNull(Reactions.parse("ok à \"demain\""))
        assertNull(Reactions.parse("Rendez-vous à \"La Cigale\""))
        assertNull(Reactions.parse("❤️ à toi aussi"))
        assertNull(Reactions.parse("Il a aimé ton message"))
        assertNull(Reactions.parse(":) à \"toi\""))
        assertNull(Reactions.parse("❤️ à \"\""))
        assertNull(Reactions.parse(""))
    }

    @Test
    fun emoji() {
        assertTrue(Reactions.looksLikeEmoji("❤️"))
        assertTrue(Reactions.looksLikeEmoji("‼️"))
        assertTrue(Reactions.looksLikeEmoji("👍🏿"))
        assertFalse(Reactions.looksLikeEmoji("ok"))
        assertFalse(Reactions.looksLikeEmoji("1"))
        assertFalse(Reactions.looksLikeEmoji(":)"))
        assertFalse(Reactions.looksLikeEmoji("❤️a"))
    }

    @Test
    fun correspondance() {
        assertTrue(Reactions.matches("Bonne année !!! 🎉", "Bonne année !!! 🎉"))
        assertTrue(Reactions.matches("bonne  année", "Bonne année"))
        assertTrue(Reactions.matches("C'est l'heure", "C’est l’heure"))
        assertTrue(Reactions.matches("Bonne année à toi et à toute ta fam…", "Bonne année à toi et à toute ta famille, plein de bonheur"))
        assertTrue(Reactions.matches("On se retrouve devant la gare...", "On se retrouve devant la gare à 18h ?"))
        assertFalse(Reactions.matches("ok", "ok super"))
        assertFalse(Reactions.matches("o…", "ok super"))
        assertFalse(Reactions.matches("Bonne année", "Joyeux Noël"))
    }

    @Test
    fun rattachement() {
        val bodies = listOf(
            "Bonne année !!! 🎉", // 0 (toi)
            "Merci, à toi aussi",  // 1 (Léa)
            "❤️ à \"Bonne année !!! 🎉\"", // 2 (Léa réagit à 0)
            "A aimé “Merci, à toi aussi”", // 3 (toi, depuis un autre tel)
            "😂 à \"message disparu\"", // 4 introuvable : reste visible
        )
        val senders = listOf("", "+336", "+336", "", "+336")
        val r = Reactions.link(bodies, senders)
        assertEquals(setOf(2, 3), r.hidden)
        assertEquals(listOf(AppliedReaction("❤️", "+336", 2)), r.onTarget[0])
        assertEquals(listOf(AppliedReaction("👍", "", 3)), r.onTarget[1])
    }

    @Test
    fun remplacementEtRetrait() {
        val bodies = listOf(
            "Ça te dit un ciné ?",
            "👍 à « Ça te dit un ciné ? »",
            "❤️ à « Ça te dit un ciné ? »", // remplace le 👍
            "😂 à « Ça te dit un ciné ? »", // autre personne (groupe)
            "A retiré ❤️ de « Ça te dit un ciné ? »",
        )
        val senders = listOf("", "+331", "+331", "+332", "+331")
        val r = Reactions.link(bodies, senders)
        assertEquals(setOf(1, 2, 3, 4), r.hidden)
        assertEquals(listOf(AppliedReaction("😂", "+332", 3)), r.onTarget[0])
    }

    @Test
    fun plusRecentDabord() {
        // Deux fois le même texte : la réaction va au plus récent avant elle.
        val bodies = listOf("ok", "ok", "👍 à \"ok\"")
        val r = Reactions.link(bodies, listOf("", "", "+33"))
        assertEquals(setOf(1), r.onTarget.keys)
    }

    @Test
    fun description() {
        assertEquals("A réagi ❤️ à « Bonne année !!! 🎉 »", Reactions.describe("❤️ à \"Bonne année !!! 🎉\""))
        assertEquals("A retiré sa réaction à « ok »", Reactions.describe("Removed a like from “ok”"))
        assertEquals(
            "A réagi 👍 à « Une très longue phrase qui ne tient pas… »",
            Reactions.describe("A aimé “Une très longue phrase qui ne tient pas du tout dans l'aperçu”"),
        )
        assertNull(Reactions.describe("salut"))
    }

    @Test
    fun rienAFaire() {
        assertTrue(Reactions.link(listOf("salut", "ça va ?"), listOf("", "+33")).isEmpty)
    }
}
