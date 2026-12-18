package com.example

import com.example.data.catalog.RefreshmentCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RefreshmentCatalogTest {

    @Test
    fun legendOfTheDay_isDeterministic() {
        val first = RefreshmentCatalog.legendOfTheDay(100)
        val second = RefreshmentCatalog.legendOfTheDay(100)
        assertEquals(first.id, second.id)
    }

    @Test
    fun legendOfTheDay_rotatesAcrossDays() {
        val ids = (1..RefreshmentCatalog.legends.size)
            .map { RefreshmentCatalog.legendOfTheDay(it).id }
            .toSet()
        assertEquals(RefreshmentCatalog.legends.size, ids.size)
    }

    @Test
    fun legendOfTheDay_wrapsAroundYearEnd() {
        val size = RefreshmentCatalog.legends.size
        assertEquals(
            RefreshmentCatalog.legendOfTheDay(1).id,
            RefreshmentCatalog.legendOfTheDay(1 + size).id
        )
        assertEquals(
            RefreshmentCatalog.legendOfTheDay(365).id,
            RefreshmentCatalog.legendOfTheDay(365 + size).id
        )
    }

    @Test
    fun legends_haveOriginalSeekhAndAction() {
        assertTrue(RefreshmentCatalog.legends.size >= 8)
        RefreshmentCatalog.legends.forEach { legend ->
            assertTrue(legend.name.isNotBlank())
            assertTrue(legend.seekh.isNotBlank())
            assertTrue(legend.aajKaAction.isNotBlank())
            assertTrue(legend.initials.isNotBlank())
            assertTrue(legend.country.isNotBlank())
        }
        val required = setOf("aryabhata", "kalam", "einstein", "geoffrey_hinton", "yukihiro_matsumoto", "grace_hopper", "tim_berners_lee")
        assertTrue(RefreshmentCatalog.legends.map { it.id }.containsAll(required))
    }

    @Test
    fun categories_filterLegends() {
        assertEquals(
            RefreshmentCatalog.legends.size,
            RefreshmentCatalog.legendsInCategory("Sab").size
        )
        RefreshmentCatalog.categories.drop(1).forEach { category ->
            val filtered = RefreshmentCatalog.legendsInCategory(category)
            assertTrue(filtered.isNotEmpty())
            assertTrue(filtered.all { it.category == category })
        }
        val ids = RefreshmentCatalog.legends.map { it.id }.toSet()
        assertTrue(ids.containsAll(setOf("bill_gates", "jeff_bezos", "elon_musk", "sundar_pichai", "soichiro_honda", "osho", "socrates", "aristotle")))
    }

    @Test
    fun playlist_linksAreExternalYoutubeSearchOnly() {
        assertTrue(RefreshmentCatalog.playlist.isNotEmpty())
        RefreshmentCatalog.playlist.forEach { category ->
            assertTrue(category.youtubeSearchUrl.startsWith("https://www.youtube.com/results?"))
        }
    }
}
