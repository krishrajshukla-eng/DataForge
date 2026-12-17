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
    val category: String,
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
            category = "Bharat ke Legend",
            field = "Mathematician & Astronomer (476-550 CE)",
            initials = "Ay",
            seekh = "Duniya jo dikhti hai, wahi sach nahi hoti. Aryabhata ne bina telescope ke hisaab se bataya ki Dharti ghoomti hai. Sawaal poochho, hisaab lagao, saboot do.",
            aajKaAction = "Aaj ek cheez chuno jo sab maan lete hain, aur poochho — iska saboot kya hai?",
            gradientStartArgb = 0xFF7C3AED,
            gradientEndArgb = 0xFF2563EB
        ),
        LegendCard(
            id = "kalam",
            name = "Dr. A.P.J. Abdul Kalam",
            category = "Bharat ke Legend",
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
            category = "Science Legend",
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
            category = "Bharat ke Legend",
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
            category = "Tech Legend",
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
            category = "Tech Legend",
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
            category = "Science Legend",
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
            category = "Science Legend",
            field = "Two-Time Nobel Laureate - Physics & Chemistry",
            initials = "MC",
            seekh = "Do alag vigyaan me Nobel jeetna dikhata hai ki dhairya aur lagataar mehnat kisi bhi rukawat se badi hoti hai. Dar ko samajh me badlo.",
            aajKaAction = "Jis topic se dar lagta hai, uske pehle 2 page aaj hi padh lo.",
            gradientStartArgb = 0xFF7C2D12,
            gradientEndArgb = 0xFFF59E0B
        ),
        LegendCard(
            id = "bill_gates",
            name = "Bill Gates",
            category = "Tech Legend",
            field = "Microsoft ke sah-sansthapak, software udyami",
            initials = "BG",
            seekh = "Har ghar tak computer pahunchaane ka sapna dekhna aur use vyavastha me badalna — badi soch tab kaam karti hai jab roz ka system use sambhale.",
            aajKaAction = "Apne lakshya ko ek system me badlo: roz ka samay tay karo aur calendar me likho.",
            gradientStartArgb = 0xFF0284C7,
            gradientEndArgb = 0xFF16A34A
        ),
        LegendCard(
            id = "jeff_bezos",
            name = "Jeff Bezos",
            category = "Tech Legend",
            field = "Amazon ke sansthapak, e-commerce agrani",
            initials = "JB",
            seekh = "Grahak ki suvidha ko kendra me rakhkar chhoti shuruaat ko vishal vyavastha banaya ja sakta hai. Lambi soch, roz ka sudhaar.",
            aajKaAction = "Jiske liye kaam kar rahe ho, uski ek dikkat likho aur use aasan banao.",
            gradientStartArgb = 0xFFF97316,
            gradientEndArgb = 0xFF334155
        ),
        LegendCard(
            id = "elon_musk",
            name = "Elon Musk",
            category = "Tech Legend",
            field = "SpaceX aur Tesla ke netritva ke liye jaane jaate hain",
            initials = "EM",
            seekh = "Mushkil samasya ko pehle siddhanton se todna — rocket ho ya gaadi, pehle ye poochho ki asal me lagta kya hai, phir naya rasta banao.",
            aajKaAction = "Ek mushkil cheez ki asal laagat aur asal rukawat alag-alag likho.",
            gradientStartArgb = 0xFF111827,
            gradientEndArgb = 0xFFDC2626
        ),
        LegendCard(
            id = "sundar_pichai",
            name = "Sundar Pichai",
            category = "Tech Legend",
            field = "Google ke CEO, Bharat se vishwa tech netritva",
            initials = "SP",
            seekh = "Saadharan parivar se vishwa ki sabse badi tech company tak ka safar shaant netritva aur gehri samajh se banta hai, shor se nahi.",
            aajKaAction = "Aaj kisi ki baat poori suno, phir shaant mann se jawab do.",
            gradientStartArgb = 0xFF2563EB,
            gradientEndArgb = 0xFF16A34A
        ),
        LegendCard(
            id = "soichiro_honda",
            name = "Soichiro Honda",
            category = "Tech Legend",
            field = "Japan ke engineer, Honda Motor ke sansthapak",
            initials = "SH",
            seekh = "Haathon se kaam seekhna aur asafalta se na darna — Japan ke is engineer ne chhoti workshop se vishwa prasiddh company khadi ki.",
            aajKaAction = "Aaj kuch haathon se banao ya theek karo, sirf padho mat.",
            gradientStartArgb = 0xFFDC2626,
            gradientEndArgb = 0xFFF8FAFC
        ),
        LegendCard(
            id = "osho",
            name = "Osho",
            category = "Sochne Wale",
            field = "Bharatiya aadhyatmik vicharak",
            initials = "Os",
            seekh = "Mann ki bhaag-daud ko dekhna seekho. Jo vichaar aaye, use pakdo mat — saans par dhyaan do, mann apne aap shaant hota hai.",
            aajKaAction = "5 minute bina phone ke baitho aur sirf saans ko aate-jaate dekho.",
            gradientStartArgb = 0xFFF97316,
            gradientEndArgb = 0xFFDB2777
        ),
        LegendCard(
            id = "socrates",
            name = "Socrates",
            category = "Sochne Wale",
            field = "Prachin Greek darshnik (470-399 BCE)",
            initials = "So",
            seekh = "Sahi sawaal poochhna aadha jawab hai. Socrates ne sikhaaya ki apni agyaanta ko pehchanna hi gyaan ki shuruaat hai.",
            aajKaAction = "Aaj har jawab se pehle ek sawaal aur poochho — kyun?",
            gradientStartArgb = 0xFF78716C,
            gradientEndArgb = 0xFF44403C
        ),
        LegendCard(
            id = "aristotle",
            name = "Aristotle",
            category = "Sochne Wale",
            field = "Prachin Greek darshnik aur vigyaan ke pita",
            initials = "Ar",
            seekh = "Roz ki aadat hi charitra hai. Aristotle ki seekh hai ki uttamta ek kaam nahi, roz dohraayi jaane wali aadat hai.",
            aajKaAction = "Ek achhi aadat chuno aur use aaj se 7 din bina tode nibhao.",
            gradientStartArgb = 0xFF92400E,
            gradientEndArgb = 0xFF78350F
        )
    )

    val categories: List<String> = listOf(
        "Sab", "Bharat ke Legend", "Science Legend", "Tech Legend", "Sochne Wale"
    )

    fun legendsInCategory(category: String): List<LegendCard> =
        if (category == "Sab") legends else legends.filter { it.category == category }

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
