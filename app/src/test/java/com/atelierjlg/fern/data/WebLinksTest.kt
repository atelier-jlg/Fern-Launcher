package com.atelierjlg.fern.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WebLinksTest {

    @Test
    fun normalizeAddsHttps() {
        assertEquals("https://leboncoin.fr", WebLinks.normalizeUrl("  leboncoin.fr "))
        assertEquals("http://exemple.org/a?b=1", WebLinks.normalizeUrl("http://exemple.org/a?b=1"))
        assertEquals("https://app.proton.me/mail", WebLinks.normalizeUrl("https://app.proton.me/mail"))
    }

    @Test
    fun normalizeRejectsNonsense() {
        assertNull(WebLinks.normalizeUrl(""))
        assertNull(WebLinks.normalizeUrl("bonjour"))
        assertNull(WebLinks.normalizeUrl("deux mots.fr"))
        assertNull(WebLinks.normalizeUrl("ftp://exemple.org"))
        assertNull(WebLinks.normalizeUrl("javascript:alert(1)"))
    }

    @Test
    fun findUrlInSharedText() {
        assertEquals("https://exemple.org/page", WebLinks.findUrl("Regarde ça : https://exemple.org/page."))
        assertNull(WebLinks.findUrl("pas de lien"))
    }

    @Test
    fun labels() {
        assertEquals("Leboncoin", WebLinks.defaultLabel("https://www.leboncoin.fr/annonces"))
        assertEquals("Naolib", WebLinks.defaultLabel("https://m.naolib.fr"))
        assertEquals("Mon site", WebLinks.labelFrom("Mon site", "https://exemple.org"))
        assertEquals("Exemple", WebLinks.labelFrom("https://exemple.org", "https://exemple.org"))
        assertEquals("Exemple", WebLinks.labelFrom(null, "https://exemple.org"))
    }

    @Test
    fun iconCandidatesOrder() {
        val html = """
            <head>
            <link rel="icon" href="/favicon-32.png" sizes="32x32">
            <link rel='shortcut icon' href='/old.ico'>
            <link rel="icon" type="image/svg+xml" href="/logo.svg">
            <link href="https://cdn.exemple.org/touch.png?v=2&amp;x=1" rel="apple-touch-icon">
            <link rel="icon" sizes="192x192" href="img/big.png">
            <link rel="stylesheet" href="/style.css">
            </head>
        """.trimIndent()
        val icons = WebLinks.iconCandidates(html, "https://exemple.org/dossier/page")
        assertEquals("https://cdn.exemple.org/touch.png?v=2&x=1", icons[0])
        assertEquals("https://exemple.org/dossier/img/big.png", icons[1])
        assertTrue(icons.none { it.endsWith(".svg") || it.endsWith(".css") })
        assertEquals("https://exemple.org/favicon.ico", icons.last())
    }

    @Test
    fun linkKeys() {
        assertEquals("abc", linkIdOf(linkKey("abc")))
        assertNull(linkIdOf("com.exemple/.Main@0"))
    }

    @Test
    fun removeLinkClearsEverywhere() {
        val key = linkKey("l1")
        val page = HomePage(id = "p", title = "P", blocks = listOf(PackBlock(id = "b", title = "Web", apps = listOf(key, "x@0", null, null))))
        val config = LauncherConfig(
            spaces = listOf(Space(pages = listOf(page), dock = listOf(null, key, null, null))),
            links = listOf(WebLink(id = "l1", label = "Site", url = "https://exemple.org"), WebLink(id = "l2", label = "Autre")),
            hiddenApps = setOf(key),
            launchCounts = mapOf(key to 3),
            gestures = GestureSettings(doubleTap = GestureBinding(GestureAction.Appli, key)),
        )
        val after = config.removeLink("l1")
        assertEquals(listOf("l2"), after.links.map { it.id })
        assertEquals(listOf(null, null, null, null), after.activeSpace.dock)
        assertEquals(listOf(null, "x@0", null, null), (after.activeSpace.pages[0].blocks[0] as PackBlock).apps)
        assertTrue(after.hiddenApps.isEmpty())
        assertTrue(after.launchCounts.isEmpty())
        assertEquals(GestureAction.Rien, after.gestures.doubleTap.action)
    }

    @Test
    fun oldConfigWithoutLinksStillLoads() {
        val config = FernJson.decodeFromString(LauncherConfig.serializer(), """{"schema":2}""")
        assertTrue(config.links.isEmpty())
        val withLink = config.addLink(WebLink(id = "z", label = "Z", url = "https://z.org"))
        val back = FernJson.decodeFromString(LauncherConfig.serializer(), FernJson.encodeToString(LauncherConfig.serializer(), withLink))
        assertEquals(withLink.links, back.links)
    }
}
