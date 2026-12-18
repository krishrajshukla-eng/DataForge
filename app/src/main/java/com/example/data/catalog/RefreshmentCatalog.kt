package com.example.data.catalog

/**
 * Refreshment section ka data: Legend cards, mind-chill exercises aur playlist.
 *
 * Legal note: yahan koi mashhoor "quote" kisi legend ke naam par nahi likha gaya.
 * Har card ki seekh hamare apne shabdon me hai, unki zindagi se prerit hokar.
 * Jahan legal photo mili (Wikimedia Commons/GODL/public domain/CC) wahan
 * credit/license/source ke saath photo hai. Jahan pakki legal photo nahi mili
 * (C.V. Raman, Soichiro Honda) wahan imaandari se monogram + kaaran hai.
 * Koi Google/news photo copy nahi ki gayi.
 */
data class LegendCard(
    val id: String,
    val name: String,
    val category: String,
    val country: String,
    val field: String,
    val initials: String,
    val seekh: String,
    val aajKaAction: String,
    val gradientStartArgb: Long,
    val gradientEndArgb: Long,
    val photoUrl: String? = null,
    val photoCredit: String? = null,
    val photoLicense: String? = null,
    val photoSourceUrl: String? = null,
    val photoNote: String? = null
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
            country = "Bharat",
            field = "Mathematician & Astronomer (476-550 CE)",
            initials = "Ay",
            seekh = "Duniya jo dikhti hai, wahi sach nahi hoti. Aryabhata ne bina telescope ke hisaab se bataya ki Dharti ghoomti hai. Sawaal poochho, hisaab lagao, saboot do.",
            aajKaAction = "Aaj ek cheez chuno jo sab maan lete hain, aur poochho — iska saboot kya hai?",
            gradientStartArgb = 0xFF7C3AED,
            gradientEndArgb = 0xFF2563EB,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/2064_aryabhata-crp.jpg?width=400",
            photoCredit = "Mukerjee, IUCAA Pune statue",
            photoLicense = "Public domain",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:2064_aryabhata-crp.jpg",
            photoNote = "Murti ki photo hai — Aryabhata ke asal chehre ka koi aitihasik record nahi."
        ),
        LegendCard(
            id = "kalam",
            name = "Dr. A.P.J. Abdul Kalam",
            category = "Bharat ke Legend",
            country = "Bharat",
            field = "Aerospace Scientist & 11th President of India",
            initials = "AK",
            seekh = "Chhote sheher aur kam sadhan rukawat nahi hote. Kalam sir ne akhbaar baantne se shuru karke desh ko missile aur sapne dono diye. Bada lakshya, roz ki mehnat.",
            aajKaAction = "Apna bada lakshya ek line me likho, phir uski taraf aaj ka ek chhota kadam uthao.",
            gradientStartArgb = 0xFFF59E0B,
            gradientEndArgb = 0xFFDC2626,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/A._P._J._Abdul_Kalam_%28cropped%29.jpg?width=400",
            photoCredit = "Government of India",
            photoLicense = "GODL-India",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:A._P._J._Abdul_Kalam_%28cropped%29.jpg"
        ),
        LegendCard(
            id = "einstein",
            name = "Albert Einstein",
            category = "Science Legend",
            country = "Germany / Switzerland / America",
            field = "Theoretical Physicist - Relativity",
            initials = "AE",
            seekh = "Pratibha se zyada kaam aati hai jigyasa. Mushkil sawaal ke saath der tak baithe rehna hi gehri samajh banata hai, turant haar maan lena nahi.",
            aajKaAction = "Ek mushkil problem ko aaj 25 minute bina phone dekhe suljhane ki koshish karo.",
            gradientStartArgb = 0xFF0EA5E9,
            gradientEndArgb = 0xFF6366F1,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Einstein_1921_by_F_Schmutzer_-_restoration.jpg?width=400",
            photoCredit = "Ferdinand Schmutzer, restored by Adam Cuerden",
            photoLicense = "Public domain",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Einstein_1921_by_F_Schmutzer_-_restoration.jpg"
        ),
        LegendCard(
            id = "ramanujan",
            name = "Srinivasa Ramanujan",
            category = "Bharat ke Legend",
            country = "Bharat",
            field = "Mathematical Genius - Number Theory",
            initials = "SR",
            seekh = "Sadhaaran parivar aur kam formal padhai ke baad bhi Ramanujan ne ganit ko nayi disha di. Apne aap seekhne ki aadat sabse badi degree hai.",
            aajKaAction = "Aaj ek topic khud se seekho, bina course ke — sirf kitaab ya notes se.",
            gradientStartArgb = 0xFF059669,
            gradientEndArgb = 0xFF0D9488,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Srinivasa_Ramanujan-Add._MS_a94_version2_%28cropped%29.jpg?width=400",
            photoCredit = "Unknown author / Trinity College Cambridge, Add. MS a94, cropped",
            photoLicense = "CC BY 4.0",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Srinivasa_Ramanujan-Add._MS_a94_version2_%28cropped%29.jpg"
        ),
        LegendCard(
            id = "ada_lovelace",
            name = "Ada Lovelace",
            category = "Tech Legend",
            country = "Britain",
            field = "First Computer Programmer (1815-1852)",
            initials = "AL",
            seekh = "Jab computer bana bhi nahi tha, Ada ne uske liye pehla program soch liya tha. Aane wale kal ko pehle dekh lena hi asli innovation hai.",
            aajKaAction = "Sochho, tumhari skill 5 saal baad kaisi dikhegi — usi hisaab se aaj ek cheez seekho.",
            gradientStartArgb = 0xFFDB2777,
            gradientEndArgb = 0xFF9333EA,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Ada_Lovelace_1838.jpg?width=400",
            photoCredit = "William Henry Mote",
            photoLicense = "Public domain",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Ada_Lovelace_1838.jpg"
        ),
        LegendCard(
            id = "turing",
            name = "Alan Turing",
            category = "Tech Legend",
            country = "Britain",
            field = "Father of Computer Science & AI",
            initials = "AT",
            seekh = "Turing ne mushkil ko chhote-chhote kadmon me toda, aur wahi soch aaj har computer ki neev hai. Badi problem matlab chhote hisse.",
            aajKaAction = "Apni sabse badi problem ko 3 chhote hisson me baanto aur pehla hissa aaj khatam karo.",
            gradientStartArgb = 0xFF334155,
            gradientEndArgb = 0xFF0F766E,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Alan_Turing_%281951%29_%28crop%29.jpg?width=400",
            photoCredit = "Elliott & Fry",
            photoLicense = "Public domain",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Alan_Turing_%281951%29_%28crop%29.jpg"
        ),
        LegendCard(
            id = "cv_raman",
            name = "Sir C.V. Raman",
            category = "Science Legend",
            country = "Bharat",
            field = "Nobel Laureate in Physics - Raman Effect",
            initials = "CR",
            seekh = "Samundar ka neela rang dekh kar Raman ne sawaal poochha, aur Nobel mila. Roz ki cheezon me chhupa sawaal hi badi khoj banta hai.",
            aajKaAction = "Aaj aas-paas ki ek aam cheez par 'kyun' poochho aur jawab dhundho.",
            gradientStartArgb = 0xFF2563EB,
            gradientEndArgb = 0xFF06B6D4,
            photoNote = "Legal photo pakki nahi mili: Commons par India public-domain hai par US tag missing hai, isliye monogram rakha hai."
        ),
        LegendCard(
            id = "marie_curie",
            name = "Marie Curie",
            category = "Science Legend",
            country = "Poland / France",
            field = "Two-Time Nobel Laureate - Physics & Chemistry",
            initials = "MC",
            seekh = "Do alag vigyaan me Nobel jeetna dikhata hai ki dhairya aur lagataar mehnat kisi bhi rukawat se badi hoti hai. Dar ko samajh me badlo.",
            aajKaAction = "Jis topic se dar lagta hai, uske pehle 2 page aaj hi padh lo.",
            gradientStartArgb = 0xFF7C2D12,
            gradientEndArgb = 0xFFF59E0B,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Marie_Curie_1903.jpg?width=400",
            photoCredit = "Nobel Foundation",
            photoLicense = "Public domain",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Marie_Curie_1903.jpg"
        ),
        LegendCard(
            id = "bill_gates",
            name = "Bill Gates",
            category = "Tech Legend",
            country = "America",
            field = "Microsoft ke sah-sansthapak, software udyami",
            initials = "BG",
            seekh = "Har ghar tak computer pahunchaane ka sapna dekhna aur use vyavastha me badalna — badi soch tab kaam karti hai jab roz ka system use sambhale.",
            aajKaAction = "Apne lakshya ko ek system me badlo: roz ka samay tay karo aur calendar me likho.",
            gradientStartArgb = 0xFF0284C7,
            gradientEndArgb = 0xFF16A34A,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Bill_Gates_July_2014.jpg?width=400",
            photoCredit = "Simon Davis/DFID",
            photoLicense = "CC BY 2.0",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Bill_Gates_July_2014.jpg"
        ),
        LegendCard(
            id = "jeff_bezos",
            name = "Jeff Bezos",
            category = "Tech Legend",
            country = "America",
            field = "Amazon ke sansthapak, e-commerce agrani",
            initials = "JB",
            seekh = "Grahak ki suvidha ko kendra me rakhkar chhoti shuruaat ko vishal vyavastha banaya ja sakta hai. Lambi soch, roz ka sudhaar.",
            aajKaAction = "Jiske liye kaam kar rahe ho, uski ek dikkat likho aur use aasan banao.",
            gradientStartArgb = 0xFFF97316,
            gradientEndArgb = 0xFF334155,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Jeff_Bezos_at_Amazon_Spheres_Grand_Opening_in_Seattle_-_2018_%2839074799225%29_%28cropped%29.jpg?width=400",
            photoCredit = "Seattle City Council",
            photoLicense = "CC BY 2.0",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Jeff_Bezos_at_Amazon_Spheres_Grand_Opening_in_Seattle_-_2018_%2839074799225%29_%28cropped%29.jpg"
        ),
        LegendCard(
            id = "elon_musk",
            name = "Elon Musk",
            category = "Tech Legend",
            country = "South Africa / America",
            field = "SpaceX aur Tesla ke netritva ke liye jaane jaate hain",
            initials = "EM",
            seekh = "Mushkil samasya ko pehle siddhanton se todna — rocket ho ya gaadi, pehle ye poochho ki asal me lagta kya hai, phir naya rasta banao.",
            aajKaAction = "Ek mushkil cheez ki asal laagat aur asal rukawat alag-alag likho.",
            gradientStartArgb = 0xFF111827,
            gradientEndArgb = 0xFFDC2626,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Elon_Musk_Royal_Society_%28crop2%29.jpg?width=400",
            photoCredit = "Debbie Rowe / The Royal Society",
            photoLicense = "CC BY-SA 3.0",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Elon_Musk_Royal_Society_%28crop2%29.jpg"
        ),
        LegendCard(
            id = "sundar_pichai",
            name = "Sundar Pichai",
            category = "Tech Legend",
            country = "Bharat / America",
            field = "Google ke CEO, Bharat se vishwa tech netritva",
            initials = "SP",
            seekh = "Saadharan parivar se vishwa ki sabse badi tech company tak ka safar shaant netritva aur gehri samajh se banta hai, shor se nahi.",
            aajKaAction = "Aaj kisi ki baat poori suno, phir shaant mann se jawab do.",
            gradientStartArgb = 0xFF2563EB,
            gradientEndArgb = 0xFF16A34A,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Sundar_Pichai_2015_%28cropped%29.jpg?width=400",
            photoCredit = "Ministry of Finance (GODL-India)",
            photoLicense = "GODL-India",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Sundar_Pichai_2015_%28cropped%29.jpg"
        ),
        LegendCard(
            id = "soichiro_honda",
            name = "Soichiro Honda",
            category = "Tech Legend",
            country = "Japan",
            field = "Japan ke engineer, Honda Motor ke sansthapak",
            initials = "SH",
            seekh = "Haathon se kaam seekhna aur asafalta se na darna — Japan ke is engineer ne chhoti workshop se vishwa prasiddh company khadi ki.",
            aajKaAction = "Aaj kuch haathon se banao ya theek karo, sirf padho mat.",
            gradientStartArgb = 0xFFDC2626,
            gradientEndArgb = 0xFF334155,
            photoNote = "Legal photo pakki nahi mili: mili photo sirf Japan me public domain hai, duniya bhar ke liye pakki nahi, isliye monogram rakha hai."
        ),
        LegendCard(
            id = "osho",
            name = "Osho",
            category = "Sochne Wale",
            country = "Bharat",
            field = "Bharatiya aadhyatmik vicharak",
            initials = "Os",
            seekh = "Mann ki bhaag-daud ko dekhna seekho. Jo vichaar aaye, use pakdo mat — saans par dhyaan do, mann apne aap shaant hota hai.",
            aajKaAction = "5 minute bina phone ke baitho aur sirf saans ko aate-jaate dekho.",
            gradientStartArgb = 0xFFF97316,
            gradientEndArgb = 0xFFDB2777,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Bhagwan_beweging_gekwetst_door_reclame-affiche_van_het_NRC_met_de_tekst_profeet%2C_Bestanddeelnr_933-0734-cropped.jpg?width=400",
            photoCredit = "Sjakkelien Vollebregt / Anefo, Nationaal Archief",
            photoLicense = "CC0 1.0",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Bhagwan_beweging_gekwetst_door_reclame-affiche_van_het_NRC_met_de_tekst_profeet%2C_Bestanddeelnr_933-0734-cropped.jpg"
        ),
        LegendCard(
            id = "socrates",
            name = "Socrates",
            category = "Sochne Wale",
            country = "Greece",
            field = "Prachin Greek darshnik (470-399 BCE)",
            initials = "So",
            seekh = "Sahi sawaal poochhna aadha jawab hai. Socrates ne sikhaaya ki apni agyaanta ko pehchanna hi gyaan ki shuruaat hai.",
            aajKaAction = "Aaj har jawab se pehle ek sawaal aur poochho — kyun?",
            gradientStartArgb = 0xFF78716C,
            gradientEndArgb = 0xFF44403C,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Socrates_Louvre.jpg?width=400",
            photoCredit = "Eric Gaba (Sting), Louvre bust",
            photoLicense = "CC BY-SA 2.5",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Socrates_Louvre.jpg",
            photoNote = "Murti/bust ki photo hai."
        ),
        LegendCard(
            id = "aristotle",
            name = "Aristotle",
            category = "Sochne Wale",
            country = "Greece",
            field = "Prachin Greek darshnik aur vigyaan ke pita",
            initials = "Ar",
            seekh = "Roz ki aadat hi charitra hai. Aristotle ki seekh hai ki uttamta ek kaam nahi, roz dohraayi jaane wali aadat hai.",
            aajKaAction = "Ek achhi aadat chuno aur use aaj se 7 din bina tode nibhao.",
            gradientStartArgb = 0xFF92400E,
            gradientEndArgb = 0xFF78350F,
            photoUrl = "https://commons.wikimedia.org/wiki/Special:FilePath/Aristotle_Altemps_Inv8575.jpg?width=400",
            photoCredit = "Jastrow, Palazzo Altemps bust",
            photoLicense = "Public domain",
            photoSourceUrl = "https://commons.wikimedia.org/wiki/File:Aristotle_Altemps_Inv8575.jpg",
            photoNote = "Murti/bust ki photo hai."
        ),
        LegendCard(
            id = "satyendra_bose",
            name = "Satyendra Nath Bose",
            category = "Bharat ke Legend",
            country = "Bharat",
            field = "Physicist — Bose-Einstein statistics",
            initials = "SB",
            seekh = "Apna kaam duniya tak pahunchaana bhi seekho. Bose ne apna shodh sahi jagah bheja aur bhautiki ki nayi neev bani.",
            aajKaAction = "Apna ek kaam aaj kisi ke saamne rakho aur raay lo.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "vikram_sarabhai",
            name = "Vikram Sarabhai",
            category = "Bharat ke Legend",
            country = "Bharat",
            field = "Space scientist — ISRO ke sansthapak",
            initials = "VS",
            seekh = "Badi sanstha ek din me nahi banti; sahi log, saaf maksad aur dhairya se banti hai.",
            aajKaAction = "Apne maksad ke liye ek saathi dhundho aur kaam baanto.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "homi_bhabha",
            name = "Homi J. Bhabha",
            category = "Bharat ke Legend",
            country = "Bharat",
            field = "Physicist — Bharatiya parmanu karyakram ke agrani",
            initials = "HB",
            seekh = "Mushkil kshetra me neev rakhna sabse bada kaam hota hai. Pehle seekho, phir apne desh ke liye vyavastha banao.",
            aajKaAction = "Ek mushkil topic ki neev aaj kagaz par saaf likho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "jagadish_bose",
            name = "Jagadish Chandra Bose",
            category = "Bharat ke Legend",
            country = "Bharat",
            field = "Scientist — radio aur paudho par shodh",
            initials = "JB",
            seekh = "Ek hi jigyasa kai kshetro ko jod sakti hai. Sawaal ko seema me mat baandho, saboot se parakho.",
            aajKaAction = "Do alag vishayo ko jodkar ek naya sawaal banao.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "geoffrey_hinton",
            name = "Geoffrey Hinton",
            category = "Tech Legend",
            country = "Britain / Canada",
            field = "AI shodhkarta — neural network",
            initials = "GH",
            seekh = "Jab sab rasta chhod dein, tab bhi saboot aur dhairya se apni baat parakhte raho. AI ki neev aise hi bani.",
            aajKaAction = "Ek purane vichaar ko naye data se phir parakho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "yoshua_bengio",
            name = "Yoshua Bengio",
            category = "Tech Legend",
            country = "France / Canada",
            field = "AI shodhkarta — deep learning",
            initials = "YB",
            seekh = "Gehri seekh ke liye gehra dhyaan chahiye. Chhote sudhaar lambe samay me badi taakat bante hain.",
            aajKaAction = "Aaj ek concept ko bina shortcut ke gehraai se samjho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "yukihiro_matsumoto",
            name = "Yukihiro Matsumoto",
            category = "Tech Legend",
            country = "Japan",
            field = "Ruby programming language ke nirmata",
            initials = "YM",
            seekh = "Tool aisa banao jo insaan ko khushi de. Achha design sirf tez nahi, istemal me aasan bhi hota hai.",
            aajKaAction = "Apne kaam ka ek hissa doosre ke liye aasan banao.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "shuji_nakamura",
            name = "Shuji Nakamura",
            category = "Science Legend",
            country = "Japan / America",
            field = "Engineer — neeli LED",
            initials = "SN",
            seekh = "Chhoti si roshni bhi duniya badal sakti hai, agar uske peeche saalo ki lagan ho.",
            aajKaAction = "Ek chhoti dikkat ko aaj poori lagan se suljhao.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "masatoshi_koshiba",
            name = "Masatoshi Koshiba",
            category = "Science Legend",
            country = "Japan",
            field = "Physicist — neutrino shodh",
            initials = "MK",
            seekh = "Jo dikhai na de, use bhi naapna seekho. Sahi upkaran aur dhairya adrishya sach ko saamne laate hain.",
            aajKaAction = "Apni pragati naapne ka ek saaf tareeka banao.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "grace_hopper",
            name = "Grace Hopper",
            category = "Tech Legend",
            country = "America",
            field = "Computer scientist — compiler agrani",
            initials = "GHp",
            seekh = "Machine ko insaan ki bhasha samjhana hi asli pragati hai. Jatil cheez ko saral banana seekho.",
            aajKaAction = "Ek jatil baat ko aasan shabdo me samjhao.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "katherine_johnson",
            name = "Katherine Johnson",
            category = "Science Legend",
            country = "America",
            field = "Mathematician — NASA antariks yaan ganana",
            initials = "KJ",
            seekh = "Sahi hisaab par bharosa tab banta hai jab har kadam jaancha jaye. Dhyaan hi suraksha hai.",
            aajKaAction = "Apna kaam bhejne se pehle ek baar hisaab jaancho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "margaret_hamilton",
            name = "Margaret Hamilton",
            category = "Tech Legend",
            country = "America",
            field = "Software engineer — Apollo margdarshan software",
            initials = "MH",
            seekh = "Galti hogi, ye maan kar vyavastha banao. Bharosemand software wahi jo mushkil ghadi me sambhale.",
            aajKaAction = "Apne kaam me ek galti pakadne ka jaanch-bindu jodo.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "claude_shannon",
            name = "Claude Shannon",
            category = "Tech Legend",
            country = "America",
            field = "Mathematician — information theory",
            initials = "CS",
            seekh = "Jaankari ko naapna seekh lo to shor aur sach alag dikhne lagte hain.",
            aajKaAction = "Aaj ki jaankari me kaam ki baat alag chhaanto.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "tim_berners_lee",
            name = "Tim Berners-Lee",
            category = "Tech Legend",
            country = "Britain",
            field = "World Wide Web ke aavishkarak",
            initials = "TB",
            seekh = "Gyaan baantne se badhta hai. Web isiliye bada bana kyunki use sabke liye khula rakha gaya.",
            aajKaAction = "Apna seekha hua ek note sabke kaam ke liye saajha karo.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "linus_torvalds",
            name = "Linus Torvalds",
            category = "Tech Legend",
            country = "Finland",
            field = "Linux kernel ke nirmata",
            initials = "LT",
            seekh = "Khula sahyog bade kaam ko aage badhata hai. Apna kaam dikhao, sudhaar suno, behtar banao.",
            aajKaAction = "Apne kaam par ek imaandaar raay maango.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "guido_van_rossum",
            name = "Guido van Rossum",
            category = "Tech Legend",
            country = "Netherlands",
            field = "Python programming language ke nirmata",
            initials = "GV",
            seekh = "Saaf aur padhne layak kaam lambe samay tak chalta hai. Saralta kamzori nahi, taakat hai.",
            aajKaAction = "Apna ek purana kaam saaf aur saral banao.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "nikola_tesla",
            name = "Nikola Tesla",
            category = "Science Legend",
            country = "Serbia / America",
            field = "Inventor — AC bijli vyavastha",
            initials = "NT",
            seekh = "Bada sapna tab sach hota hai jab use vyavastha me badla jaye. Vichaar ke saath prayog bhi karo.",
            aajKaAction = "Apne vichaar ka chhota prayog aaj karo.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "ratan_tata",
            name = "Ratan Tata",
            category = "Tech Legend",
            country = "Bharat",
            field = "Udyogpati — Tata samooh ke purv adhyaksh",
            initials = "RT",
            seekh = "Bharosa aur zimmedari se badi sanstha banti hai. Munafa zaroori hai, par insaan aur desh pehle.",
            aajKaAction = "Apne kaam me ek bharose wala vaada nibhao.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "jrd_tata",
            name = "J.R.D. Tata",
            category = "Tech Legend",
            country = "Bharat",
            field = "Udyogpati — Bharatiya vimanan ke agrani",
            initials = "JT",
            seekh = "Uncha star rakho aur logon ka khayal bhi. Sapna bada ho, par vyavastha roz ki mehnat se bane.",
            aajKaAction = "Apne kaam ka star tay karo aur use likh lo.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "jamsetji_tata",
            name = "Jamsetji Tata",
            category = "Tech Legend",
            country = "Bharat",
            field = "Udyogpati — Tata samooh ke sansthapak",
            initials = "JaT",
            seekh = "Agli peedhi ke liye sochna hi asal udyam hai. Sanstha banao, sirf sauda nahi.",
            aajKaAction = "Ek aisa kaam karo jiska fayda lambe samay tak mile.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "narayana_murthy",
            name = "N.R. Narayana Murthy",
            category = "Tech Legend",
            country = "Bharat",
            field = "Infosys ke sah-sansthapak",
            initials = "NM",
            seekh = "Saadharan shuruaat, saaf hisaab aur duniya bhar ke grahak — Bharatiya software aise khada hua.",
            aajKaAction = "Apne kaam ka hisaab saaf aur likhit rakho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "azim_premji",
            name = "Azim Premji",
            category = "Tech Legend",
            country = "Bharat",
            field = "Wipro ke netritva aur shiksha daan ke liye jaane jaate hain",
            initials = "AP",
            seekh = "Safalta ke saath samaj ko lautana bhi seekho. Sampatti ka sahi upyog shiksha me hai.",
            aajKaAction = "Apna seekha kisi ek ko muft sikhao.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "sabeer_bhatia",
            name = "Sabeer Bhatia",
            category = "Tech Legend",
            country = "Bharat / America",
            field = "Hotmail ke sah-sansthapak",
            initials = "SBh",
            seekh = "Sahi samay par saral upyog pehchanna badi baat hai. Email sabke liye aasan banana hi jeet thi.",
            aajKaAction = "Ek roz ki dikkat ka saral hal dhundho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "vinod_khosla",
            name = "Vinod Khosla",
            category = "Tech Legend",
            country = "Bharat / America",
            field = "Udyami aur niveshak — Sun Microsystems sah-sansthapak",
            initials = "VK",
            seekh = "Nayi takneek par daav lagane ke liye himmat aur jaanch dono chahiye.",
            aajKaAction = "Ek naye vichaar ki chhoti jaanch karo.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "nandan_nilekani",
            name = "Nandan Nilekani",
            category = "Tech Legend",
            country = "Bharat",
            field = "Infosys sah-sansthapak, Aadhaar ke agrani",
            initials = "NN",
            seekh = "Bade paimaane ki vyavastha tab kaam karti hai jab aam aadmi ke liye aasan ho.",
            aajKaAction = "Apne kaam ko aam user ki nazar se dekho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "kiran_mazumdar",
            name = "Kiran Mazumdar-Shaw",
            category = "Science Legend",
            country = "Bharat",
            field = "Biocon ki sansthapak, biotechnology udyami",
            initials = "KM",
            seekh = "Naye kshetra me pehla kadam mushkil hota hai, par wahi pehchan banata hai.",
            aajKaAction = "Ek naye kshetra ki pehli jaankari aaj lo.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "louis_pasteur",
            name = "Louis Pasteur",
            category = "Science Legend",
            country = "France",
            field = "Scientist — germ theory, pasteurization",
            initials = "LP",
            seekh = "Sawaal ko prayog se parakho. Chhota jeev bhi badi bimari ki jad ho sakta hai, saboot hi raasta hai.",
            aajKaAction = "Ek daave ko prayog ya data se parakho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "antoine_lavoisier",
            name = "Antoine Lavoisier",
            category = "Science Legend",
            country = "France",
            field = "Chemist — aadhunik rasayan ki neev",
            initials = "ALa",
            seekh = "Naap-tol ke bina vigyaan adhoora hai. Sahi maap hi sahi nishkarsh deta hai.",
            aajKaAction = "Apne kaam ko naapne ka tareeka tay karo.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "blaise_pascal",
            name = "Blaise Pascal",
            category = "Science Legend",
            country = "France",
            field = "Mathematician aur aavishkarak — Pascaline calculator",
            initials = "BP",
            seekh = "Ganit aur machine ko jodna naye yug ki shuruaat thi. Soch ko upkaran me badlo.",
            aajKaAction = "Apni soch ko ek chhote upkaran ya note me badlo.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "xavier_niel",
            name = "Xavier Niel",
            category = "Tech Legend",
            country = "France",
            field = "Udyami — Free/Iliad ke sansthapak",
            initials = "XN",
            seekh = "Sasti aur sabke liye takneek bazaar badal deti hai. Grahak ka fayda pehle rakho.",
            aajKaAction = "Apne kaam ki keemat aur fayda saaf likho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "jack_ma",
            name = "Jack Ma",
            category = "Tech Legend",
            country = "China",
            field = "Alibaba ke sah-sansthapak",
            initials = "JM",
            seekh = "Chhote vyapari ko duniya se jodna bada kaam hai. Haar ke baad bhi koshish jaari rakho.",
            aajKaAction = "Ek asafalta se seekh likho aur phir koshish karo.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "pony_ma",
            name = "Ma Huateng (Pony Ma)",
            category = "Tech Legend",
            country = "China",
            field = "Tencent ke sah-sansthapak",
            initials = "PM",
            seekh = "Logon ko jodna aur roz ka upyog banana hi takneek ki taakat hai.",
            aajKaAction = "Apne user ki roz ki aadat samjho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "ren_zhengfei",
            name = "Ren Zhengfei",
            category = "Tech Legend",
            country = "China",
            field = "Huawei ke sansthapak",
            initials = "RZ",
            seekh = "Shodh me lagataar nivesh aur dhairya se vishwa star ki takneek banti hai.",
            aajKaAction = "Apni seekh me roz thoda samay nivesh karo.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "lei_jun",
            name = "Lei Jun",
            category = "Tech Legend",
            country = "China",
            field = "Xiaomi ke sah-sansthapak",
            initials = "LJ",
            seekh = "Achhi takneek sahi daam par mile to karodo log judte hain.",
            aajKaAction = "Apne kaam ko sasta aur behtar banane ka ek tareeka dhundho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
        ),
        LegendCard(
            id = "tu_youyou",
            name = "Tu Youyou",
            category = "Science Legend",
            country = "China",
            field = "Scientist — artemisinin, malaria ki dawa",
            initials = "TY",
            seekh = "Purani jaankari ko naye vigyaan se parakhna jeevan bacha sakta hai. Dhairya se shodh karo.",
            aajKaAction = "Ek purani baat ko naye saboot se jaancho.",
            gradientStartArgb = 0xFF315C5B,
            gradientEndArgb = 0xFFB85C38,
            photoNote = "Legal photo ki pakki jaanch baki hai, isliye imaandari se monogram rakha hai."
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
