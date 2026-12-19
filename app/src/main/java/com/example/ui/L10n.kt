package com.example.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * Poore app ki bhasha vyavastha.
 *
 * Teen bhashayein: "english", "hinglish", "hindi" (Devanagari).
 * Source strings app me jaisi likhi hain (Hinglish/English mix) wahi
 * dictionary ki kunji hain. Hinglish me original hi dikhta hai;
 * English/Hindi me dictionary se anuvaad milta hai, aur jis string ka
 * anuvaad abhi nahi hai wo original roop me dikhti hai (kabhi khaali nahi).
 *
 * [lang] Compose state hai: bhasha badalte hi har screen jo [tr] padhti
 * hai apne aap dobara banti hai. Welcome screen, Wanda aur Settings —
 * teeno yahi state badalte hain, isliye chunav har jagah ek saath laagu
 * hota hai. Pasand "df_settings" SharedPreferences me "app_lang" kunji
 * se yaad rehti hai (MainActivity/Wanda use likhte hain).
 *
 * DhiTekhne, Wanda, vyaktiyon ke naam aur takneeki naam (Python, GATE,
 * DSA, UPI, Firebase) dictionary me nahi hain — wo har bhasha me asal
 * roop me rehte hain.
 */
object L10n {
    val supported: List<String> = listOf("english", "hinglish", "hindi")

    var lang: String by mutableStateOf("hinglish")
        private set

    fun changeLang(code: String) {
        if (code in supported) lang = code
    }

    fun tr(original: String): String = when (lang) {
        "english" -> L10nDict.english[original] ?: original
        "hindi" -> L10nDict.hindi[original] ?: original
        else -> original
    }

    /**
     * Template wali strings ke liye: original me %1\$s, %2\$s jaise
     * placeholder rakho, anuvaad me bhi wahi placeholder rehte hain.
     */
    fun trf(original: String, vararg args: Any?): String =
        runCatching { String.format(tr(original), *args) }.getOrElse { tr(original) }
}

/** Chhota roop, taaki har display jagah par sirf tr("...") likhna pade. */
fun tr(original: String): String = L10n.tr(original)

fun trf(original: String, vararg args: Any?): String = L10n.trf(original, *args)
