package com.example

import com.example.ui.L10n
import com.example.ui.tr
import com.example.ui.trf
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test

/** L10n bhasha vyavastha ki jaanch: teen bhasha, fallback, placeholder. */
class L10nTest {

    @After
    fun resetLanguage() {
        L10n.changeLang("hinglish")
    }

    @Test
    fun hinglishReturnsOriginal() {
        L10n.changeLang("hinglish")
        assertEquals("Aaj ka action: %1\$s", tr("Aaj ka action: %1\$s"))
        assertEquals("Desh: Bharat", trf("Desh: %1\$s", "Bharat"))
    }

    @Test
    fun englishAndHindiLookup() {
        L10n.changeLang("english")
        assertEquals("Country: India", trf("Desh: %1\$s", "India"))
        L10n.changeLang("hindi")
        assertEquals("देश: भारत", trf("Desh: %1\$s", "भारत"))
    }

    @Test
    fun unknownStringFallsBackToOriginal() {
        L10n.changeLang("english")
        assertEquals("Kuch anjaan string 123", tr("Kuch anjaan string 123"))
        L10n.changeLang("hindi")
        assertEquals("Kuch anjaan string 123", tr("Kuch anjaan string 123"))
    }

    @Test
    fun unsupportedLanguageIsRejected() {
        L10n.changeLang("hindi")
        L10n.changeLang("french")
        assertEquals("hindi", L10n.lang)
    }

    @Test
    fun placeholdersAndPercentSurvive() {
        L10n.changeLang("english")
        assertEquals(
            "\"Python\" is currently at 40% correct. Study it once more and take the quiz; your star will rise. If you get stuck, ask Wanda!",
            trf(
                "\"%1\$s\" me abhi %2\$s%% sahi hai. Ek baar phir padh kar quiz do, star badh jayega. Atko to Wanda se poochh lena!",
                "Python", 40
            )
        )
    }
}
