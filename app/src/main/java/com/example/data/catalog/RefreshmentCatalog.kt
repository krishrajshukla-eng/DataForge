package com.example.data.catalog

/**
 * Refreshment section ka data: Legend cards, mind-chill exercises aur playlist.
 *
 * Legal note: yahan koi mashhoor "quote" kisi legend ke naam par nahi likha gaya.
 * Har card ki seekh hamare apne shabdon me hai, unki zindagi se prerit hokar.
 * Photo bhi nahi hai — har legend ka original monogram (initials) gradient ring
 * ke saath dikhta hai, taaki kisi ki tasveer ka copyright issue na ho.
 */
data class LegendCard(
    val id: String,
    val name: String,
    val field: String,
    val initials: String,
    val seekh: String,
    val aajKaAction: String,
    val gradientStartArgb: Long,
    val gradientEndArgb: Long
)

data class PlaylistCategory(
    val id: String,
    val title: String,
    val description: String,
    val youtubeSearchUrl: String
)

object RefreshmentCatalog {

    val legends: List<LegendCard> = listOf(
        LegendCard(
            id = "aryabhata",
            name = "Aryabhata",
            field = "Mathematician & Astronomer (476-550 CE)",
            initials = "Ar",
            seekh = "Duniya jo dikhti hai, wahi sach nahi hoti. Aryabhata ne bina telescope ke hisaab se bataya ki Dharti ghoomti hai. Sawaal poochho, hisaab lagao, saboot do.",
            aajKaAction = "Aaj ek cheez chuno jo sab maan lete hain, aur poochho — iska saboot kya hai?",
            gradientStartArgb = 0xFF7C3AED,
            gradientEndArgb = 0xFF2563EB
        ),
        LegendCard(
            id = "kalam",
            name = "Dr. A.P.J. Abdul Kalam",
            field = "Aerospace Scientist & 11th President of India",
            initials = "AK",
            seekh = "Chhote sheher aur kam sadhan rukawat nahi hote. Kalam sir ne akhbaar baantne se shuru karke desh ko missile aur sapne dono diye. Bada lakshya, roz ki mehnat.",
            aajKaAction = "Apna bada lakshya ek line me likho, phir uski taraf aaj ka ek chhota kadam uthao.",
            gradientStartArgb = 0xFFF59E0B,
            gradientEndArgb = 0xFFDC2626
        ),
        LegendCard(
            id = "einstein",
            name = "Albert Einstein",
            field = "Theoretical Physicist - Relativity",
            initials = "AE",
            seekh = "Pratibha se zyada kaam aati hai jigyasa. Mushkil sawaal ke saath der tak baithe rehna hi gehri samajh banata hai, turant haar maan lena nahi.",
            aajKaAction = "Ek mushkil problem ko aaj 25 minute bina phone dekhe suljhane ki koshish karo.",
            gradientStartArgb = 0xFF0EA5E9,
            gradientEndArgb = 0xFF6366F1
        ),
        LegendCard(
            id = "ramanujan",
            name = "Srinivasa Ramanujan",
            field = "Mathematical Genius - Number Theory",
            initials = "SR",
            seekh = "Sadhaaran parivar aur kam formal padhai ke baad bhi Ramanujan ne ganit ko nayi disha di. Apne aap seekhne ki aadat sabse badi degree hai.",
            aajKaAction = "Aaj ek topic khud se seekho, bina course ke — sirf kitaab ya notes se.",
            gradientStartArgb = 0xFF059669,
            gradientEndArgb = 0xFF0D9488
        ),
        LegendCard(
            id = "ada_lovelace",
            name = "Ada Lovelace",
            field = "First Computer Programmer (1815-1852)",
            initials = "AL",
            seekh = "Jab computer bana bhi nahi tha, Ada ne uske liye pehla program soch liya tha. Aane wale kal ko pehle dekh lena hi asli innovation hai.",
            aajKaAction = "Sochho, tumhari skill 5 saal baad kaisi dikhegi — usi hisaab se aaj ek cheez seekho.",
            gradientStartArgb = 0xFFDB2777,
            gradientEndArgb = 0xFF9333EA
        ),
        LegendCard(
            id = "turing",
            name = "Alan Turing",
            field = "Father of Computer Science & AI",
            initials = "AT",
            seekh = "Turing ne mushkil ko chhote-chhote kadmon me toda, aur wahi soch aaj har computer ki neev hai. Badi problem matlab chhote hisse.",
            aajKaAction = "Apni sabse badi problem ko 3 chhote hisson me baanto aur pehla hissa aaj khatam karo.",
            gradientStartArgb = 0xFF334155,
            gradientEndArgb = 0xFF0F766E
        ),
        LegendCard(
            id = "cv_raman",
            name = "Sir C.V. Raman",
            field = "Nobel Laureate in Physics - Raman Effect",
            initials = "CR",
            seekh = "Samundar ka neela rang dekh kar Raman ne sawaal poochha, aur Nobel mila. Roz ki cheezon me chhupa sawaal hi badi khoj banta hai.",
            aajKaAction = "Aaj aas-paas ki ek aam cheez par 'kyun' poochho aur jawab dhundho.",
            gradientStartArgb = 0xFF2563EB,
            gradientEndArgb = 0xFF06B6D4
        ),
        LegendCard(
            id = "marie_curie",
            name = "Marie Curie",
            field = "Two-Time Nobel Laureate - Physics & Chemistry",
            initials = "MC",
            seekh = "Do alag vigyaan me Nobel jeetna dikhata hai ki dhairya aur lagataar mehnat kisi bhi rukawat se badi hoti hai. Dar ko samajh me badlo.",
            aajKaAction = "Jis topic se dar lagta hai, uske pehle 2 page aaj hi padh lo.",
            gradientStartArgb = 0xFF7C2D12,
            gradientEndArgb = 0xFFF59E0B
        )
    )

    /**
     * Legend Playlist: sirf YouTube search link, koi gaana app me nahi rakha.
     * User official channel ka gaana wahi sunega, views aur credit unhi ko milega.
     */
    val playlist: List<PlaylistCategory> = listOf(
        PlaylistCategory(
            id = "focus",
            title = "Focus Flow",
            description = "Lo-fi aur halki instrumental dhun, coding aur padhai ke liye. YouTube par official channels ke results khulenge.",
            youtubeSearchUrl = "https://www.youtube.com/results?search_query=lofi+beats+to+study+focus+official"
        ),
        PlaylistCategory(
            id = "motivation",
            title = "Motivation Charge",
            description = "Subah ya thakan ke time josh bharne wale gaane. Apne pasandeeda singer ke official channel se suno.",
            youtubeSearchUrl = "https://www.youtube.com/results?search_query=motivational+songs+hindi+official+video"
        ),
        PlaylistCategory(
            id = "calm",
            title = "Calm Mind",
            description = "Bansuri, piano aur baarish ki awaaz — mann shaant karne ke liye, sone se pehle bhi kaam aayegi.",
            youtubeSearchUrl = "https://www.youtube.com/results?search_query=bansuri+flute+peaceful+music+official"
        )
    )

    /**
     * Roz ka legend: saal ke din (dayOfYear) se tay hota hai, isliye
     * har user ko ek hi din ek hi legend dikhega aur kal apne aap badal jayega.
     */
    fun legendOfTheDay(dayOfYear: Int): LegendCard {
        if (legends.isEmpty()) error("Refreshment legends khaali nahi ho sakte")
        val index = ((dayOfYear % legends.size) + legends.size) % legends.size
        return legends[index]
    }
}
