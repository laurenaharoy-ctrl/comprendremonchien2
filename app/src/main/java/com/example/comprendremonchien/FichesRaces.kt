package com.laurena.comprendremonchien

// ═══════════════════════════════════════════════════════════
// RACES PRÉCISES + FICHES RACES (déc. 2026)
// Après la famille, l'appli demande la race précise (liste courte
// propre à la famille, + « Autre race »). Pour chaque race qui a une
// fiche sur laurenaharoy.com : encadré court (comportements, santé,
// espérance de vie) et lien vers la fiche dans la langue de l'appli.
// ═══════════════════════════════════════════════════════════

data class RaceChien(val cle: String?, val fr: String, val en: String, val de: String, val es: String) {
    fun nom(): String = tr(fr, en, de, es)
}

data class FicheRace(val comportement: String, val sante: String, val esperanceVie: String, val url: String)

private const val SITE = "https://www.laurenaharoy.com"

/** Identifiants des questions « race précise », dans l'ordre des familles de race_categorie (le croisé n'en a pas). */
val idsQuestionsRacePrecise = listOf(
    "race_precise_bergers", "race_precise_retrievers", "race_precise_terriers", "race_precise_molosses",
    "race_precise_nordiques", "race_precise_levriers", "race_precise_nains", "race_precise_chasse"
)

private fun r(cle: String?, fr: String, en: String, de: String, es: String) = RaceChien(cle, fr, en, de, es)

/** Races par famille (index identique à la question race_categorie). */
val racesParFamille: List<List<RaceChien>> = listOf(
    // 0 — Chiens de berger & troupeau
    listOf(
        r("border-collie", "Border Collie", "Border Collie", "Border Collie", "Border collie"),
        r("berger-allemand", "Berger Allemand", "German Shepherd", "Deutscher Schäferhund", "Pastor alemán"),
        r("berger-australien", "Berger Australien", "Australian Shepherd", "Australian Shepherd", "Pastor australiano"),
        r("berger-malinois", "Berger Belge Malinois", "Belgian Malinois", "Belgischer Schäferhund Malinois", "Pastor belga malinois"),
        r("berger-belge-tervueren", "Berger Belge Tervueren", "Belgian Tervueren", "Belgischer Schäferhund Tervueren", "Pastor belga tervueren"),
        r("berger-blanc-suisse", "Berger Blanc Suisse", "White Swiss Shepherd", "Weißer Schweizer Schäferhund", "Pastor blanco suizo"),
        r("berger-de-brie", "Berger de Brie (Briard)", "Briard", "Briard", "Pastor de Brie"),
        r("berger-des-pyrenees", "Berger des Pyrénées", "Pyrenean Shepherd", "Pyrenäen-Schäferhund", "Pastor de los Pirineos"),
        r("berger-des-shetland", "Berger des Shetland", "Shetland Sheepdog", "Sheltie", "Pastor de Shetland"),
        r("bobtail", "Bobtail", "Old English Sheepdog", "Bobtail", "Bobtail"),
        r("bouvier-des-flandres", "Bouvier des Flandres", "Bouvier des Flandres", "Bouvier des Flandres", "Boyero de Flandes"),
        r("chien-loup-tchecoslovaque", "Chien-loup tchécoslovaque", "Czechoslovakian Wolfdog", "Tschechoslowakischer Wolfhund", "Perro lobo checoslovaco"),
        r("colley", "Colley", "Collie", "Collie", "Collie"),
        r("patou", "Patou (Montagne des Pyrénées)", "Pyrenean Mountain Dog", "Pyrenäenberghund", "Perro de montaña de los Pirineos")
    ),
    // 1 — Retrievers & Spaniels
    listOf(
        r("cavalier-king-charles", "Cavalier King Charles", "Cavalier King Charles Spaniel", "Cavalier King Charles Spaniel", "Cavalier King Charles spaniel"),
        r("chien-d-eau-espagnol", "Chien d'eau espagnol", "Spanish Water Dog", "Spanischer Wasserhund", "Perro de agua español"),
        r("cocker-americain", "Cocker Américain", "American Cocker Spaniel", "American Cocker Spaniel", "Cocker spaniel americano"),
        r("cocker-anglais", "Cocker Spaniel Anglais", "English Cocker Spaniel", "English Cocker Spaniel", "Cocker spaniel inglés"),
        r("flat-coated-retriever", "Flat-Coated Retriever", "Flat-Coated Retriever", "Flat-Coated Retriever", "Flat-coated retriever"),
        r("golden-retriever", "Golden Retriever", "Golden Retriever", "Golden Retriever", "Golden retriever"),
        r("labrador-retriever", "Labrador Retriever", "Labrador Retriever", "Labrador Retriever", "Labrador retriever"),
        r("retriever-de-la-nouvelle-ecosse", "Nova Scotia Duck Tolling Retriever", "Nova Scotia Duck Tolling Retriever", "Nova Scotia Duck Tolling Retriever", "Retriever de Nueva Escocia (duck tolling)"),
        r("springer-anglais", "Springer Spaniel", "Springer Spaniel", "Springer Spaniel", "Springer spaniel")
    ),
    // 2 — Terriers
    listOf(
        r("airedale-terrier", "Airedale Terrier", "Airedale Terrier", "Airedale Terrier", "Airedale terrier"),
        r("american-staffordshire-terrier", "American Staffordshire Terrier", "American Staffordshire Terrier", "American Staffordshire Terrier", "American Staffordshire terrier"),
        r("border-terrier", "Border Terrier", "Border Terrier", "Border Terrier", "Border terrier"),
        r("bull-terrier", "Bull Terrier", "Bull Terrier", "Bullterrier", "Bull terrier"),
        r("cairn-terrier", "Cairn Terrier", "Cairn Terrier", "Cairn Terrier", "Cairn terrier"),
        r("fox-terrier", "Fox Terrier", "Fox Terrier", "Foxterrier", "Fox terrier"),
        r("jack-russell-terrier", "Jack Russell Terrier", "Jack Russell Terrier", "Jack Russell Terrier", "Jack Russell terrier"),
        r("staffordshire-bull-terrier", "Staffordshire Bull Terrier", "Staffordshire Bull Terrier", "Staffordshire Bullterrier", "Staffordshire bull terrier"),
        r("west-highland-white-terrier", "West Highland White Terrier", "West Highland White Terrier", "West Highland White Terrier", "West Highland white terrier"),
        r("yorkshire", "Yorkshire Terrier", "Yorkshire Terrier", "Yorkshire Terrier", "Yorkshire terrier")
    ),
    // 3 — Molosses & Dogues
    listOf(
        r("american-bulldog", "American Bulldog", "American Bulldog", "Amerikanische Bulldogge", "Bulldog americano"),
        r("bouledogue-anglais", "Bouledogue Anglais", "English Bulldog", "Englische Bulldogge", "Bulldog inglés"),
        r("bouledogue-francais", "Bouledogue Français", "French Bulldog", "Französische Bulldogge", "Bulldog francés"),
        r("bouvier-bernois", "Bouvier bernois", "Bernese Mountain Dog", "Berner Sennenhund", "Boyero de Berna"),
        r("boxer", "Boxer", "Boxer", "Boxer", "Bóxer"),
        r("cane-corso", "Cane Corso", "Cane Corso", "Cane Corso", "Cane corso"),
        r("dobermann", "Dobermann", "Doberman", "Dobermann", "Doberman"),
        r("dogue-allemand", "Dogue Allemand", "Great Dane", "Deutsche Dogge", "Gran danés"),
        r("dogue-de-bordeaux", "Dogue de Bordeaux", "Dogue de Bordeaux", "Bordeauxdogge", "Dogo de Burdeos"),
        r("mastiff", "Mastiff", "Mastiff", "Mastiff", "Mastín inglés"),
        r("matin-de-naples", "Mâtin de Naples", "Neapolitan Mastiff", "Mastino Napoletano", "Mastín napolitano"),
        r("rottweiler", "Rottweiler", "Rottweiler", "Rottweiler", "Rottweiler"),
        r("saint-bernard", "Saint-Bernard", "Saint Bernard", "Bernhardiner", "San Bernardo"),
        r("shar-pei", "Shar Pei", "Shar Pei", "Shar Pei", "Shar pei"),
        r("terre-neuve", "Terre-neuve", "Newfoundland", "Neufundländer", "Terranova")
    ),
    // 4 — Chiens nordiques & primitifs
    listOf(
        r("akita-americain", "Akita américain", "American Akita", "Amerikanischer Akita", "Akita americano"),
        r("akita-inu", "Akita Inu", "Akita Inu", "Akita Inu", "Akita inu"),
        r("basenji", "Basenji", "Basenji", "Basenji", "Basenji"),
        r("chow-chow", "Chow Chow", "Chow Chow", "Chow-Chow", "Chow chow"),
        r("chien-du-groenland", "Groenlandais", "Greenland Dog", "Grönlandhund", "Perro de Groenlandia"),
        r("husky-siberien", "Husky Sibérien", "Siberian Husky", "Siberian Husky", "Husky siberiano"),
        r("malamute-d-alaska", "Malamute d'Alaska", "Alaskan Malamute", "Alaskan Malamute", "Malamute de Alaska"),
        r("samoyede", "Samoyède", "Samoyed", "Samojede", "Samoyedo"),
        r("shiba-inu", "Shiba Inu", "Shiba Inu", "Shiba Inu", "Shiba inu"),
        r("spitz-allemand", "Spitz Allemand", "German Spitz", "Deutscher Spitz", "Spitz alemán")
    ),
    // 5 — Lévriers & Races de course
    listOf(
        r("levrier-afghan", "Afghan Hound", "Afghan Hound", "Afghanischer Windhund", "Lebrel afgano"),
        r("barzoi", "Borzoi", "Borzoi", "Barsoi", "Borzoi"),
        r("galgo-espagnol", "Galgo Espagnol", "Spanish Galgo", "Galgo Español", "Galgo español"),
        r("greyhound", "Greyhound", "Greyhound", "Greyhound", "Greyhound"),
        r("levrier-irlandais", "Lévrier Irlandais", "Irish Wolfhound", "Irischer Wolfshund", "Lebrel irlandés"),
        r("levrier-italien", "Lévrier Italien", "Italian Greyhound", "Italienisches Windspiel", "Lebrel italiano"),
        r("saluki", "Saluki", "Saluki", "Saluki", "Saluki"),
        r("whippet", "Whippet", "Whippet", "Whippet", "Whippet")
    ),
    // 6 — Races naines & compagnie
    listOf(
        r("bichon-frise", "Bichon Frisé", "Bichon Frisé", "Bichon Frisé", "Bichón frisé"),
        r("caniche", "Caniche Nain", "Miniature Poodle", "Zwergpudel", "Caniche enano"),
        r("caniche", "Caniche Toy", "Toy Poodle", "Toypudel", "Caniche toy"),
        r("carlin", "Carlin", "Pug", "Mops", "Carlino"),
        r("chihuahua", "Chihuahua", "Chihuahua", "Chihuahua", "Chihuahua"),
        r("coton-de-tulear", "Coton de Tuléar", "Coton de Tulear", "Coton de Tuléar", "Coton de Tulear"),
        r("havanais", "Havanais", "Havanese", "Havaneser", "Bichón habanero"),
        r("lhassa-apso", "Lhassa Apso", "Lhasa Apso", "Lhasa Apso", "Lhasa apso"),
        r("bichon-maltais", "Maltais", "Maltese", "Malteser", "Bichón maltés"),
        r("pekinois", "Pékinois", "Pekingese", "Pekinese", "Pequinés"),
        r("schnauzer-nain", "Schnauzer nain", "Miniature Schnauzer", "Zwergschnauzer", "Schnauzer miniatura"),
        r("shih-tzu", "Shih Tzu", "Shih Tzu", "Shih Tzu", "Shih tzu"),
        r("spitz-nain", "Spitz Nain (Poméranien)", "Pomeranian", "Zwergspitz (Pomeranian)", "Pomerania")
    ),
    // 7 — Chiens de chasse & pisteurs
    listOf(
        r("basset-hound", "Basset Hound", "Basset Hound", "Basset Hound", "Basset hound"),
        r("beagle", "Beagle", "Beagle", "Beagle", "Beagle"),
        r("braque-allemand", "Braque Allemand", "German Shorthaired Pointer", "Deutsch Kurzhaar", "Braco alemán"),
        r("braque-de-weimar", "Braque de Weimar", "Weimaraner", "Weimaraner", "Braco de Weimar"),
        r("dalmatien", "Dalmatien", "Dalmatian", "Dalmatiner", "Dálmata"),
        r("epagneul-breton", "Épagneul Breton", "Brittany Spaniel", "Epagneul Breton", "Epagneul bretón"),
        r("pointer", "Pointer", "Pointer", "Pointer", "Pointer"),
        r("rhodesian-ridgeback", "Rhodesian Ridgeback", "Rhodesian Ridgeback", "Rhodesian Ridgeback", "Rhodesian ridgeback"),
        r("setter-anglais", "Setter anglais", "English Setter", "English Setter", "Setter inglés"),
        r("setter-irlandais", "Setter Irlandais", "Irish Setter", "Irish Red Setter", "Setter irlandés"),
        r("teckel", "Teckel", "Dachshund", "Dackel", "Teckel"),
        r("vizsla", "Vizsla", "Vizsla", "Magyar Vizsla", "Vizsla")
    )
)

fun libelleAutreRace(): String = tr("Autre race", "Other breed", "Andere Rasse", "Otra raza")

/** Options affichées pour une famille : races de la famille, puis « Autre race ». */
fun optionsRacePrecise(famille: Int): List<String> =
    racesParFamille[famille].map { it.nom() } + libelleAutreRace()

/** Nom de la race précise choisie (null si « Autre race » ou pas de réponse). */
fun racePreciseChoisie(reponsesChoix: Map<String, Int>): String? {
    val famille = reponsesChoix["race_categorie"] ?: return null
    val id = idsQuestionsRacePrecise.getOrNull(famille) ?: return null
    val index = reponsesChoix[id] ?: return null
    return racesParFamille[famille].getOrNull(index)?.nom()
}

/** Retrouve la race à partir de son nom (dans n'importe quelle langue, pour les anciens bilans). */
private fun raceParNom(nom: String): RaceChien? = racesParFamille.flatten().firstOrNull {
    listOf(it.fr, it.en, it.de, it.es).any { n -> n.equals(nom, ignoreCase = true) }
}

private fun url(cle: String): String {
    val s = slugs[cle] ?: return "$SITE/fr/races/$cle/"
    return when (appLang()) {
        AppLang.EN -> "$SITE/en/breeds/${s[0]}/"
        AppLang.DE -> "$SITE/de/rassen/${s[1]}/"
        AppLang.ES -> "$SITE/es/razas/${s[2]}/"
        else -> "$SITE/fr/races/$cle/"
    }
}

/** Fiche à afficher pour une race précise (null si la race n'a pas de fiche). */
fun ficheRacePourNom(nom: String?): FicheRace? {
    if (nom.isNullOrBlank()) return null
    val cle = raceParNom(nom)?.cle ?: return null
    val t = textes[cle] ?: return null
    return FicheRace(tr(t[0], t[1], t[2], t[3]), tr(t[4], t[5], t[6], t[7]), tr(t[8], t[9], t[10], t[11]), url(cle))
}

fun titreFicheComportement(): String = tr("Ce qui peut expliquer certains comportements", "What can explain some behaviors", "Was manches Verhalten erklären kann", "Lo que puede explicar ciertos comportamientos")
fun titreFicheSante(): String = tr("Santé à surveiller", "Health points to watch", "Gesundheit im Blick", "Salud a vigilar")
fun titreFicheEsperance(): String = tr("Espérance de vie", "Life expectancy", "Lebenserwartung", "Esperanza de vida")
fun boutonFicheComplete(): String = tr("Lire la fiche complète", "Read the full breed guide", "Das ganze Rasseporträt lesen", "Leer la ficha completa")

// Adresses des fiches traduites : anglais, allemand, espagnol
private val slugs: Map<String, List<String>> = mapOf(
    "akita-americain" to listOf("american-akita", "american-akita", "akita-americano"),
    "akita-inu" to listOf("akita-inu", "akita-inu", "akita-inu"),
    "american-bulldog" to listOf("american-bulldog", "amerikanische-bulldogge", "bulldog-americano"),
    "american-staffordshire-terrier" to listOf("american-staffordshire-terrier", "american-staffordshire-terrier", "american-staffordshire-terrier"),
    "beagle" to listOf("beagle", "beagle", "beagle"),
    "berger-allemand" to listOf("german-shepherd", "deutscher-schaeferhund", "pastor-aleman"),
    "berger-australien" to listOf("He nips at heels and tries to herd, especially children, and chases anything that moves (bikes, joggers). Hyperactive if he doesn't get enough exercise, he may be wary of strangers and sensitive to noise, and copes badly with being alone. He is prone to hypersensitivity-hyperactivity syndrome (HSHA).", "australian-shepherd", "Er zwickt in die Fersen und versucht zu hüten, vor allem Kinder, und jagt allem nach, was sich bewegt (Fahrräder, Jogger). Ohne genug Auslastung wird er hyperaktiv, kann Fremden gegenüber misstrauisch und geräuschempfindlich sein und verkraftet das Alleinsein schlecht. Er neigt zum Hypersensibilitäts-Hyperaktivitäts-Syndrom (HSHA)."),
    "Pellizca los talones e intenta reunir, sobre todo a los niños, y persigue todo lo que se mueve (bicis, corredores). Hiperactivo si no se desgasta, puede desconfiar de los desconocidos y ser sensible a los ruidos, y lleva mal la soledad. Es propenso al síndrome de hipersensibilidad-hiperactividad (HSHA)." to listOf("white-swiss-shepherd", "weisser-schweizer-schaeferhund", "pastor-blanco-suizo"),
    "berger-des-shetland" to listOf("shetland-sheepdog", "sheltie", "pastor-de-shetland"),
    "berger-malinois" to listOf("belgian-malinois", "malinois", "pastor-belga-malinois"),
    "bichon-frise" to listOf("bichon-frise", "bichon-frise", "bichon-frise"),
    "bichon-maltais" to listOf("maltese", "malteser", "bichon-maltes"),
    "bobtail" to listOf("old-english-sheepdog", "bobtail", "bobtail"),
    "border-collie" to listOf("border-collie", "border-collie", "border-collie"),
    "border-terrier" to listOf("border-terrier", "border-terrier", "border-terrier"),
    "bouledogue-anglais" to listOf("english-bulldog", "englische-bulldogge", "bulldog-ingles"),
    "bouledogue-francais" to listOf("french-bulldog", "franzoesische-bulldogge", "bulldog-frances"),
    "bouvier-bernois" to listOf("bernese-mountain-dog", "berner-sennenhund", "boyero-de-berna"),
    "bouvier-des-flandres" to listOf("bouvier-des-flandres", "bouvier-des-flandres", "boyero-de-flandes"),
    "boxer" to listOf("boxer", "boxer", "boxer"),
    "braque-allemand" to listOf("german-shorthaired-pointer", "deutsch-kurzhaar", "braco-aleman"),
    "bull-terrier" to listOf("bull-terrier", "bullterrier", "bull-terrier"),
    "cane-corso" to listOf("cane-corso", "cane-corso", "cane-corso"),
    "caniche" to listOf("poodle", "pudel", "caniche"),
    "carlin" to listOf("pug", "mops", "carlino"),
    "cavalier-king-charles" to listOf("cavalier-king-charles-spaniel", "cavalier-king-charles-spaniel", "cavalier-king-charles"),
    "chien-d-eau-espagnol" to listOf("spanish-water-dog", "spanischer-wasserhund", "perro-de-agua-espanol"),
    "chien-loup-tchecoslovaque" to listOf("czechoslovakian-wolfdog", "tschechoslowakischer-wolfhund", "perro-lobo-checoslovaco"),
    "chihuahua" to listOf("chihuahua", "chihuahua", "chihuahua"),
    "cocker-americain" to listOf("american-cocker-spaniel", "amerikanischer-cocker-spaniel", "cocker-americano"),
    "cocker-anglais" to listOf("english-cocker-spaniel", "english-cocker-spaniel", "cocker-spaniel-ingles"),
    "colley" to listOf("rough-collie", "collie", "collie"),
    "coton-de-tulear" to listOf("coton-de-tulear", "coton-de-tulear", "coton-de-tulear"),
    "dalmatien" to listOf("dalmatian", "dalmatiner", "dalmata"),
    "dobermann" to listOf("doberman", "dobermann", "doberman"),
    "dogue-de-bordeaux" to listOf("dogue-de-bordeaux", "bordeauxdogge", "dogo-de-burdeos"),
    "epagneul-breton" to listOf("brittany-spaniel", "epagneul-breton", "epagneul-breton"),
    "golden-retriever" to listOf("golden-retriever", "golden-retriever", "golden-retriever"),
    "havanais" to listOf("havanese", "havaneser", "bichon-habanero"),
    "husky-siberien" to listOf("siberian-husky", "siberian-husky", "husky-siberiano"),
    "jack-russell-terrier" to listOf("jack-russell-terrier", "jack-russell-terrier", "jack-russell-terrier"),
    "labrador-retriever" to listOf("labrador-retriever", "labrador-retriever", "labrador-retriever"),
    "matin-de-naples" to listOf("neapolitan-mastiff", "mastino-napoletano", "mastin-napolitano"),
    "patou" to listOf("pyrenean-mountain-dog", "pyrenaeenberghund", "perro-de-montana-de-los-pirineos"),
    "rottweiler" to listOf("rottweiler", "rottweiler", "rottweiler"),
    "saint-bernard" to listOf("saint-bernard", "bernhardiner", "san-bernardo"),
    "schnauzer-nain" to listOf("miniature-schnauzer", "zwergschnauzer", "schnauzer-miniatura"),
    "setter-anglais" to listOf("english-setter", "english-setter", "setter-ingles"),
    "shiba-inu" to listOf("shiba-inu", "shiba-inu", "shiba-inu"),
    "shih-tzu" to listOf("shih-tzu", "shih-tzu", "shih-tzu"),
    "spitz-nain" to listOf("pomeranian", "zwergspitz", "pomerania"),
    "springer-anglais" to listOf("english-springer-spaniel", "english-springer-spaniel", "springer-spaniel-ingles"),
    "staffordshire-bull-terrier" to listOf("staffordshire-bull-terrier", "staffordshire-bullterrier", "staffordshire-bull-terrier"),
    "teckel" to listOf("dachshund", "dackel", "teckel"),
    "terre-neuve" to listOf("newfoundland", "neufundlaender", "terranova"),
    "yorkshire" to listOf("yorkshire-terrier", "yorkshire-terrier", "yorkshire-terrier"),
    "west-highland-white-terrier" to listOf("west-highland-white-terrier", "west-highland-white-terrier", "west-highland-white-terrier"),
    "shar-pei" to listOf("shar-pei", "shar-pei", "shar-pei"),
    "malamute-d-alaska" to listOf("alaskan-malamute", "alaskan-malamute", "malamute-de-alaska"),
    "samoyede" to listOf("samoyed", "samojede", "samoyedo"),
    "dogue-allemand" to listOf("great-dane", "deutsche-dogge", "gran-danes"),
    "braque-de-weimar" to listOf("weimaraner", "weimaraner", "braco-de-weimar"),
    "whippet" to listOf("whippet", "whippet", "whippet"),
    "chow-chow" to listOf("chow-chow", "chow-chow", "chow-chow"),
    "basenji" to listOf("basenji", "basenji", "basenji"),
    "spitz-allemand" to listOf("german-spitz", "deutscher-spitz", "spitz-aleman"),
    "chien-du-groenland" to listOf("greenland-dog", "groenlandhund", "perro-de-groenlandia"),
    "greyhound" to listOf("greyhound", "greyhound", "greyhound"),
    "galgo-espagnol" to listOf("spanish-galgo", "galgo-espanol", "galgo-espanol"),
    "levrier-italien" to listOf("italian-greyhound", "italienisches-windspiel", "lebrel-italiano"),
    "levrier-afghan" to listOf("afghan-hound", "afghanischer-windhund", "lebrel-afgano"),
    "barzoi" to listOf("borzoi", "barsoi", "borzoi"),
    "levrier-irlandais" to listOf("irish-wolfhound", "irischer-wolfshund", "lebrel-irlandes"),
    "saluki" to listOf("saluki", "saluki", "saluki"),
    "berger-belge-tervueren" to listOf("belgian-tervuren", "tervueren", "pastor-belga-tervueren"),
    "berger-de-brie" to listOf("briard", "briard", "pastor-de-brie"),
    "berger-des-pyrenees" to listOf("pyrenean-shepherd", "pyrenaeen-schaeferhund", "pastor-de-los-pirineos"),
    "flat-coated-retriever" to listOf("flat-coated-retriever", "flat-coated-retriever", "flat-coated-retriever"),
    "retriever-de-la-nouvelle-ecosse" to listOf("nova-scotia-duck-tolling-retriever", "nova-scotia-duck-tolling-retriever", "retriever-de-nueva-escocia"),
    "airedale-terrier" to listOf("airedale-terrier", "airedale-terrier", "airedale-terrier"),
    "cairn-terrier" to listOf("cairn-terrier", "cairn-terrier", "cairn-terrier"),
    "fox-terrier" to listOf("fox-terrier", "foxterrier", "fox-terrier"),
    "mastiff" to listOf("mastiff", "mastiff", "mastiff"),
    "lhassa-apso" to listOf("lhasa-apso", "lhasa-apso", "lhasa-apso"),
    "pekinois" to listOf("pekingese", "pekinese", "pekines"),
    "basset-hound" to listOf("basset-hound", "basset-hound", "basset-hound"),
    "pointer" to listOf("pointer", "pointer", "pointer"),
    "rhodesian-ridgeback" to listOf("rhodesian-ridgeback", "rhodesian-ridgeback", "rhodesian-ridgeback"),
    "setter-irlandais" to listOf("irish-setter", "irish-red-setter", "setter-irlandes"),
    "vizsla" to listOf("vizsla", "vizsla", "vizsla")
)

// Textes : comportement (fr, en, de, es), santé (fr, en, de, es), espérance de vie (fr, en, de, es)
private val textes: Map<String, List<String>> = mapOf(

    "border-collie" to listOf(
        "Il peut fixer ou poursuivre tout ce qui bouge (voitures, vélos, ombres, la balle) jusqu'à l'obsession, et tourner autour des enfants en pinçant les talons. Souvent sensible aux bruits, il s'agite, aboie et détruit s'il ne travaille pas assez. Il est sujet au syndrome HSHA.",
        "He may fixate on or chase anything that moves (cars, bikes, shadows, the ball) to the point of obsession, and circle children while nipping at their heels. Often sensitive to noise, he becomes restless, barks and destroys things if he doesn't work enough. He is prone to hypersensitivity-hyperactivity syndrome (HSHA).",
        "Er kann alles fixieren oder verfolgen, was sich bewegt (Autos, Fahrräder, Schatten, den Ball), bis zur Besessenheit, und Kinder umkreisen und in die Fersen zwicken. Oft geräuschempfindlich, wird er unruhig, bellt und zerstört, wenn er nicht genug Arbeit hat. Er neigt zum Hypersensibilitäts-Hyperaktivitäts-Syndrom (HSHA).",
        "Puede fijarse en todo lo que se mueve o perseguirlo (coches, bicis, sombras, la pelota) hasta la obsesión, y rodear a los niños pellizcándoles los talones. A menudo sensible a los ruidos, se agita, ladra y destroza si no trabaja lo suficiente. Es propenso al síndrome de hipersensibilidad-hiperactividad (HSHA).",
        "Anomalie de l'œil du colley, céroïde-lipofuscinose neuronale, épilepsie, dysplasie de la hanche, surdité en vieillissant.",
        "Collie eye anomaly, neuronal ceroid lipofuscinosis, epilepsy, hip dysplasia, hearing loss with age.",
        "Collie-Augen-Anomalie, neuronale Ceroid-Lipofuszinose, Epilepsie, Hüftdysplasie, Schwerhörigkeit im Alter.",
        "Anomalía del ojo del collie, lipofuscinosis ceroidea neuronal, epilepsia, displasia de cadera, sordera con la edad.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "berger-allemand" to listOf(
        "Gardien naturel, il peut se montrer méfiant ou menaçant envers les inconnus s'il a été peu socialisé, et réactif envers les autres chiens, surtout en laisse. Il vit mal la solitude. L'ennui et le stress peuvent mener à des troubles compulsifs (il court après sa queue, se lèche).",
        "A natural guardian, he may be wary or threatening toward strangers if poorly socialized, and reactive toward other dogs, especially on leash. He copes badly with being alone. Boredom and stress can lead to compulsive behaviors (tail chasing, licking).",
        "Als geborener Wächter kann er Fremden gegenüber misstrauisch oder drohend sein, wenn er wenig sozialisiert wurde, und auf andere Hunde reagieren, vor allem an der Leine. Das Alleinsein verkraftet er schlecht. Langeweile und Stress können zu Zwangsverhalten führen (Schwanzjagen, Lecken).",
        "Guardián nato, puede mostrarse desconfiado o amenazante con los desconocidos si está poco socializado, y reactivo con otros perros, sobre todo con correa. Lleva mal la soledad. El aburrimiento y el estrés pueden llevar a conductas compulsivas (perseguirse la cola, lamerse).",
        "Dysplasie de la hanche et du coude, myélopathie dégénérative, dilatation-torsion de l'estomac, insuffisance pancréatique, allergies et furonculose anale. La douleur peut le rendre irritable quand on le touche.",
        "Hip and elbow dysplasia, degenerative myelopathy, gastric dilatation-volvulus, pancreatic insufficiency, allergies and anal furunculosis. Pain can make him irritable when touched.",
        "Hüft- und Ellenbogendysplasie, degenerative Myelopathie, Magendrehung, Pankreasinsuffizienz, Allergien und Analfurunkulose. Schmerzen können ihn bei Berührung reizbar machen.",
        "Displasia de cadera y de codo, mielopatía degenerativa, dilatación-torsión gástrica, insuficiencia pancreática, alergias y forunculosis anal. El dolor puede volverlo irritable cuando lo tocan.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "berger-australien" to listOf(
        "Il pince les talons et cherche à rassembler, surtout les enfants, et poursuit ce qui bouge (vélos, joggeurs). Hyperactif s'il ne se dépense pas, il peut être méfiant envers les inconnus et sensible aux bruits, et vit mal la solitude. Il est sujet au syndrome HSHA.",
        "He nips at heels and tries to herd, especially children, and chases anything that moves (bikes, joggers). Hyperactive if he doesn't burn off energy, he may be wary of strangers, sensitive to noise, and copes badly with being alone. He is prone to hypersensitivity-hyperactivity syndrome (HSHA).",
        "Er zwickt in die Fersen und will zusammentreiben, vor allem Kinder, und verfolgt alles, was sich bewegt (Fahrräder, Jogger). Ohne genug Auslastung wird er hyperaktiv, kann Fremden gegenüber misstrauisch und geräuschempfindlich sein und verkraftet das Alleinsein schlecht. Er neigt zum HSHA-Syndrom.",
        "Pellizca los talones e intenta reunir, sobre todo a los niños, y persigue todo lo que se mueve (bicis, corredores). Hiperactivo si no se desgasta, puede desconfiar de los desconocidos, ser sensible a los ruidos y llevar mal la soledad. Es propenso al síndrome HSHA.",
        "Sensibilité à certains médicaments (gène MDR1, à signaler au vétérinaire), épilepsie, problèmes des yeux, dysplasie de la hanche et du coude, hypothyroïdie.",
        "Sensitivity to some medications (MDR1 gene, always tell your vet), epilepsy, eye problems, hip and elbow dysplasia, hypothyroidism.",
        "Empfindlichkeit gegenüber bestimmten Medikamenten (MDR1-Gen, immer dem Tierarzt sagen), Epilepsie, Augenprobleme, Hüft- und Ellenbogendysplasie, Schilddrüsenunterfunktion.",
        "Sensibilidad a ciertos medicamentos (gen MDR1, avísalo siempre al veterinario), epilepsia, problemas oculares, displasia de cadera y de codo, hipotiroidismo.",
        "12 à 14 ans, parfois plus", "12 to 14 years, sometimes longer", "12 bis 14 Jahre, manchmal länger", "de 12 a 14 años, a veces más"),

    "berger-malinois" to listOf(
        "Sans assez de travail, il devient hyperactif et frustré, jusqu'aux troubles compulsifs (il tourne sur lui-même, chasse les ombres). Il attrape facilement mains et vêtements, poursuit ce qui bouge, se montre protecteur et méfiant, et vit mal la solitude. Il est sujet au syndrome HSHA.",
        "Without enough work, he becomes hyperactive and frustrated, even developing compulsive behaviors (spinning, chasing shadows). He easily grabs hands and clothes, chases moving things, is protective and wary, and copes badly with being alone. He is prone to hypersensitivity-hyperactivity syndrome (HSHA).",
        "Ohne genug Arbeit wird er hyperaktiv und frustriert, bis hin zu Zwangsverhalten (Drehen, Schatten jagen). Er schnappt leicht nach Händen und Kleidung, verfolgt Bewegtes, ist beschützend und misstrauisch und verkraftet das Alleinsein schlecht. Er neigt zum HSHA-Syndrom.",
        "Sin suficiente trabajo, se vuelve hiperactivo y frustrado, hasta llegar a conductas compulsivas (girar sobre sí mismo, perseguir sombras). Agarra fácilmente manos y ropa, persigue lo que se mueve, es protector y desconfiado, y lleva mal la soledad. Es propenso al síndrome HSHA.",
        "Dysplasie de la hanche et du coude, épilepsie, cataracte et atrophie de la rétine, hypothyroïdie, blessures sportives. Une douleur peut expliquer un changement de comportement.",
        "Hip and elbow dysplasia, epilepsy, cataracts and retinal atrophy, hypothyroidism, sports injuries. Pain can explain a change in behavior.",
        "Hüft- und Ellenbogendysplasie, Epilepsie, Katarakt und Netzhautatrophie, Schilddrüsenunterfunktion, Sportverletzungen. Schmerzen können eine Verhaltensänderung erklären.",
        "Displasia de cadera y de codo, epilepsia, cataratas y atrofia de retina, hipotiroidismo, lesiones deportivas. Un dolor puede explicar un cambio de comportamiento.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "berger-blanc-suisse" to listOf(
        "Réservé, parfois craintif avec les inconnus, il est très bavard (aboiements, gémissements). Très attaché, il vit mal la solitude, vous suit partout et peut être protecteur de la maison.",
        "Reserved, sometimes fearful with strangers, he is very vocal (barking, whining). Very attached, he copes badly with being alone, follows you everywhere and may be protective of the home.",
        "Zurückhaltend, manchmal ängstlich gegenüber Fremden, ist er sehr gesprächig (Bellen, Winseln). Sehr anhänglich, verkraftet er das Alleinsein schlecht, folgt Ihnen überallhin und kann das Haus beschützen.",
        "Reservado, a veces miedoso con los desconocidos, es muy hablador (ladridos, gemidos). Muy apegado, lleva mal la soledad, te sigue a todas partes y puede ser protector de la casa.",
        "Dysplasie de la hanche et du coude, gène MDR1, allergies de peau, dilatation-torsion de l'estomac, myélopathie dégénérative.",
        "Hip and elbow dysplasia, MDR1 gene, skin allergies, gastric dilatation-volvulus, degenerative myelopathy.",
        "Hüft- und Ellenbogendysplasie, MDR1-Gen, Hautallergien, Magendrehung, degenerative Myelopathie.",
        "Displasia de cadera y de codo, gen MDR1, alergias de piel, dilatación-torsión gástrica, mielopatía degenerativa.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "berger-des-shetland" to listOf(
        "Très bavard, il aboie d'excitation ou pour rassembler. Souvent timide avec les inconnus et sensible aux bruits, il peut poursuivre vélos et joggeurs ou pincer les chevilles des enfants, et vit mal la solitude.",
        "Very vocal, he barks from excitement or to herd. Often shy with strangers and sensitive to noise, he may chase bikes and joggers or nip children's ankles, and copes badly with being alone.",
        "Sehr gesprächig, bellt er vor Aufregung oder um zusammenzutreiben. Oft schüchtern gegenüber Fremden und geräuschempfindlich, kann er Fahrräder und Jogger verfolgen oder Kindern in die Knöchel zwicken und verkraftet das Alleinsein schlecht.",
        "Muy hablador, ladra de excitación o para reunir. A menudo tímido con los desconocidos y sensible a los ruidos, puede perseguir bicis y corredores o pellizcar los tobillos de los niños, y lleva mal la soledad.",
        "Gène MDR1, anomalie de l'œil du colley et atrophie de la rétine, hypothyroïdie, dermatomyosite, mucocèle biliaire.",
        "MDR1 gene, collie eye anomaly and retinal atrophy, hypothyroidism, dermatomyositis, gallbladder mucocele.",
        "MDR1-Gen, Collie-Augen-Anomalie und Netzhautatrophie, Schilddrüsenunterfunktion, Dermatomyositis, Gallenblasenmukozele.",
        "Gen MDR1, anomalía del ojo del collie y atrofia de retina, hipotiroidismo, dermatomiositis, mucocele biliar.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "bobtail" to listOf(
        "Il peut pousser les enfants ou leur pincer les talons, et aboie volontiers. Il vit mal la solitude, reste exubérant et peut sauter sur les gens. Mal habitué au brossage, il peut grogner.",
        "He may push children or nip their heels, and barks readily. He copes badly with being alone, stays exuberant and may jump on people. If not used to brushing, he may growl.",
        "Er kann Kinder schubsen oder ihnen in die Fersen zwicken und bellt gern. Das Alleinsein verkraftet er schlecht, er bleibt stürmisch und kann Menschen anspringen. Ist er das Bürsten nicht gewohnt, kann er knurren.",
        "Puede empujar a los niños o pellizcarles los talones, y ladra con facilidad. Lleva mal la soledad, sigue siendo exuberante y puede saltar sobre la gente. Si no está acostumbrado al cepillado, puede gruñir.",
        "Dysplasie de la hanche, gène MDR1, hypothyroïdie, cataracte et atrophie de la rétine, anémie hémolytique auto-immune, irritations de la peau sous le poil.",
        "Hip dysplasia, MDR1 gene, hypothyroidism, cataracts and retinal atrophy, autoimmune hemolytic anemia, skin irritation under the coat.",
        "Hüftdysplasie, MDR1-Gen, Schilddrüsenunterfunktion, Katarakt und Netzhautatrophie, autoimmunhämolytische Anämie, Hautreizungen unter dem Fell.",
        "Displasia de cadera, gen MDR1, hipotiroidismo, cataratas y atrofia de retina, anemia hemolítica autoinmune, irritaciones de piel bajo el pelo.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "bouvier-des-flandres" to listOf(
        "Gardien, il peut être méfiant et s'interposer face aux inconnus, et avoir des tensions avec les chiens du même sexe. Il peut pousser les enfants ou leur pincer les talons. Mal habitué au toilettage, il peut grogner.",
        "A guardian, he may be wary and step in when strangers approach, and have tension with dogs of the same sex. He may push children or nip their heels. If not used to grooming, he may growl.",
        "Als Wächter kann er misstrauisch sein und sich zwischen Fremde und seine Familie stellen sowie Spannungen mit gleichgeschlechtlichen Hunden haben. Er kann Kinder schubsen oder in die Fersen zwicken. Ist er die Fellpflege nicht gewohnt, kann er knurren.",
        "Guardián, puede desconfiar e interponerse ante los desconocidos, y tener tensiones con perros del mismo sexo. Puede empujar a los niños o pellizcarles los talones. Si no está acostumbrado al aseo, puede gruñir.",
        "Dysplasie de la hanche et du coude, glaucome et cataracte, hypothyroïdie, paralysie laryngée, sténose sous-aortique.",
        "Hip and elbow dysplasia, glaucoma and cataracts, hypothyroidism, laryngeal paralysis, subaortic stenosis.",
        "Hüft- und Ellenbogendysplasie, Glaukom und Katarakt, Schilddrüsenunterfunktion, Kehlkopflähmung, subaortale Stenose.",
        "Displasia de cadera y de codo, glaucoma y cataratas, hipotiroidismo, parálisis laríngea, estenosis subaórtica.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "chien-loup-tchecoslovaque" to listOf(
        "La difficulté à rester seul est le trouble le plus fréquent : il hurle, détruit, creuse ou cherche à s'échapper. Méfiant face à la nouveauté, il a un fort instinct de prédation avec un rappel difficile, et parfois des tensions avec les chiens du même sexe.",
        "Difficulty being alone is the most common problem: he howls, destroys, digs or tries to escape. Wary of anything new, he has a strong prey drive with a poor recall, and sometimes tension with dogs of the same sex.",
        "Schwierigkeiten mit dem Alleinsein sind das häufigste Problem: Er heult, zerstört, gräbt oder versucht auszubrechen. Misstrauisch gegenüber Neuem, hat er einen starken Jagdtrieb mit schwierigem Rückruf und manchmal Spannungen mit gleichgeschlechtlichen Hunden.",
        "La dificultad para quedarse solo es el problema más frecuente: aúlla, destroza, excava o intenta escaparse. Desconfiado ante lo nuevo, tiene un fuerte instinto de caza con una llamada difícil, y a veces tensiones con perros del mismo sexo.",
        "Dysplasie de la hanche et du coude, myélopathie dégénérative, nanisme hypophysaire.",
        "Hip and elbow dysplasia, degenerative myelopathy, pituitary dwarfism.",
        "Hüft- und Ellenbogendysplasie, degenerative Myelopathie, hypophysärer Zwergwuchs.",
        "Displasia de cadera y de codo, mielopatía degenerativa, enanismo hipofisario.",
        "12 à 14 ans, parfois plus", "12 to 14 years, sometimes longer", "12 bis 14 Jahre, manchmal länger", "de 12 a 14 años, a veces más"),

    "colley" to listOf(
        "Souvent très sensible aux bruits, il aboie facilement et vit mal la solitude. Il peut tourner autour des enfants et pincer les talons, et être timide s'il a été peu socialisé.",
        "Often very sensitive to noise, he barks easily and copes badly with being alone. He may circle children and nip at heels, and be shy if poorly socialized.",
        "Oft sehr geräuschempfindlich, bellt er leicht und verkraftet das Alleinsein schlecht. Er kann Kinder umkreisen und in die Fersen zwicken und schüchtern sein, wenn er wenig sozialisiert wurde.",
        "A menudo muy sensible a los ruidos, ladra con facilidad y lleva mal la soledad. Puede rodear a los niños y pellizcar los talones, y ser tímido si está poco socializado.",
        "Gène MDR1 (très fréquent dans la race), anomalie de l'œil du colley et atrophie de la rétine, dermatomyosite, épilepsie.",
        "MDR1 gene (very common in the breed), collie eye anomaly and retinal atrophy, dermatomyositis, epilepsy.",
        "MDR1-Gen (in der Rasse sehr häufig), Collie-Augen-Anomalie und Netzhautatrophie, Dermatomyositis, Epilepsie.",
        "Gen MDR1 (muy frecuente en la raza), anomalía del ojo del collie y atrofia de retina, dermatomiositis, epilepsia.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "patou" to listOf(
        "Gardien, il aboie beaucoup, surtout la nuit, et peut se montrer menaçant envers les visiteurs. Indépendant, il revient mal au rappel et peut fuguer. Il peut être craintif s'il a été peu socialisé.",
        "A guardian, he barks a lot, especially at night, and may be threatening toward visitors. Independent, he has a poor recall and may run off. He may be fearful if poorly socialized.",
        "Als Wächter bellt er viel, vor allem nachts, und kann Besuchern gegenüber drohend auftreten. Unabhängig, kommt er schlecht auf Rückruf und kann ausbüxen. Wenig sozialisiert, kann er ängstlich sein.",
        "Guardián, ladra mucho, sobre todo de noche, y puede mostrarse amenazante con las visitas. Independiente, acude mal a la llamada y puede escaparse. Puede ser miedoso si está poco socializado.",
        "Dysplasie de la hanche et du coude, luxation de la rotule, dilatation-torsion de l'estomac, ostéosarcome, doubles ergots à surveiller.",
        "Hip and elbow dysplasia, luxating kneecap, gastric dilatation-volvulus, osteosarcoma, double dewclaws to keep an eye on.",
        "Hüft- und Ellenbogendysplasie, Patellaluxation, Magendrehung, Osteosarkom, doppelte Afterkrallen im Blick behalten.",
        "Displasia de cadera y de codo, luxación de rótula, dilatación-torsión gástrica, osteosarcoma, dobles espolones que vigilar.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "cavalier-king-charles" to listOf(
        "L'anxiété de séparation est le point faible de la race : il vous suit partout et se détend mal loin de vous. Il peut être très sensible et partir après les oiseaux. Un cavalier qui devient soudain grognon ou crie quand on le touche peut souffrir d'une douleur.",
        "Separation anxiety is the breed's weak point: he follows you everywhere and struggles to relax away from you. He can be very sensitive and take off after birds. A cavalier who suddenly turns grumpy or yelps when touched may be in pain.",
        "Trennungsangst ist die Schwachstelle der Rasse: Er folgt Ihnen überallhin und entspannt sich schlecht ohne Sie. Er kann sehr sensibel sein und Vögeln hinterherjagen. Ein Cavalier, der plötzlich mürrisch wird oder bei Berührung aufschreit, kann Schmerzen haben.",
        "La ansiedad por separación es el punto débil de la raza: te sigue a todas partes y le cuesta relajarse lejos de ti. Puede ser muy sensible y salir corriendo tras los pájaros. Un cavalier que de repente se vuelve gruñón o grita cuando lo tocan puede sentir dolor.",
        "Maladie de la valve mitrale (très fréquente), syringomyélie, otites, cataracte, prise de poids.",
        "Mitral valve disease (very common), syringomyelia, ear infections, cataracts, weight gain.",
        "Mitralklappenerkrankung (sehr häufig), Syringomyelie, Ohrentzündungen, Katarakt, Gewichtszunahme.",
        "Enfermedad de la válvula mitral (muy frecuente), siringomielia, otitis, cataratas, aumento de peso.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "chien-d-eau-espagnol" to listOf(
        "Réservé, il peut aboyer, reculer ou se montrer menaçant avec les inconnus s'il a été peu socialisé. Il peut pincer les talons ou tourner autour des enfants pour les rassembler, garde volontiers la maison et s'occupe à sa façon s'il manque de travail.",
        "Reserved, he may bark, back off or be threatening with strangers if poorly socialized. He may nip heels or circle children to herd them, readily guards the home and finds his own activities if he lacks work.",
        "Zurückhaltend, kann er Fremde anbellen, zurückweichen oder drohen, wenn er wenig sozialisiert wurde. Er kann in die Fersen zwicken oder Kinder umkreisen, um sie zusammenzutreiben, bewacht gern das Haus und beschäftigt sich selbst, wenn ihm Arbeit fehlt.",
        "Reservado, puede ladrar, retroceder o mostrarse amenazante con los desconocidos si está poco socializado. Puede pellizcar talones o rodear a los niños para reunirlos, vigila con gusto la casa y se busca ocupación si le falta trabajo.",
        "Atrophie progressive de la rétine et glaucome, dysplasie de la hanche, hypothyroïdie, otites.",
        "Progressive retinal atrophy and glaucoma, hip dysplasia, hypothyroidism, ear infections.",
        "Progressive Retinaatrophie und Glaukom, Hüftdysplasie, Schilddrüsenunterfunktion, Ohrentzündungen.",
        "Atrofia progresiva de retina y glaucoma, displasia de cadera, hipotiroidismo, otitis.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "cocker-americain" to listOf(
        "Il peut grogner ou mordre pour garder sa gamelle, un jouet ou sa place, et mal vivre d'être touché, porté ou toiletté par surprise. Certains font quelques gouttes d'urine à l'accueil. Il vit mal la solitude et aboie facilement.",
        "He may growl or bite to guard his bowl, a toy or his spot, and dislike being touched, picked up or groomed by surprise. Some dribble a little urine when greeted. He copes badly with being alone and barks easily.",
        "Er kann knurren oder beißen, um Napf, Spielzeug oder Platz zu verteidigen, und es schlecht vertragen, überraschend berührt, hochgehoben oder gepflegt zu werden. Manche verlieren bei der Begrüßung ein paar Tropfen Urin. Er verkraftet das Alleinsein schlecht und bellt leicht.",
        "Puede gruñir o morder para guardar su comedero, un juguete o su sitio, y llevar mal que lo toquen, lo cojan o lo arreglen por sorpresa. Algunos sueltan unas gotas de orina al saludar. Lleva mal la soledad y ladra con facilidad.",
        "Otites très fréquentes, problèmes des yeux, séborrhée et allergies de peau, anémie hémolytique auto-immune, hypothyroïdie.",
        "Very frequent ear infections, eye problems, seborrhea and skin allergies, autoimmune hemolytic anemia, hypothyroidism.",
        "Sehr häufige Ohrentzündungen, Augenprobleme, Seborrhoe und Hautallergien, autoimmunhämolytische Anämie, Schilddrüsenunterfunktion.",
        "Otitis muy frecuentes, problemas oculares, seborrea y alergias de piel, anemia hemolítica autoinmune, hipotiroidismo.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "cocker-anglais" to listOf(
        "C'est la race la plus connue pour la dysthymie, un trouble de l'humeur, surtout chez les cockers à robe unie. Beaucoup grognent ou mordent pour garder ce qu'ils considèrent comme à eux. Certains sont très sensibles, et il vit mal la solitude.",
        "This is the breed best known for dysthymia, a mood disorder, especially in solid-colored cockers. Many growl or bite to keep what they consider theirs. Some are very sensitive, and he copes badly with being alone.",
        "Er ist die bekannteste Rasse für Dysthymie, eine Stimmungsstörung, vor allem bei einfarbigen Cockern. Viele knurren oder beißen, um zu behalten, was sie als ihres betrachten. Manche sind sehr sensibel, und er verkraftet das Alleinsein schlecht.",
        "Es la raza más conocida por la distimia, un trastorno del estado de ánimo, sobre todo en los cockers de color liso. Muchos gruñen o muerden para guardar lo que consideran suyo. Algunos son muy sensibles, y lleva mal la soledad.",
        "Otites très fréquentes, atrophie de la rétine, cataracte et glaucome, néphropathie familiale, anémie hémolytique auto-immune, peau grasse.",
        "Very frequent ear infections, retinal atrophy, cataracts and glaucoma, familial nephropathy, autoimmune hemolytic anemia, oily skin.",
        "Sehr häufige Ohrentzündungen, Netzhautatrophie, Katarakt und Glaukom, familiäre Nephropathie, autoimmunhämolytische Anämie, fettige Haut.",
        "Otitis muy frecuentes, atrofia de retina, cataratas y glaucoma, nefropatía familiar, anemia hemolítica autoinmune, piel grasa.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "golden-retriever" to listOf(
        "Il aime tout le monde et saute sur les gens, prend tout dans sa gueule et tire en laisse. Il mûrit lentement et vit mal les longues absences. Gourmand, il vole la nourriture et peut protéger sa gamelle ou un objet volé.",
        "He loves everyone and jumps on people, picks everything up in his mouth and pulls on the leash. He matures slowly and copes badly with long absences. Greedy, he steals food and may guard his bowl or a stolen item.",
        "Er liebt alle und springt Menschen an, nimmt alles ins Maul und zieht an der Leine. Er wird spät erwachsen und verkraftet lange Abwesenheiten schlecht. Verfressen, stiehlt er Futter und kann seinen Napf oder Gestohlenes verteidigen.",
        "Quiere a todo el mundo y salta sobre la gente, se lo lleva todo a la boca y tira de la correa. Madura despacio y lleva mal las ausencias largas. Glotón, roba comida y puede proteger su comedero o un objeto robado.",
        "Dysplasie de la hanche et du coude, cancers (une des races les plus touchées), hypothyroïdie, allergies et otites, problèmes des yeux, obésité.",
        "Hip and elbow dysplasia, cancers (one of the most affected breeds), hypothyroidism, allergies and ear infections, eye problems, obesity.",
        "Hüft- und Ellenbogendysplasie, Krebs (eine der am stärksten betroffenen Rassen), Schilddrüsenunterfunktion, Allergien und Ohrentzündungen, Augenprobleme, Übergewicht.",
        "Displasia de cadera y de codo, cáncer (una de las razas más afectadas), hipotiroidismo, alergias y otitis, problemas oculares, obesidad.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "labrador-retriever" to listOf(
        "Souvent obsédé par la nourriture, il vole et mâchouille tout. Jeune, il est très exubérant, saute sur les gens et tire en laisse, et reste longtemps « chiot ». Seul, l'ennui se paie souvent en meubles mâchouillés.",
        "Often obsessed with food, he steals and chews everything. When young, he is very exuberant, jumps on people and pulls on the leash, and stays a puppy at heart for a long time. Left alone, boredom often costs chewed furniture.",
        "Oft futterbesessen, stiehlt und kaut er alles. Jung ist er sehr stürmisch, springt Menschen an und zieht an der Leine und bleibt lange ein Welpe. Allein endet Langeweile oft in angeknabberten Möbeln.",
        "A menudo obsesionado con la comida, roba y mordisquea todo. De joven es muy exuberante, salta sobre la gente y tira de la correa, y sigue mucho tiempo siendo un cachorro. Solo, el aburrimiento suele pagarse en muebles mordisqueados.",
        "Surpoids (problème numéro un de la race), dysplasie de la hanche et du coude, otites et allergies, collapsus induit par l'exercice, atrophie de la rétine, paralysie du larynx chez l'âgé.",
        "Excess weight (the breed's number one problem), hip and elbow dysplasia, ear infections and allergies, exercise-induced collapse, retinal atrophy, laryngeal paralysis in older dogs.",
        "Übergewicht (das Hauptproblem der Rasse), Hüft- und Ellenbogendysplasie, Ohrentzündungen und Allergien, belastungsinduzierter Kollaps, Netzhautatrophie, Kehlkopflähmung im Alter.",
        "Sobrepeso (el problema número uno de la raza), displasia de cadera y de codo, otitis y alergias, colapso inducido por el ejercicio, atrofia de retina, parálisis laríngea en el perro mayor.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "springer-anglais" to listOf(
        "Sans assez de dépense, il saute sur les gens, tourne en rond et n'arrive pas à se poser. Seul trop longtemps, il gémit ou détruit. Grand rapporteur, il prend tout ce qui traîne et peut le garder en grognant. Quelques springers ont des accès d'agressivité soudains.",
        "Without enough exercise, he jumps on people, paces and can't settle. Left alone too long, he whines or destroys. A keen retriever, he grabs anything lying around and may guard it with a growl. A few springers have sudden bouts of aggression.",
        "Ohne genug Auslastung springt er Menschen an, läuft im Kreis und kommt nicht zur Ruhe. Zu lange allein, winselt oder zerstört er. Als begeisterter Apportierer nimmt er alles, was herumliegt, und kann es knurrend behalten. Einige Springer haben plötzliche Aggressionsschübe.",
        "Sin suficiente desgaste, salta sobre la gente, da vueltas y no consigue calmarse. Solo demasiado tiempo, gime o destroza. Gran cobrador, coge todo lo que encuentra y puede guardarlo gruñendo. Algunos springers tienen arrebatos de agresividad repentinos.",
        "Otites, atrophie de la rétine, déficit en phosphofructokinase, fucosidose, dysplasie de la hanche et du coude.",
        "Ear infections, retinal atrophy, phosphofructokinase deficiency, fucosidosis, hip and elbow dysplasia.",
        "Ohrentzündungen, Netzhautatrophie, Phosphofruktokinase-Mangel, Fucosidose, Hüft- und Ellenbogendysplasie.",
        "Otitis, atrofia de retina, déficit de fosfofructoquinasa, fucosidosis, displasia de cadera y de codo.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "american-staffordshire-terrier" to listOf(
        "Les tensions avec les autres chiens sont le point de vigilance principal. Très démonstratif, il saute sur les gens, a du mal à se calmer et tire fort en laisse. Très attaché, il peut détruire en votre absence, et certains poursuivent les petits animaux.",
        "Tension with other dogs is the main thing to watch. Very demonstrative, he jumps on people, struggles to calm down and pulls hard on the leash. Very attached, he may destroy things when you're away, and some chase small animals.",
        "Spannungen mit anderen Hunden sind der wichtigste Punkt. Sehr überschwänglich, springt er Menschen an, kommt schwer zur Ruhe und zieht stark an der Leine. Sehr anhänglich, kann er in Ihrer Abwesenheit zerstören, und manche jagen kleine Tiere.",
        "Las tensiones con otros perros son el principal punto que vigilar. Muy efusivo, salta sobre la gente, le cuesta calmarse y tira fuerte de la correa. Muy apegado, puede destrozar en tu ausencia, y algunos persiguen a los animales pequeños.",
        "Allergies de peau, dysplasie de la hanche et du coude, rupture du ligament croisé, ataxie cérébelleuse, hypothyroïdie, mastocytome.",
        "Skin allergies, hip and elbow dysplasia, cruciate ligament rupture, cerebellar ataxia, hypothyroidism, mast cell tumor.",
        "Hautallergien, Hüft- und Ellenbogendysplasie, Kreuzbandriss, zerebelläre Ataxie, Schilddrüsenunterfunktion, Mastzelltumor.",
        "Alergias de piel, displasia de cadera y de codo, rotura del ligamento cruzado, ataxia cerebelosa, hipotiroidismo, mastocitoma.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "border-terrier" to listOf(
        "Une piste, un chat ou un lapin, et il part. Son instinct de chasse est très fort : chats inconnus, rongeurs et poules sont en danger. Sans assez d'activité, il creuse, ronge ou aboie.",
        "A scent trail, a cat or a rabbit, and he's off. His hunting instinct is very strong: unknown cats, rodents and hens are at risk. Without enough activity, he digs, chews or barks.",
        "Eine Fährte, eine Katze oder ein Kaninchen, und er ist weg. Sein Jagdtrieb ist sehr stark: fremde Katzen, Nager und Hühner sind in Gefahr. Ohne genug Beschäftigung gräbt, nagt oder bellt er.",
        "Un rastro, un gato o un conejo, y se va. Su instinto de caza es muy fuerte: gatos desconocidos, roedores y gallinas están en peligro. Sin suficiente actividad, excava, roe o ladra.",
        "Syndrome d'épilepsie et de crampes (CECS), hypothyroïdie, luxation de la rotule, malformations cardiaques congénitales.",
        "Canine epileptoid cramping syndrome (CECS), hypothyroidism, luxating kneecap, congenital heart defects.",
        "Epileptoides Krampfsyndrom (CECS), Schilddrüsenunterfunktion, Patellaluxation, angeborene Herzfehler.",
        "Síndrome de epilepsia y calambres (CECS), hipotiroidismo, luxación de rótula, malformaciones cardíacas congénitas.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "bull-terrier" to listOf(
        "Tourner après sa queue est le trouble le plus connu de la race, et on décrit aussi chez lui la dysthymie, un trouble de l'humeur. Il peut mal supporter les chiens du même sexe, poursuivre les petits animaux, défendre ses ressources et détruire s'il s'ennuie.",
        "Tail chasing is the breed's best-known problem, and dysthymia, a mood disorder, is also described in him. He may not tolerate dogs of the same sex, may chase small animals, guard his resources and destroy things when bored.",
        "Schwanzjagen ist das bekannteste Problem der Rasse, und auch Dysthymie, eine Stimmungsstörung, wird bei ihm beschrieben. Er kann gleichgeschlechtliche Hunde schlecht vertragen, kleine Tiere jagen, seine Ressourcen verteidigen und aus Langeweile zerstören.",
        "Perseguirse la cola es el problema más conocido de la raza, y en él también se describe la distimia, un trastorno del estado de ánimo. Puede soportar mal a los perros del mismo sexo, perseguir animales pequeños, defender sus recursos y destrozar si se aburre.",
        "Surdité (fréquente chez les blancs), maladies rénales héréditaires, malformations du cœur, allergies de peau, luxation du cristallin.",
        "Deafness (common in white dogs), hereditary kidney disease, heart defects, skin allergies, lens luxation.",
        "Taubheit (häufig bei weißen Hunden), erbliche Nierenerkrankungen, Herzfehler, Hautallergien, Linsenluxation.",
        "Sordera (frecuente en los blancos), enfermedades renales hereditarias, malformaciones cardíacas, alergias de piel, luxación del cristalino.",
        "11 à 13 ans", "11 to 13 years", "11 bis 13 Jahre", "de 11 a 13 años"),

    "jack-russell-terrier" to listOf(
        "Tout ce qui est petit et bouge peut déclencher une poursuite. S'il ne se dépense pas assez, il tourne en rond, aboie et détruit. Courageux, il peut provoquer des chiens bien plus grands, creuse, fugue et défend parfois ses ressources.",
        "Anything small that moves can trigger a chase. If he doesn't burn off energy, he paces, barks and destroys things. Brave, he may provoke much bigger dogs, digs, runs off and sometimes guards his resources.",
        "Alles Kleine, das sich bewegt, kann eine Jagd auslösen. Ohne genug Auslastung läuft er im Kreis, bellt und zerstört. Mutig, kann er viel größere Hunde provozieren, gräbt, büxt aus und verteidigt manchmal seine Ressourcen.",
        "Todo lo pequeño que se mueve puede desencadenar una persecución. Si no se desgasta lo suficiente, da vueltas, ladra y destroza. Valiente, puede provocar a perros mucho más grandes, excava, se escapa y a veces defiende sus recursos.",
        "Luxation du cristallin, luxation de la rotule, maladie de Legg-Calvé-Perthes, ataxie héréditaire, surdité chez les chiens très blancs.",
        "Lens luxation, luxating kneecap, Legg-Calvé-Perthes disease, hereditary ataxia, deafness in very white dogs.",
        "Linsenluxation, Patellaluxation, Legg-Calvé-Perthes-Krankheit, erbliche Ataxie, Taubheit bei sehr weißen Hunden.",
        "Luxación del cristalino, luxación de rótula, enfermedad de Legg-Calvé-Perthes, ataxia hereditaria, sordera en perros muy blancos.",
        "13 à 16 ans", "13 to 16 years", "13 bis 16 Jahre", "de 13 a 16 años"),

    "staffordshire-bull-terrier" to listOf(
        "La réactivité envers les autres chiens est le point à surveiller. Il aime tant les humains qu'il les accueille avec tout son corps. Seul ou s'il s'ennuie, il peut faire beaucoup de dégâts. Certains ont un fort instinct de poursuite, et il tire fort en laisse.",
        "Reactivity toward other dogs is the point to watch. He loves people so much that he greets them with his whole body. Alone or bored, he can do a lot of damage. Some have a strong chase instinct, and he pulls hard on the leash.",
        "Reaktivität gegenüber anderen Hunden ist der Punkt, auf den man achten sollte. Er liebt Menschen so sehr, dass er sie mit dem ganzen Körper begrüßt. Allein oder gelangweilt, kann er viel Schaden anrichten. Manche haben einen starken Jagdtrieb, und er zieht stark an der Leine.",
        "La reactividad con otros perros es el punto que vigilar. Quiere tanto a las personas que las recibe con todo el cuerpo. Solo o aburrido, puede causar muchos destrozos. Algunos tienen un fuerte instinto de persecución, y tira fuerte de la correa.",
        "Acidurie L-2-hydroxyglutarique (maladie neurologique propre à la race), cataracte héréditaire, allergies de peau, dysplasie de la hanche.",
        "L-2-hydroxyglutaric aciduria (a neurological disease specific to the breed), hereditary cataracts, skin allergies, hip dysplasia.",
        "L-2-Hydroxyglutarazidurie (eine rassespezifische neurologische Krankheit), erbliche Katarakt, Hautallergien, Hüftdysplasie.",
        "Aciduria L-2-hidroxiglutárica (enfermedad neurológica propia de la raza), cataratas hereditarias, alergias de piel, displasia de cadera.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "yorkshire" to listOf(
        "Vigilant, il aboie au moindre bruit. Porté, brossé ou soulevé sans respect, il peut grogner ou mordre. Il peut se jeter sur des chiens bien plus gros, surtout s'il a été peu socialisé, et être long à rendre propre.",
        "Alert, he barks at the slightest noise. Carried, brushed or lifted without care, he may growl or bite. He may lunge at much bigger dogs, especially if poorly socialized, and be slow to house-train.",
        "Wachsam, bellt er beim kleinsten Geräusch. Wird er ohne Rücksicht getragen, gebürstet oder hochgehoben, kann er knurren oder beißen. Er kann sich auf viel größere Hunde stürzen, vor allem wenn er wenig sozialisiert wurde, und lange brauchen, um stubenrein zu werden.",
        "Vigilante, ladra al menor ruido. Si lo cogen, lo cepillan o lo levantan sin cuidado, puede gruñir o morder. Puede lanzarse contra perros mucho más grandes, sobre todo si está poco socializado, y tardar en aprender a hacer sus necesidades fuera.",
        "Luxation de la rotule, affaissement de la trachée, tartre et dents de lait qui ne tombent pas, shunt porto-systémique, maladie de Legg-Calvé-Perthes, hypoglycémie du chiot.",
        "Luxating kneecap, collapsing trachea, tartar and retained baby teeth, portosystemic shunt, Legg-Calvé-Perthes disease, puppy hypoglycemia.",
        "Patellaluxation, Trachealkollaps, Zahnstein und nicht ausfallende Milchzähne, portosystemischer Shunt, Legg-Calvé-Perthes-Krankheit, Unterzuckerung beim Welpen.",
        "Luxación de rótula, colapso traqueal, sarro y dientes de leche que no se caen, shunt portosistémico, enfermedad de Legg-Calvé-Perthes, hipoglucemia del cachorro.",
        "13 à 16 ans", "13 to 16 years", "13 bis 16 Jahre", "de 13 a 16 años"),

    "american-bulldog" to listOf(
        "Chien de garde par nature, il peut être méfiant, voire menaçant, envers les inconnus, et mal supporter les chiens du même sexe. Certains ont un fort instinct de prédation. Puissant, il devient vite impossible à tenir s'il tire, et peut faire de gros dégâts s'il s'ennuie.",
        "A guard dog by nature, he may be wary or even threatening toward strangers, and not tolerate dogs of the same sex. Some have a strong prey drive. Powerful, he quickly becomes impossible to hold if he pulls, and can do a lot of damage when bored.",
        "Von Natur aus Wachhund, kann er Fremden gegenüber misstrauisch oder sogar drohend sein und gleichgeschlechtliche Hunde schlecht vertragen. Manche haben einen starken Jagdtrieb. Kräftig, ist er kaum zu halten, wenn er zieht, und kann aus Langeweile große Schäden anrichten.",
        "Perro guardián por naturaleza, puede ser desconfiado e incluso amenazante con los desconocidos, y soportar mal a los perros del mismo sexo. Algunos tienen un fuerte instinto de caza. Potente, se vuelve imposible de sujetar si tira, y puede causar grandes destrozos si se aburre.",
        "Dysplasie de la hanche et du coude, rupture du ligament croisé, céroïde-lipofuscinose neuronale, ichtyose, allergies de peau, entropion.",
        "Hip and elbow dysplasia, cruciate ligament rupture, neuronal ceroid lipofuscinosis, ichthyosis, skin allergies, entropion.",
        "Hüft- und Ellenbogendysplasie, Kreuzbandriss, neuronale Ceroid-Lipofuszinose, Ichthyose, Hautallergien, Entropium.",
        "Displasia de cadera y de codo, rotura del ligamento cruzado, lipofuscinosis ceroidea neuronal, ictiosis, alergias de piel, entropión.",
        "10 à 12 ans, parfois un peu plus", "10 to 12 years, sometimes a little longer", "10 bis 12 Jahre, manchmal etwas länger", "de 10 a 12 años, a veces algo más"),

    "bouledogue-anglais" to listOf(
        "Il peut se planter au milieu du trottoir et refuser d'avancer, et grogner pour garder sa gamelle, ses jouets ou le canapé. Il supporte parfois mal certains chiens. Très attaché, il peut contrôler les interactions dans la famille et vit souvent mal la solitude.",
        "He may plant himself on the pavement and refuse to move, and growl to guard his bowl, toys or the sofa. He sometimes doesn't tolerate certain dogs. Very attached, he may control interactions within the family and often copes badly with being alone.",
        "Er kann sich mitten auf dem Gehweg hinsetzen und nicht weitergehen und knurren, um Napf, Spielzeug oder Sofa zu verteidigen. Manche Hunde verträgt er schlecht. Sehr anhänglich, kann er die Interaktionen in der Familie kontrollieren und verkraftet das Alleinsein oft schlecht.",
        "Puede plantarse en medio de la acera y negarse a avanzar, y gruñir para guardar su comedero, sus juguetes o el sofá. A veces soporta mal a ciertos perros. Muy apegado, puede controlar las interacciones en la familia y a menudo lleva mal la soledad.",
        "Difficultés respiratoires (syndrome brachycéphale), infections des plis et allergies, problèmes de paupières, dysplasie et malformations des vertèbres, naissance presque toujours par césarienne.",
        "Breathing difficulties (brachycephalic syndrome), skin-fold infections and allergies, eyelid problems, dysplasia and vertebral malformations, birth almost always by caesarean.",
        "Atembeschwerden (Brachyzephalie-Syndrom), Hautfalteninfektionen und Allergien, Lidprobleme, Dysplasie und Wirbelfehlbildungen, Geburt fast immer per Kaiserschnitt.",
        "Dificultades respiratorias (síndrome braquicefálico), infecciones de los pliegues y alergias, problemas de párpados, displasia y malformaciones vertebrales, parto casi siempre por cesárea.",
        "8 à 10 ans", "8 to 10 years", "8 bis 10 Jahre", "de 8 a 10 años"),

    "bouledogue-francais" to listOf(
        "L'anxiété de séparation est le point faible de la race. Il suit partout, peut contrôler les allées et venues ou s'interposer quand deux membres de la famille se rapprochent, et grogner pour garder ses ressources. Il joue avec son corps (bousculades, mordillements).",
        "Separation anxiety is the breed's weak point. He follows you everywhere, may control comings and goings or step in when two family members get close, and growl to guard his resources. He plays with his whole body (bumping, nipping).",
        "Trennungsangst ist die Schwachstelle der Rasse. Er folgt überallhin, kann das Kommen und Gehen kontrollieren oder sich dazwischendrängen, wenn sich zwei Familienmitglieder nahekommen, und knurren, um seine Ressourcen zu verteidigen. Er spielt mit dem ganzen Körper (Rempeln, Knabbern).",
        "La ansiedad por separación es el punto débil de la raza. Te sigue a todas partes, puede controlar las idas y venidas o interponerse cuando dos miembros de la familia se acercan, y gruñir para guardar sus recursos. Juega con todo el cuerpo (empujones, mordisqueos).",
        "Difficultés respiratoires (syndrome brachycéphale), infections des plis et allergies, otites, malformations des vertèbres et hernies discales, ulcères de la cornée, reflux.",
        "Breathing difficulties (brachycephalic syndrome), skin-fold infections and allergies, ear infections, vertebral malformations and slipped discs, corneal ulcers, reflux.",
        "Atembeschwerden (Brachyzephalie-Syndrom), Hautfalteninfektionen und Allergien, Ohrentzündungen, Wirbelfehlbildungen und Bandscheibenvorfälle, Hornhautgeschwüre, Reflux.",
        "Dificultades respiratorias (síndrome braquicefálico), infecciones de los pliegues y alergias, otitis, malformaciones vertebrales y hernias discales, úlceras de córnea, reflujo.",
        "10 à 12 ans, certains dépassent 14 ans", "10 to 12 years, some live past 14", "10 bis 12 Jahre, manche werden über 14", "de 10 a 12 años; algunos superan los 14"),

    "bouvier-bernois" to listOf(
        "Certains sont réservés, voire craintifs, face aux inconnus ou à la nouveauté. Très attaché, il vit mal la solitude. Jeune, déjà lourd et enthousiaste, il tire fort en laisse et mûrit lentement. Ancien gardien de ferme, il aboie pour signaler les visiteurs.",
        "Some are reserved or even fearful with strangers or anything new. Very attached, he copes badly with being alone. When young, already heavy and enthusiastic, he pulls hard on the leash and matures slowly. A former farm guardian, he barks to announce visitors.",
        "Manche sind zurückhaltend oder sogar ängstlich gegenüber Fremden oder Neuem. Sehr anhänglich, verkraftet er das Alleinsein schlecht. Jung, schon schwer und begeistert, zieht er stark an der Leine und wird spät erwachsen. Als früherer Hofhund meldet er Besucher mit Bellen.",
        "Algunos son reservados, incluso miedosos, ante los desconocidos o lo nuevo. Muy apegado, lleva mal la soledad. De joven, ya pesado y entusiasta, tira fuerte de la correa y madura despacio. Antiguo guardián de granja, ladra para avisar de las visitas.",
        "Espérance de vie courte, cancers (dont l'histiocytose maligne), dysplasie de la hanche et du coude, dilatation-torsion de l'estomac, myélopathie dégénérative, méningite du jeune.",
        "Short life expectancy, cancers (including malignant histiocytosis), hip and elbow dysplasia, gastric dilatation-volvulus, degenerative myelopathy, meningitis in young dogs.",
        "Kurze Lebenserwartung, Krebs (darunter maligne Histiozytose), Hüft- und Ellenbogendysplasie, Magendrehung, degenerative Myelopathie, Meningitis beim Junghund.",
        "Esperanza de vida corta, cáncer (como la histiocitosis maligna), displasia de cadera y de codo, dilatación-torsión gástrica, mielopatía degenerativa, meningitis del perro joven.",
        "souvent 7 à 9 ans, parfois plus", "often 7 to 9 years, sometimes longer", "oft 7 bis 9 Jahre, manchmal länger", "a menudo de 7 a 9 años, a veces más"),

    "boxer" to listOf(
        "Exubérant jusqu'à 2 ou 3 ans, il saute sur les gens et joue de façon très physique. S'il ne se dépense pas assez, il s'agite, détruit ou mordille. Certains, notamment les femelles entre elles, supportent mal les chiens du même sexe. Bon gardien, il vit mal la solitude.",
        "Exuberant until 2 or 3 years old, he jumps on people and plays very physically. If he doesn't burn off energy, he becomes restless, destroys or nips. Some, especially females together, don't tolerate dogs of the same sex. A good guardian, he copes badly with being alone.",
        "Bis 2 oder 3 Jahre stürmisch, springt er Menschen an und spielt sehr körperlich. Ohne genug Auslastung wird er unruhig, zerstört oder knabbert. Manche, vor allem Hündinnen untereinander, vertragen gleichgeschlechtliche Hunde schlecht. Als guter Wächter verkraftet er das Alleinsein schlecht.",
        "Exuberante hasta los 2 o 3 años, salta sobre la gente y juega de forma muy física. Si no se desgasta lo suficiente, se agita, destroza o mordisquea. Algunos, sobre todo las hembras entre sí, soportan mal a los perros del mismo sexo. Buen guardián, lleva mal la soledad.",
        "Cardiomyopathie du boxer et sténose aortique, cancers (dont le mastocytome), sensibilité à la chaleur, dilatation-torsion de l'estomac, hypothyroïdie, ulcères de la cornée.",
        "Boxer cardiomyopathy and aortic stenosis, cancers (including mast cell tumor), heat sensitivity, gastric dilatation-volvulus, hypothyroidism, corneal ulcers.",
        "Boxer-Kardiomyopathie und Aortenstenose, Krebs (darunter Mastzelltumor), Hitzeempfindlichkeit, Magendrehung, Schilddrüsenunterfunktion, Hornhautgeschwüre.",
        "Miocardiopatía del bóxer y estenosis aórtica, cáncer (como el mastocitoma), sensibilidad al calor, dilatación-torsión gástrica, hipotiroidismo, úlceras de córnea.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "cane-corso" to listOf(
        "Naturellement méfiant envers les inconnus, il peut grogner, s'interposer, voire mordre s'il juge qu'il y a une menace. Beaucoup supportent mal les chiens du même sexe. Très lourd, il est difficile à tenir s'il se jette en balade. L'ennui le rend plus réactif.",
        "Naturally wary of strangers, he may growl, step in or even bite if he senses a threat. Many don't tolerate dogs of the same sex. Very heavy, he is hard to hold if he lunges on a walk. Boredom makes him more reactive.",
        "Von Natur aus misstrauisch gegenüber Fremden, kann er knurren, sich dazwischenstellen oder sogar beißen, wenn er eine Bedrohung sieht. Viele vertragen gleichgeschlechtliche Hunde schlecht. Sehr schwer, ist er kaum zu halten, wenn er beim Spaziergang losstürmt. Langeweile macht ihn reaktiver.",
        "Desconfiado por naturaleza con los desconocidos, puede gruñir, interponerse o incluso morder si percibe una amenaza. Muchos soportan mal a los perros del mismo sexo. Muy pesado, cuesta sujetarlo si se lanza en el paseo. El aburrimiento lo vuelve más reactivo.",
        "Dysplasie de la hanche et du coude, dilatation-torsion de l'estomac, problèmes de paupières, épilepsie, démodécie du jeune.",
        "Hip and elbow dysplasia, gastric dilatation-volvulus, eyelid problems, epilepsy, demodicosis in young dogs.",
        "Hüft- und Ellenbogendysplasie, Magendrehung, Lidprobleme, Epilepsie, Demodikose beim Junghund.",
        "Displasia de cadera y de codo, dilatación-torsión gástrica, problemas de párpados, epilepsia, demodicosis del perro joven.",
        "9 à 12 ans", "9 to 12 years", "9 bis 12 Jahre", "de 9 a 12 años"),

    "dobermann" to listOf(
        "Très attaché, il vit mal la solitude. Il est connu pour certains comportements compulsifs (se lécher les pattes jusqu'à la plaie, téter son flanc). Malgré son allure, il peut être très émotif. Gardien, il se méfie des inconnus, et certains supportent mal les chiens du même sexe.",
        "Very attached, he copes badly with being alone. He is known for some compulsive behaviors (licking his paws raw, flank sucking). Despite his looks, he can be very emotional. A guardian, he is wary of strangers, and some don't tolerate dogs of the same sex.",
        "Sehr anhänglich, verkraftet er das Alleinsein schlecht. Er ist für bestimmte Zwangsverhalten bekannt (Pfoten wund lecken, an der Flanke saugen). Trotz seines Aussehens kann er sehr emotional sein. Als Wächter ist er Fremden gegenüber misstrauisch, und manche vertragen gleichgeschlechtliche Hunde schlecht.",
        "Muy apegado, lleva mal la soledad. Es conocido por algunas conductas compulsivas (lamerse las patas hasta hacerse heridas, chuparse el flanco). Pese a su aspecto, puede ser muy emotivo. Guardián, desconfía de los desconocidos, y algunos soportan mal a los perros del mismo sexo.",
        "Cardiomyopathie dilatée (le grand problème de la race), maladie de von Willebrand, syndrome de Wobbler, hypothyroïdie, dilatation-torsion de l'estomac, granulome de léchage.",
        "Dilated cardiomyopathy (the breed's main problem), von Willebrand disease, Wobbler syndrome, hypothyroidism, gastric dilatation-volvulus, lick granuloma.",
        "Dilatative Kardiomyopathie (das Hauptproblem der Rasse), Von-Willebrand-Krankheit, Wobbler-Syndrom, Schilddrüsenunterfunktion, Magendrehung, Leckgranulom.",
        "Miocardiopatía dilatada (el gran problema de la raza), enfermedad de von Willebrand, síndrome de Wobbler, hipotiroidismo, dilatación-torsión gástrica, granuloma por lamido.",
        "10 à 12 ans, parfois moins à cause du cœur", "10 to 12 years, sometimes less because of heart disease", "10 bis 12 Jahre, wegen des Herzens manchmal weniger", "de 10 a 12 años, a veces menos por el corazón"),

    "dogue-de-bordeaux" to listOf(
        "Gardien, il peut se montrer méfiant envers les inconnus, grogner ou s'interposer, et certains supportent mal les chiens du même sexe. Très lourd, il est difficile à retenir s'il tire. Très attaché, il peut détruire ou aboyer en votre absence.",
        "A guardian, he may be wary of strangers, growl or step in, and some don't tolerate dogs of the same sex. Very heavy, he is hard to hold back if he pulls. Very attached, he may destroy or bark when you're away.",
        "Als Wächter kann er Fremden gegenüber misstrauisch sein, knurren oder sich dazwischenstellen, und manche vertragen gleichgeschlechtliche Hunde schlecht. Sehr schwer, ist er kaum zu halten, wenn er zieht. Sehr anhänglich, kann er in Ihrer Abwesenheit zerstören oder bellen.",
        "Guardián, puede desconfiar de los desconocidos, gruñir o interponerse, y algunos soportan mal a los perros del mismo sexo. Muy pesado, cuesta retenerlo si tira. Muy apegado, puede destrozar o ladrar en tu ausencia.",
        "Espérance de vie courte, sténose aortique et cardiomyopathie dilatée, dilatation-torsion de l'estomac, dysplasie de la hanche et du coude, hyperkératose des coussinets et de la truffe.",
        "Short life expectancy, aortic stenosis and dilated cardiomyopathy, gastric dilatation-volvulus, hip and elbow dysplasia, hyperkeratosis of the paw pads and nose.",
        "Kurze Lebenserwartung, Aortenstenose und dilatative Kardiomyopathie, Magendrehung, Hüft- und Ellenbogendysplasie, Hyperkeratose der Ballen und des Nasenspiegels.",
        "Esperanza de vida corta, estenosis aórtica y miocardiopatía dilatada, dilatación-torsión gástrica, displasia de cadera y de codo, hiperqueratosis de almohadillas y trufa.",
        "souvent 6 à 8 ans, parfois plus", "often 6 to 8 years, sometimes longer", "oft 6 bis 8 Jahre, manchmal länger", "a menudo de 6 a 8 años, a veces más"),

    "matin-de-naples" to listOf(
        "Gardien dans l'âme, il peut se montrer très méfiant, grogner ou s'interposer face à un inconnu, et certains ne supportent pas les chiens du même sexe. Avec son poids, il est impossible à tenir s'il tire. Très attaché, il peut mal vivre la solitude.",
        "A guardian at heart, he may be very wary, growl or step in when a stranger approaches, and some can't stand dogs of the same sex. With his weight, he's impossible to hold if he pulls. Very attached, he may cope badly with being alone.",
        "Ein Wächter durch und durch, kann er sehr misstrauisch sein, knurren oder sich zwischen einen Fremden und die Familie stellen, und manche vertragen keine gleichgeschlechtlichen Hunde. Bei seinem Gewicht ist er nicht zu halten, wenn er zieht. Sehr anhänglich, kann er das Alleinsein schlecht verkraften.",
        "Guardián por naturaleza, puede mostrarse muy desconfiado, gruñir o interponerse ante un desconocido, y algunos no soportan a los perros del mismo sexo. Con su peso, es imposible sujetarlo si tira. Muy apegado, puede llevar mal la soledad.",
        "Paupières mal positionnées, dysplasie de la hanche et du coude, dilatation-torsion de l'estomac, cardiomyopathie dilatée, infections des plis, coup de chaleur.",
        "Poorly positioned eyelids, hip and elbow dysplasia, gastric dilatation-volvulus, dilated cardiomyopathy, skin-fold infections, heatstroke.",
        "Fehlstellungen der Augenlider, Hüft- und Ellenbogendysplasie, Magendrehung, dilatative Kardiomyopathie, Hautfalteninfektionen, Hitzschlag.",
        "Párpados mal posicionados, displasia de cadera y de codo, dilatación-torsión gástrica, miocardiopatía dilatada, infecciones de los pliegues, golpe de calor.",
        "8 à 10 ans", "8 to 10 years", "8 bis 10 Jahre", "de 8 a 10 años"),

    "rottweiler" to listOf(
        "Naturellement méfiant envers les inconnus, il peut grogner, s'interposer ou mordre s'il juge qu'il y a une menace. Beaucoup supportent mal les chiens du même sexe adultes, et certains gardent leur gamelle ou leur place. Lourd, il est difficile à retenir, et l'ennui le rend plus réactif.",
        "Naturally wary of strangers, he may growl, step in or bite if he senses a threat. Many don't tolerate adult dogs of the same sex, and some guard their bowl or spot. Heavy, he is hard to hold back, and boredom makes him more reactive.",
        "Von Natur aus misstrauisch gegenüber Fremden, kann er knurren, sich dazwischenstellen oder beißen, wenn er eine Bedrohung sieht. Viele vertragen erwachsene gleichgeschlechtliche Hunde schlecht, und manche verteidigen Napf oder Platz. Schwer, ist er kaum zu halten, und Langeweile macht ihn reaktiver.",
        "Desconfiado por naturaleza con los desconocidos, puede gruñir, interponerse o morder si percibe una amenaza. Muchos soportan mal a los perros adultos del mismo sexo, y algunos guardan su comedero o su sitio. Pesado, cuesta retenerlo, y el aburrimiento lo vuelve más reactivo.",
        "Dysplasie de la hanche et du coude, rupture du ligament croisé, ostéosarcome et lymphome, sténose aortique, dilatation-torsion de l'estomac.",
        "Hip and elbow dysplasia, cruciate ligament rupture, osteosarcoma and lymphoma, aortic stenosis, gastric dilatation-volvulus.",
        "Hüft- und Ellenbogendysplasie, Kreuzbandriss, Osteosarkom und Lymphom, Aortenstenose, Magendrehung.",
        "Displasia de cadera y de codo, rotura del ligamento cruzado, osteosarcoma y linfoma, estenosis aórtica, dilatación-torsión gástrica.",
        "9 à 10 ans", "9 to 10 years", "9 bis 10 Jahre", "de 9 a 10 años"),

    "saint-bernard" to listOf(
        "Jeune et pas encore fini de grandir, il peut renverser un enfant ou une personne âgée en voulant jouer, et il est presque impossible à retenir s'il tire. Très attaché, il vit mal la solitude. Débonnaire, il peut toutefois se poster entre sa famille et un inconnu qui l'inquiète.",
        "When young and still growing, he may knock over a child or an elderly person while playing, and he's almost impossible to hold back if he pulls. Very attached, he copes badly with being alone. Good-natured, he may still position himself between his family and a stranger who worries him.",
        "Jung und noch im Wachstum, kann er beim Spielen ein Kind oder einen älteren Menschen umwerfen und ist kaum zu halten, wenn er zieht. Sehr anhänglich, verkraftet er das Alleinsein schlecht. Gutmütig, kann er sich dennoch zwischen seine Familie und einen Fremden stellen, der ihn beunruhigt.",
        "Joven y todavía en crecimiento, puede tirar al suelo a un niño o a una persona mayor queriendo jugar, y es casi imposible retenerlo si tira. Muy apegado, lleva mal la soledad. Bonachón, aun así puede ponerse entre su familia y un desconocido que lo inquieta.",
        "Dysplasie de la hanche et du coude, dilatation-torsion de l'estomac, ostéosarcome, cardiomyopathie dilatée, paupières mal positionnées, coup de chaleur.",
        "Hip and elbow dysplasia, gastric dilatation-volvulus, osteosarcoma, dilated cardiomyopathy, poorly positioned eyelids, heatstroke.",
        "Hüft- und Ellenbogendysplasie, Magendrehung, Osteosarkom, dilatative Kardiomyopathie, Fehlstellungen der Augenlider, Hitzschlag.",
        "Displasia de cadera y de codo, dilatación-torsión gástrica, osteosarcoma, miocardiopatía dilatada, párpados mal posicionados, golpe de calor.",
        "8 à 10 ans", "8 to 10 years", "8 bis 10 Jahre", "de 8 a 10 años"),

    "terre-neuve" to listOf(
        "Très attaché, il vit mal la solitude (il gémit, aboie ou détruit). Il mûrit lentement et, avec sa force, devient vite impossible à tenir s'il tire. Doux, il peut toutefois s'interposer entre sa famille et un inconnu qu'il juge menaçant.",
        "Very attached, he copes badly with being alone (he whines, barks or destroys). He matures slowly and, with his strength, quickly becomes impossible to hold if he pulls. Gentle, he may still step in between his family and a stranger he finds threatening.",
        "Sehr anhänglich, verkraftet er das Alleinsein schlecht (er winselt, bellt oder zerstört). Er wird spät erwachsen und ist mit seiner Kraft kaum zu halten, wenn er zieht. Sanft, kann er sich dennoch zwischen seine Familie und einen Fremden stellen, den er als bedrohlich empfindet.",
        "Muy apegado, lleva mal la soledad (gime, ladra o destroza). Madura despacio y, con su fuerza, se vuelve imposible de sujetar si tira. Dulce, aun así puede interponerse entre su familia y un desconocido que considera amenazante.",
        "Dysplasie de la hanche et du coude, rupture du ligament croisé, sténose sous-aortique et cardiomyopathie dilatée, cystinurie, dilatation-torsion de l'estomac, coup de chaleur.",
        "Hip and elbow dysplasia, cruciate ligament rupture, subaortic stenosis and dilated cardiomyopathy, cystinuria, gastric dilatation-volvulus, heatstroke.",
        "Hüft- und Ellenbogendysplasie, Kreuzbandriss, subaortale Stenose und dilatative Kardiomyopathie, Zystinurie, Magendrehung, Hitzschlag.",
        "Displasia de cadera y de codo, rotura del ligamento cruzado, estenosis subaórtica y miocardiopatía dilatada, cistinuria, dilatación-torsión gástrica, golpe de calor.",
        "8 à 10 ans", "8 to 10 years", "8 bis 10 Jahre", "de 8 a 10 años"),

    "akita-americain" to listOf(
        "L'intolérance envers les autres chiens est le trait le plus marqué de la race. Il garde sa maison avec sérieux et peut intervenir sans beaucoup prévenir, défend sa nourriture et ses objets, poursuit les petits animaux et accepte mal d'être tenu ou forcé.",
        "Intolerance of other dogs is the breed's most marked trait. He guards his home seriously and may act without much warning, defends his food and belongings, chases small animals and dislikes being held or forced.",
        "Unverträglichkeit mit anderen Hunden ist der ausgeprägteste Zug der Rasse. Er bewacht sein Zuhause ernsthaft und kann ohne große Vorwarnung eingreifen, verteidigt Futter und Gegenstände, jagt kleine Tiere und lässt sich ungern festhalten oder zwingen.",
        "La intolerancia hacia otros perros es el rasgo más marcado de la raza. Vigila su casa con seriedad y puede intervenir sin apenas avisar, defiende su comida y sus objetos, persigue a los animales pequeños y acepta mal que lo sujeten o lo fuercen.",
        "Syndrome uvéodermatologique (maladie auto-immune), hypothyroïdie, dysplasie de la hanche et du coude, dilatation-torsion de l'estomac.",
        "Uveodermatologic syndrome (an autoimmune disease), hypothyroidism, hip and elbow dysplasia, gastric dilatation-volvulus.",
        "Uveodermatologisches Syndrom (eine Autoimmunerkrankung), Schilddrüsenunterfunktion, Hüft- und Ellenbogendysplasie, Magendrehung.",
        "Síndrome uveodermatológico (enfermedad autoinmune), hipotiroidismo, displasia de cadera y de codo, dilatación-torsión gástrica.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "akita-inu" to listOf(
        "Les tensions avec les autres chiens sont le point de vigilance principal. Gardien silencieux, il peut être très méfiant avec les inconnus et réagir sans beaucoup prévenir. Il peut garder sa gamelle ou sa place, poursuivre les petits animaux et mal accepter les manipulations.",
        "Tension with other dogs is the main thing to watch. A silent guardian, he may be very wary of strangers and react without much warning. He may guard his bowl or spot, chase small animals and dislike being handled.",
        "Spannungen mit anderen Hunden sind der wichtigste Punkt. Als stiller Wächter kann er Fremden gegenüber sehr misstrauisch sein und ohne große Vorwarnung reagieren. Er kann Napf oder Platz verteidigen, kleine Tiere jagen und Berührungen schlecht vertragen.",
        "Las tensiones con otros perros son el principal punto que vigilar. Guardián silencioso, puede ser muy desconfiado con los desconocidos y reaccionar sin apenas avisar. Puede guardar su comedero o su sitio, perseguir animales pequeños y aceptar mal las manipulaciones.",
        "Syndrome uvéodermatologique (maladie auto-immune), hypothyroïdie, dysplasie de la hanche, dilatation-torsion de l'estomac, atrophie de la rétine.",
        "Uveodermatologic syndrome (an autoimmune disease), hypothyroidism, hip dysplasia, gastric dilatation-volvulus, retinal atrophy.",
        "Uveodermatologisches Syndrom (eine Autoimmunerkrankung), Schilddrüsenunterfunktion, Hüftdysplasie, Magendrehung, Netzhautatrophie.",
        "Síndrome uveodermatológico (enfermedad autoinmune), hipotiroidismo, displasia de cadera, dilatación-torsión gástrica, atrofia de retina.",
        "10 à 13 ans", "10 to 13 years", "10 bis 13 Jahre", "de 10 a 13 años"),

    "husky-siberien" to listOf(
        "Champion de l'évasion, il creuse, saute et ouvre les portes. Son instinct de prédation est très fort et il revient quand il le décide. Il hurle beaucoup, surtout seul, et peut faire de gros dégâts s'il s'ennuie. Certains sont touchés par le syndrome HSHA.",
        "An escape artist, he digs, jumps and opens doors. His prey drive is very strong and he comes back when he decides to. He howls a lot, especially when alone, and can do a lot of damage when bored. Some are affected by hypersensitivity-hyperactivity syndrome (HSHA).",
        "Ein Ausbruchskünstler, gräbt, springt und öffnet Türen. Sein Jagdtrieb ist sehr stark, und er kommt zurück, wann er will. Er heult viel, vor allem allein, und kann aus Langeweile große Schäden anrichten. Manche sind vom HSHA-Syndrom betroffen.",
        "Campeón de las fugas, excava, salta y abre puertas. Su instinto de caza es muy fuerte y vuelve cuando él decide. Aúlla mucho, sobre todo solo, y puede causar grandes destrozos si se aburre. Algunos padecen el síndrome HSHA.",
        "Problèmes des yeux (son point faible), dysplasie de la hanche et du coude, dermatose répondant au zinc, hypothyroïdie, coup de chaleur.",
        "Eye problems (his weak point), hip and elbow dysplasia, zinc-responsive dermatosis, hypothyroidism, heatstroke.",
        "Augenprobleme (seine Schwachstelle), Hüft- und Ellenbogendysplasie, zinkreaktive Dermatose, Schilddrüsenunterfunktion, Hitzschlag.",
        "Problemas oculares (su punto débil), displasia de cadera y de codo, dermatosis que responde al zinc, hipotiroidismo, golpe de calor.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "shiba-inu" to listOf(
        "C'est l'une des races qui gardent le plus leur gamelle, leurs jouets ou leur place. Beaucoup détestent être portés, tenus, brossés ou qu'on leur coupe les griffes. Chasseur indépendant, il fugue volontiers, poursuit les petits animaux et supporte parfois mal les autres chiens.",
        "He is one of the breeds most likely to guard his bowl, toys or spot. Many hate being picked up, held, brushed or having their nails clipped. An independent hunter, he readily runs off, chases small animals and sometimes doesn't tolerate other dogs.",
        "Er gehört zu den Rassen, die Napf, Spielzeug oder Platz am stärksten verteidigen. Viele hassen es, getragen, festgehalten, gebürstet oder an den Krallen geschnitten zu werden. Als unabhängiger Jäger büxt er gern aus, jagt kleine Tiere und verträgt andere Hunde manchmal schlecht.",
        "Es una de las razas que más guardan su comedero, sus juguetes o su sitio. Muchos odian que los cojan, los sujeten, los cepillen o les corten las uñas. Cazador independiente, se escapa con facilidad, persigue animales pequeños y a veces soporta mal a otros perros.",
        "Allergies de peau, luxation de la rotule, glaucome, hypothyroïdie.",
        "Skin allergies, luxating kneecap, glaucoma, hypothyroidism.",
        "Hautallergien, Patellaluxation, Glaukom, Schilddrüsenunterfunktion.",
        "Alergias de piel, luxación de rótula, glaucoma, hipotiroidismo.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "bichon-frise" to listOf(
        "L'anxiété de séparation est le problème le plus courant : il aboie, gémit, gratte la porte ou fait ses besoins dès qu'il est seul. Il peut aboyer pour réclamer, être long à devenir propre et, souvent porté, faire le fier face aux autres chiens.",
        "Separation anxiety is the most common problem: he barks, whines, scratches the door or soils as soon as he's alone. He may bark for attention, be slow to house-train and, often carried, act tough toward other dogs.",
        "Trennungsangst ist das häufigste Problem: Er bellt, winselt, kratzt an der Tür oder macht ins Haus, sobald er allein ist. Er kann bellen, um etwas einzufordern, lange brauchen, um stubenrein zu werden, und, oft getragen, anderen Hunden gegenüber den Starken spielen.",
        "La ansiedad por separación es el problema más habitual: ladra, gime, araña la puerta o hace sus necesidades en cuanto se queda solo. Puede ladrar para reclamar, tardar en aprender a hacer sus necesidades fuera y, a menudo en brazos, hacerse el valiente con otros perros.",
        "Calculs urinaires, allergies de peau, luxation de la rotule, cataracte, tartre.",
        "Urinary stones, skin allergies, luxating kneecap, cataracts, tartar.",
        "Harnsteine, Hautallergien, Patellaluxation, Katarakt, Zahnstein.",
        "Cálculos urinarios, alergias de piel, luxación de rótula, cataratas, sarro.",
        "12 à 15 ans, parfois plus", "12 to 15 years, sometimes longer", "12 bis 15 Jahre, manchmal länger", "de 12 a 15 años, a veces más"),

    "bichon-maltais" to listOf(
        "La difficulté à rester seul est le trouble le plus fréquent. Il vous suit partout, même aux toilettes, et aboie facilement. Porté face à un autre chien, il fait front commun avec son humain. Il peut être long à rendre propre.",
        "Difficulty being alone is the most common problem. He follows you everywhere, even to the bathroom, and barks easily. Carried in front of another dog, he teams up with his human. He can be slow to house-train.",
        "Schwierigkeiten mit dem Alleinsein sind das häufigste Problem. Er folgt Ihnen überallhin, sogar ins Bad, und bellt leicht. Auf dem Arm vor einem anderen Hund verbündet er sich mit seinem Menschen. Er kann lange brauchen, um stubenrein zu werden.",
        "La dificultad para quedarse solo es el problema más frecuente. Te sigue a todas partes, incluso al baño, y ladra con facilidad. En brazos frente a otro perro, hace frente común con su humano. Puede tardar en aprender a hacer sus necesidades fuera.",
        "Luxation de la rotule, tartre et dents de lait qui ne tombent pas, larmoiement, affaissement de la trachée, shunt porto-systémique, maladie de la valve mitrale avec l'âge.",
        "Luxating kneecap, tartar and retained baby teeth, tear staining, collapsing trachea, portosystemic shunt, mitral valve disease with age.",
        "Patellaluxation, Zahnstein und nicht ausfallende Milchzähne, Tränenfluss, Trachealkollaps, portosystemischer Shunt, Mitralklappenerkrankung im Alter.",
        "Luxación de rótula, sarro y dientes de leche que no se caen, lagrimeo, colapso traqueal, shunt portosistémico, enfermedad de la válvula mitral con la edad.",
        "12 à 15 ans, souvent plus", "12 to 15 years, often longer", "12 bis 15 Jahre, oft länger", "de 12 a 15 años, a menudo más"),

    "caniche" to listOf(
        "Très attaché, il vit mal la solitude et aboie facilement s'il s'ennuie. Certains, surtout les petits formats, sont très émotifs. Le nain et le toy, souvent soulevés quand un chien approche, peuvent devenir réactifs. Mal habitué au toilettage, il peut grogner ou mordre.",
        "Very attached, he copes badly with being alone and barks easily when bored. Some, especially the small sizes, are very emotional. Miniature and toy poodles, often picked up when a dog approaches, may become reactive. If not used to grooming, he may growl or bite.",
        "Sehr anhänglich, verkraftet er das Alleinsein schlecht und bellt leicht, wenn er sich langweilt. Manche, vor allem die kleinen Größen, sind sehr emotional. Zwerg- und Toypudel, die oft hochgenommen werden, wenn ein Hund kommt, können reaktiv werden. Ist er die Fellpflege nicht gewohnt, kann er knurren oder beißen.",
        "Muy apegado, lleva mal la soledad y ladra con facilidad si se aburre. Algunos, sobre todo los tamaños pequeños, son muy emotivos. El enano y el toy, a menudo cogidos en brazos cuando se acerca un perro, pueden volverse reactivos. Si no está acostumbrado al aseo, puede gruñir o morder.",
        "Atrophie de la rétine et cataracte, luxation de la rotule et maladie de Legg-Calvé-Perthes chez les petits, dilatation-torsion de l'estomac chez le grand, épilepsie, otites, diabète.",
        "Retinal atrophy and cataracts, luxating kneecap and Legg-Calvé-Perthes disease in small sizes, gastric dilatation-volvulus in standard poodles, epilepsy, ear infections, diabetes.",
        "Netzhautatrophie und Katarakt, Patellaluxation und Legg-Calvé-Perthes-Krankheit bei kleinen Größen, Magendrehung beim Großpudel, Epilepsie, Ohrentzündungen, Diabetes.",
        "Atrofia de retina y cataratas, luxación de rótula y enfermedad de Legg-Calvé-Perthes en los pequeños, dilatación-torsión gástrica en el grande, epilepsia, otitis, diabetes.",
        "12 à 15 ans, souvent plus pour les petits formats", "12 to 15 years, often longer for small sizes", "12 bis 15 Jahre, bei kleinen Größen oft länger", "de 12 a 15 años, a menudo más en los tamaños pequeños"),

    "carlin" to listOf(
        "Très attaché, il vit mal la solitude et peut être long à rendre propre. Gourmand, il réclame, vole et peut grogner pour défendre un morceau. Souvent porté, il peut devenir hargneux envers les autres chiens depuis les bras. Le nettoyage des plis ou des yeux peut devenir un combat.",
        "Very attached, he copes badly with being alone and can be slow to house-train. Greedy, he begs, steals and may growl to defend a morsel. Often carried, he may turn snappy toward other dogs from someone's arms. Cleaning his skin folds or eyes can become a fight.",
        "Sehr anhänglich, verkraftet er das Alleinsein schlecht und kann lange brauchen, um stubenrein zu werden. Verfressen, bettelt und stiehlt er und kann knurren, um einen Bissen zu verteidigen. Oft getragen, kann er vom Arm aus andere Hunde anpöbeln. Das Reinigen der Falten oder Augen kann zum Kampf werden.",
        "Muy apegado, lleva mal la soledad y puede tardar en aprender a hacer sus necesidades fuera. Glotón, pide, roba y puede gruñir para defender un bocado. A menudo en brazos, puede volverse arisco con otros perros desde ahí. Limpiar los pliegues o los ojos puede convertirse en una lucha.",
        "Syndrome brachycéphale (le grand problème de la race), blessures des yeux, encéphalite du carlin, malformations des vertèbres, infections des plis, luxation de la rotule.",
        "Brachycephalic syndrome (the breed's main problem), eye injuries, pug encephalitis, vertebral malformations, skin-fold infections, luxating kneecap.",
        "Brachyzephalie-Syndrom (das Hauptproblem der Rasse), Augenverletzungen, Mops-Enzephalitis, Wirbelfehlbildungen, Hautfalteninfektionen, Patellaluxation.",
        "Síndrome braquicefálico (el gran problema de la raza), lesiones oculares, encefalitis del carlino, malformaciones vertebrales, infecciones de los pliegues, luxación de rótula.",
        "12 à 14 ans, parfois moins s'il respire mal", "12 to 14 years, sometimes less if breathing is badly affected", "12 bis 14 Jahre, bei starken Atemproblemen manchmal weniger", "de 12 a 14 años, a veces menos si respira mal"),

    "chihuahua" to listOf(
        "Pour un chien de 2 kilos, le monde est souvent menaçant : il peut être peureux et réactif. Dans les bras, il devient souvent un petit chef. Très attaché à une personne, il peut grogner quand quelqu'un s'en approche, aboie beaucoup, est long à rendre propre et, porté partout, n'apprend pas à être seul.",
        "For a 2-kilo dog, the world often feels threatening: he may be fearful and reactive. In someone's arms, he often turns into a little boss. Very attached to one person, he may growl when someone approaches them, barks a lot, is slow to house-train and, carried everywhere, never learns to be alone.",
        "Für einen 2-Kilo-Hund ist die Welt oft bedrohlich: Er kann ängstlich und reaktiv sein. Auf dem Arm wird er oft zum kleinen Chef. Sehr an eine Person gebunden, kann er knurren, wenn sich jemand ihr nähert, bellt viel, wird spät stubenrein und lernt, überallhin getragen, nie das Alleinsein.",
        "Para un perro de 2 kilos, el mundo suele ser amenazante: puede ser miedoso y reactivo. En brazos, a menudo se convierte en un pequeño jefe. Muy apegado a una persona, puede gruñir cuando alguien se le acerca, ladra mucho, tarda en aprender a hacer sus necesidades fuera y, llevado a todas partes, no aprende a estar solo.",
        "Dents (point faible majeur), luxation de la rotule, affaissement de la trachée, fontanelle, hypoglycémie du chiot, maladies des valves cardiaques chez l'âgé.",
        "Teeth (a major weak point), luxating kneecap, collapsing trachea, open fontanelle, puppy hypoglycemia, heart valve disease in older dogs.",
        "Zähne (eine große Schwachstelle), Patellaluxation, Trachealkollaps, offene Fontanelle, Unterzuckerung beim Welpen, Herzklappenerkrankungen im Alter.",
        "Dientes (un punto débil importante), luxación de rótula, colapso traqueal, fontanela abierta, hipoglucemia del cachorro, enfermedades de las válvulas cardíacas en el perro mayor.",
        "14 à 16 ans, parfois plus", "14 to 16 years, sometimes longer", "14 bis 16 Jahre, manchmal länger", "de 14 a 16 años, a veces más"),

    "coton-de-tulear" to listOf(
        "La difficulté à rester seul est le trouble le plus fréquent. Véritable pot de colle, il vous suit partout, réclame sans cesse de l'attention et aboie pour obtenir un jeu ou une caresse. Soulevé à chaque rencontre, il peut devenir réactif envers les autres chiens. Il peut être long à rendre propre.",
        "Difficulty being alone is the most common problem. A real Velcro dog, he follows you everywhere, constantly seeks attention and barks to get play or a cuddle. Picked up at every encounter, he may become reactive toward other dogs. He can be slow to house-train.",
        "Schwierigkeiten mit dem Alleinsein sind das häufigste Problem. Als echte Klette folgt er Ihnen überallhin, fordert ständig Aufmerksamkeit und bellt, um Spiel oder Streicheleinheiten zu bekommen. Bei jeder Begegnung hochgenommen, kann er anderen Hunden gegenüber reaktiv werden. Er kann lange brauchen, um stubenrein zu werden.",
        "La dificultad para quedarse solo es el problema más frecuente. Auténtica lapa, te sigue a todas partes, reclama atención sin parar y ladra para conseguir un juego o una caricia. Cogido en brazos en cada encuentro, puede volverse reactivo con otros perros. Puede tardar en aprender a hacer sus necesidades fuera.",
        "Luxation de la rotule, rétinopathie multifocale, otites, tartre, irritations de la peau sous le poil.",
        "Luxating kneecap, multifocal retinopathy, ear infections, tartar, skin irritation under the coat.",
        "Patellaluxation, multifokale Retinopathie, Ohrentzündungen, Zahnstein, Hautreizungen unter dem Fell.",
        "Luxación de rótula, retinopatía multifocal, otitis, sarro, irritaciones de piel bajo el pelo.",
        "14 à 16 ans", "14 to 16 years", "14 bis 16 Jahre", "de 14 a 16 años"),

    "havanais" to listOf(
        "L'anxiété de séparation est son principal point faible : il peut pleurer, aboyer, détruire ou faire ses besoins seul. Véritable pot de colle, il vit mal le moindre éloignement. Il aboie volontiers et peut être craintif avec les inconnus s'il a été peu socialisé.",
        "Separation anxiety is his main weak point: he may cry, bark, destroy or soil when alone. A real Velcro dog, he copes badly with the slightest separation. He barks readily and may be fearful with strangers if poorly socialized.",
        "Trennungsangst ist seine größte Schwachstelle: Allein kann er weinen, bellen, zerstören oder ins Haus machen. Als echte Klette verkraftet er die kleinste Trennung schlecht. Er bellt gern und kann Fremden gegenüber ängstlich sein, wenn er wenig sozialisiert wurde.",
        "La ansiedad por separación es su principal punto débil: solo, puede llorar, ladrar, destrozar o hacer sus necesidades. Auténtica lapa, lleva mal la más mínima separación. Ladra con facilidad y puede ser miedoso con los desconocidos si está poco socializado.",
        "Luxation de la rotule, maladie de Legg-Calvé-Perthes, pattes avant arquées, cataracte et atrophie de la rétine, shunt portosystémique.",
        "Luxating kneecap, Legg-Calvé-Perthes disease, bowed front legs, cataracts and retinal atrophy, portosystemic shunt.",
        "Patellaluxation, Legg-Calvé-Perthes-Krankheit, gebogene Vorderbeine, Katarakt und Netzhautatrophie, portosystemischer Shunt.",
        "Luxación de rótula, enfermedad de Legg-Calvé-Perthes, patas delanteras arqueadas, cataratas y atrofia de retina, shunt portosistémico.",
        "13 à 15 ans, parfois plus", "13 to 15 years, sometimes longer", "13 bis 15 Jahre, manchmal länger", "de 13 a 15 años, a veces más"),

    "schnauzer-nain" to listOf(
        "Excellent chien d'alerte, il signale tout par ses aboiements. Sûr de lui malgré sa taille, il peut provoquer des chiens bien plus gros. Il peut garder son panier, ses jouets ou un humain en grognant, et vit mal la solitude.",
        "An excellent alert dog, he announces everything by barking. Confident despite his size, he may provoke much bigger dogs. He may guard his bed, toys or a person with a growl, and copes badly with being alone.",
        "Ein ausgezeichneter Melder, kündigt er alles mit Bellen an. Trotz seiner Größe selbstbewusst, kann er viel größere Hunde provozieren. Er kann Körbchen, Spielzeug oder einen Menschen knurrend verteidigen und verkraftet das Alleinsein schlecht.",
        "Excelente perro de alerta, lo avisa todo ladrando. Seguro de sí mismo pese a su tamaño, puede provocar a perros mucho más grandes. Puede guardar su cama, sus juguetes o a una persona gruñendo, y lleva mal la soledad.",
        "Hyperlipidémie et pancréatite, diabète, calculs urinaires, shunt portosystémique, cataracte et atrophie de la rétine.",
        "Hyperlipidemia and pancreatitis, diabetes, urinary stones, portosystemic shunt, cataracts and retinal atrophy.",
        "Hyperlipidämie und Pankreatitis, Diabetes, Harnsteine, portosystemischer Shunt, Katarakt und Netzhautatrophie.",
        "Hiperlipidemia y pancreatitis, diabetes, cálculos urinarios, shunt portosistémico, cataratas y atrofia de retina.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "shih-tzu" to listOf(
        "Réputé long à rendre propre, il mange parfois ses excréments. Mal habitué au brossage ou au toilettage, il peut grogner ou mordre. Dans les bras, il peut se montrer réactif envers les autres chiens. Il vit mal la solitude et certains gardent leurs ressources.",
        "Known for being slow to house-train, he sometimes eats his own droppings. If not used to brushing or grooming, he may growl or bite. In someone's arms, he may be reactive toward other dogs. He copes badly with being alone, and some guard their resources.",
        "Er gilt als schwer stubenrein zu bekommen und frisst manchmal seinen Kot. Ist er Bürsten oder Fellpflege nicht gewohnt, kann er knurren oder beißen. Auf dem Arm kann er anderen Hunden gegenüber reaktiv sein. Er verkraftet das Alleinsein schlecht, und manche verteidigen ihre Ressourcen.",
        "Conocido por tardar en aprender a hacer sus necesidades fuera, a veces se come sus excrementos. Si no está acostumbrado al cepillado o al aseo, puede gruñir o morder. En brazos, puede mostrarse reactivo con otros perros. Lleva mal la soledad, y algunos guardan sus recursos.",
        "Syndrome brachycéphale, blessures des yeux, tartre et dents mal placées, luxation de la rotule, hernie discale, dysplasie rénale.",
        "Brachycephalic syndrome, eye injuries, tartar and misaligned teeth, luxating kneecap, slipped disc, renal dysplasia.",
        "Brachyzephalie-Syndrom, Augenverletzungen, Zahnstein und Zahnfehlstellungen, Patellaluxation, Bandscheibenvorfall, Nierendysplasie.",
        "Síndrome braquicefálico, lesiones oculares, sarro y dientes mal colocados, luxación de rótula, hernia discal, displasia renal.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "spitz-nain" to listOf(
        "Les aboiements sont le trouble le plus fréquent, souvent depuis les bras, quand on le soulève pour le protéger d'un chien. Porté, brossé ou soulevé sans précaution, il peut grogner ou mordre. Certains gardent leur maître ou leurs ressources, et il vit mal la solitude.",
        "Barking is the most common problem, often from someone's arms, when he's picked up to protect him from a dog. Carried, brushed or lifted without care, he may growl or bite. Some guard their owner or resources, and he copes badly with being alone.",
        "Bellen ist das häufigste Problem, oft vom Arm aus, wenn man ihn hochnimmt, um ihn vor einem Hund zu schützen. Ohne Vorsicht getragen, gebürstet oder hochgehoben, kann er knurren oder beißen. Manche verteidigen ihren Menschen oder ihre Ressourcen, und er verkraftet das Alleinsein schlecht.",
        "Los ladridos son el problema más frecuente, a menudo desde los brazos, cuando lo cogen para protegerlo de un perro. Si lo cogen, lo cepillan o lo levantan sin cuidado, puede gruñir o morder. Algunos guardan a su dueño o sus recursos, y lleva mal la soledad.",
        "Luxation de la rotule (très fréquente), affaissement de la trachée, alopécie X, tartre et dents de lait qui ne tombent pas, hypoglycémie du chiot.",
        "Luxating kneecap (very common), collapsing trachea, alopecia X, tartar and retained baby teeth, puppy hypoglycemia.",
        "Patellaluxation (sehr häufig), Trachealkollaps, Alopezie X, Zahnstein und nicht ausfallende Milchzähne, Unterzuckerung beim Welpen.",
        "Luxación de rótula (muy frecuente), colapso traqueal, alopecia X, sarro y dientes de leche que no se caen, hipoglucemia del cachorro.",
        "12 à 16 ans", "12 to 16 years", "12 bis 16 Jahre", "de 12 a 16 años"),

    "beagle" to listOf(
        "Il aboie, hurle et « chante », surtout quand il s'ennuie ou qu'il est seul. Chien de meute, il peut aussi détruire ou faire ses besoins en votre absence. Sur une piste, il n'entend plus rien. Il vole la nourriture et certains grognent pour garder un butin.",
        "He barks, howls and \"sings\", especially when bored or alone. A pack dog, he may also destroy things or soil when you're away. On a scent trail, he hears nothing else. He steals food, and some growl to keep their loot.",
        "Er bellt, heult und „singt“, vor allem wenn er sich langweilt oder allein ist. Als Meutehund kann er in Ihrer Abwesenheit auch zerstören oder ins Haus machen. Auf einer Fährte hört er nichts mehr. Er stiehlt Futter, und manche knurren, um ihre Beute zu behalten.",
        "Ladra, aúlla y «canta», sobre todo cuando se aburre o está solo. Perro de jauría, también puede destrozar o hacer sus necesidades en tu ausencia. Cuando sigue un rastro, no oye nada más. Roba comida, y algunos gruñen para guardar su botín.",
        "Obésité (très fréquente), épilepsie, hypothyroïdie, hernie discale, otites, glaucome.",
        "Obesity (very common), epilepsy, hypothyroidism, slipped disc, ear infections, glaucoma.",
        "Übergewicht (sehr häufig), Epilepsie, Schilddrüsenunterfunktion, Bandscheibenvorfall, Ohrentzündungen, Glaukom.",
        "Obesidad (muy frecuente), epilepsia, hipotiroidismo, hernia discal, otitis, glaucoma.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "braque-allemand" to listOf(
        "C'est une race souvent touchée par le syndrome HSHA. Seul trop longtemps, il ronge, creuse, aboie ou gémit. Son instinct de chasse le pousse à suivre une piste parfois très loin et à poursuivre chats, poules ou petits animaux.",
        "This breed is often affected by hypersensitivity-hyperactivity syndrome (HSHA). Left alone too long, he chews, digs, barks or whines. His hunting instinct drives him to follow a trail, sometimes very far, and to chase cats, hens or small animals.",
        "Diese Rasse ist häufig vom HSHA-Syndrom betroffen. Zu lange allein, nagt, gräbt, bellt oder winselt er. Sein Jagdtrieb lässt ihn Fährten folgen, manchmal sehr weit, und Katzen, Hühner oder kleine Tiere jagen.",
        "Es una raza a menudo afectada por el síndrome HSHA. Solo demasiado tiempo, roe, excava, ladra o gime. Su instinto de caza lo lleva a seguir un rastro, a veces muy lejos, y a perseguir gatos, gallinas o animales pequeños.",
        "Dilatation-torsion de l'estomac, dysplasie de la hanche, entropion, lupus cutané héréditaire, blessures (ronces, coupures, épillets).",
        "Gastric dilatation-volvulus, hip dysplasia, entropion, hereditary cutaneous lupus, injuries (brambles, cuts, grass awns).",
        "Magendrehung, Hüftdysplasie, Entropium, erblicher kutaner Lupus, Verletzungen (Dornen, Schnitte, Grannen).",
        "Dilatación-torsión gástrica, displasia de cadera, entropión, lupus cutáneo hereditario, heridas (zarzas, cortes, espigas).",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "dalmatien" to listOf(
        "S'il ne se dépense pas assez, il s'agite, détruit, aboie et ne tient pas en place. Un dalmatien sourd, même d'une seule oreille, peut sursauter violemment et mordre s'il est touché ou réveillé par surprise. Certains sont très émotifs, et il vit mal la solitude.",
        "If he doesn't burn off energy, he becomes restless, destroys, barks and can't stay still. A deaf dalmatian, even in one ear, may startle violently and bite if touched or woken by surprise. Some are very emotional, and he copes badly with being alone.",
        "Ohne genug Auslastung wird er unruhig, zerstört, bellt und kommt nicht zur Ruhe. Ein tauber Dalmatiner, selbst nur auf einem Ohr, kann heftig erschrecken und beißen, wenn er überraschend berührt oder geweckt wird. Manche sind sehr emotional, und er verkraftet das Alleinsein schlecht.",
        "Si no se desgasta lo suficiente, se agita, destroza, ladra y no para quieto. Un dálmata sordo, aunque sea de un solo oído, puede sobresaltarse violentamente y morder si lo tocan o lo despiertan por sorpresa. Algunos son muy emotivos, y lleva mal la soledad.",
        "Surdité (la race la plus touchée), calculs urinaires (il élimine mal l'acide urique), allergies de peau.",
        "Deafness (the most affected breed), urinary stones (he poorly eliminates uric acid), skin allergies.",
        "Taubheit (die am stärksten betroffene Rasse), Harnsteine (er scheidet Harnsäure schlecht aus), Hautallergien.",
        "Sordera (la raza más afectada), cálculos urinarios (elimina mal el ácido úrico), alergias de piel.",
        "11 à 13 ans", "11 to 13 years", "11 bis 13 Jahre", "de 11 a 13 años"),

    "epagneul-breton" to listOf(
        "S'il ne se dépense pas assez, il s'agite, aboie, détruit et ne tient pas en place. Dès qu'il croise une piste, il oublie le rappel. Certains sont très émotifs, et le jeune peut faire quelques gouttes d'urine quand on l'accueille ou le gronde. Il vit mal la solitude.",
        "If he doesn't burn off energy, he becomes restless, barks, destroys and can't stay still. As soon as he picks up a scent, he forgets his recall. Some are very emotional, and young dogs may dribble a little urine when greeted or scolded. He copes badly with being alone.",
        "Ohne genug Auslastung wird er unruhig, bellt, zerstört und kommt nicht zur Ruhe. Sobald er eine Fährte findet, vergisst er den Rückruf. Manche sind sehr emotional, und Junghunde verlieren bei Begrüßung oder Tadel ein paar Tropfen Urin. Er verkraftet das Alleinsein schlecht.",
        "Si no se desgasta lo suficiente, se agita, ladra, destroza y no para quieto. En cuanto encuentra un rastro, olvida la llamada. Algunos son muy emotivos, y el joven puede soltar unas gotas de orina al saludarlo o reñirlo. Lleva mal la soledad.",
        "Dysplasie de la hanche, épilepsie, otites, épillets.",
        "Hip dysplasia, epilepsy, ear infections, grass awns.",
        "Hüftdysplasie, Epilepsie, Ohrentzündungen, Grannen.",
        "Displasia de cadera, epilepsia, otitis, espigas.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "setter-anglais" to listOf(
        "Quand il a une piste, plus rien n'existe. Certains sont sujets au syndrome HSHA : ils ne tiennent pas en place et réagissent à tout. S'il s'ennuie ou reste seul trop longtemps, il ronge, creuse et vide les poubelles. Très attaché, il vit mal l'absence de ses humains.",
        "When he's on a trail, nothing else exists. Some are prone to hypersensitivity-hyperactivity syndrome (HSHA): they can't stay still and react to everything. Bored or left alone too long, he chews, digs and raids the bins. Very attached, he copes badly when his people are away.",
        "Hat er eine Fährte, existiert nichts anderes mehr. Manche neigen zum HSHA-Syndrom: Sie kommen nicht zur Ruhe und reagieren auf alles. Gelangweilt oder zu lange allein, nagt, gräbt und plündert er Mülleimer. Sehr anhänglich, verkraftet er die Abwesenheit seiner Menschen schlecht.",
        "Cuando sigue un rastro, nada más existe. Algunos son propensos al síndrome HSHA: no paran quietos y reaccionan a todo. Si se aburre o se queda solo demasiado tiempo, roe, excava y vacía la basura. Muy apegado, lleva mal la ausencia de los suyos.",
        "Otites, surdité congénitale chez les chiens très blancs, dysplasie de la hanche et du coude, allergies de peau, hypothyroïdie, épillets.",
        "Ear infections, congenital deafness in very white dogs, hip and elbow dysplasia, skin allergies, hypothyroidism, grass awns.",
        "Ohrentzündungen, angeborene Taubheit bei sehr weißen Hunden, Hüft- und Ellenbogendysplasie, Hautallergien, Schilddrüsenunterfunktion, Grannen.",
        "Otitis, sordera congénita en perros muy blancos, displasia de cadera y de codo, alergias de piel, hipotiroidismo, espigas.",
        "11 à 14 ans", "11 to 14 years", "11 bis 14 Jahre", "de 11 a 14 años"),

    "teckel" to listOf(
        "Il a une voix puissante et aboie volontiers. Beaucoup gardent leur gamelle, leur panier ou leur place et peuvent grogner ou mordre. Méfiant, il peut pincer les visiteurs ou les enfants qu'il connaît mal. Long à rendre propre, il refuse souvent de sortir sous la pluie, et sur une piste il n'entend plus rien.",
        "He has a powerful voice and barks readily. Many guard their bowl, bed or spot and may growl or bite. Wary, he may nip visitors or children he doesn't know well. Slow to house-train, he often refuses to go out in the rain, and on a scent he hears nothing else.",
        "Er hat eine kräftige Stimme und bellt gern. Viele verteidigen Napf, Körbchen oder Platz und können knurren oder beißen. Misstrauisch, kann er Besucher oder Kinder zwicken, die er kaum kennt. Er wird spät stubenrein, will bei Regen oft nicht hinaus und hört auf einer Fährte nichts mehr.",
        "Tiene una voz potente y ladra con facilidad. Muchos guardan su comedero, su cama o su sitio y pueden gruñir o morder. Desconfiado, puede pellizcar a las visitas o a los niños que conoce poco. Tarda en aprender a hacer sus necesidades fuera, a menudo se niega a salir con lluvia, y siguiendo un rastro no oye nada más.",
        "Hernie discale (le grand problème de la race), obésité qui l'aggrave, atrophie de la rétine, tartre, épilepsie.",
        "Slipped disc (the breed's main problem), obesity which makes it worse, retinal atrophy, tartar, epilepsy.",
        "Bandscheibenvorfall (das Hauptproblem der Rasse), Übergewicht, das ihn begünstigt, Netzhautatrophie, Zahnstein, Epilepsie.",
        "Hernia discal (el gran problema de la raza), obesidad que la agrava, atrofia de retina, sarro, epilepsia.",
        "12 à 16 ans", "12 to 16 years", "12 bis 16 Jahre", "de 12 a 16 años"),

    "berger-belge-tervueren" to listOf(
        "Très sensible, il peut réagir vivement aux bruits, aux inconnus et à tout ce qui bouge, et chercher à rassembler ou à poursuivre. Sans assez d'activité, il s'agite et vit mal la solitude. Il est sujet au syndrome HSHA.",
        "Very sensitive, he may react strongly to noises, strangers and anything that moves, and try to herd or chase. Without enough activity he becomes restless and copes badly with being alone. He is prone to hypersensitivity-hyperactivity syndrome (HSHA).",
        "Sehr sensibel, kann er heftig auf Geräusche, Fremde und alles Bewegliche reagieren und versuchen zu hüten oder zu jagen. Ohne genug Beschäftigung wird er unruhig und verkraftet das Alleinsein schlecht. Er neigt zum Hypersensibilitäts-Hyperaktivitäts-Syndrom (HSHA).",
        "Muy sensible, puede reaccionar con fuerza a los ruidos, a los desconocidos y a todo lo que se mueve, e intentar reunir o perseguir. Sin suficiente actividad se agita y lleva mal la soledad. Es propenso al síndrome de hipersensibilidad-hiperactividad (HSHA).",
        "Épilepsie, dysplasie de la hanche et du coude, atrophie progressive de la rétine, cataracte, hypothyroïdie.",
        "Epilepsy, hip and elbow dysplasia, progressive retinal atrophy, cataracts, hypothyroidism.",
        "Epilepsie, Hüft- und Ellenbogendysplasie, progressive Retinaatrophie, Katarakt, Schilddrüsenunterfunktion.",
        "Epilepsia, displasia de cadera y de codo, atrofia progresiva de retina, cataratas, hipotiroidismo.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "berger-de-brie" to listOf(
        "Gardien dans l'âme, il peut se méfier des inconnus et chercher à rassembler les enfants ou les autres animaux. Certains supportent mal les chiens du même sexe. Très attaché aux siens, il vit mal la solitude.",
        "A guardian at heart, he may be wary of strangers and try to herd children or other animals. Some don't get on with dogs of the same sex. Very attached to his people, he copes badly with being alone.",
        "Ein Wächter durch und durch, kann er Fremden misstrauen und versuchen, Kinder oder andere Tiere zusammenzutreiben. Manche vertragen sich schlecht mit gleichgeschlechtlichen Hunden. Sehr an seinen Menschen hängend, verkraftet er das Alleinsein schlecht.",
        "Guardián por naturaleza, puede desconfiar de los desconocidos e intentar reunir a los niños o a otros animales. Algunos llevan mal a los perros del mismo sexo. Muy apegado a los suyos, lleva mal la soledad.",
        "Dysplasie de la hanche, dilatation-torsion de l'estomac, cécité nocturne congénitale, atrophie progressive de la rétine, hypothyroïdie.",
        "Hip dysplasia, gastric dilatation-volvulus, congenital stationary night blindness, progressive retinal atrophy, hypothyroidism.",
        "Hüftdysplasie, Magendrehung, angeborene Nachtblindheit, progressive Retinaatrophie, Schilddrüsenunterfunktion.",
        "Displasia de cadera, dilatación-torsión gástrica, ceguera nocturna congénita, atrofia progresiva de retina, hipotiroidismo.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "berger-des-pyrenees" to listOf(
        "Petit berger très vif, il aboie beaucoup et se méfie volontiers des inconnus. Il peut réagir à tout ce qui bouge et chercher à rassembler. Sans assez d'activité, il devient agité. Il est sujet au syndrome HSHA.",
        "A very lively little herding dog, he barks a lot and is often wary of strangers. He may react to anything that moves and try to herd. Without enough activity, he becomes restless. He is prone to hypersensitivity-hyperactivity syndrome (HSHA).",
        "Als sehr lebhafter kleiner Hütehund bellt er viel und ist Fremden gegenüber oft misstrauisch. Er kann auf alles Bewegliche reagieren und versuchen zu hüten. Ohne genug Beschäftigung wird er unruhig. Er neigt zum Hypersensibilitäts-Hyperaktivitäts-Syndrom (HSHA).",
        "Pequeño pastor muy vivo, ladra mucho y suele desconfiar de los desconocidos. Puede reaccionar a todo lo que se mueve e intentar reunir. Sin suficiente actividad, se agita. Es propenso al síndrome de hipersensibilidad-hiperactividad (HSHA).",
        "Dysplasie de la hanche, luxation de la rotule, épilepsie, atrophie progressive de la rétine, sensibilité à certains médicaments (MDR1).",
        "Hip dysplasia, luxating kneecap, epilepsy, progressive retinal atrophy, sensitivity to certain medicines (MDR1).",
        "Hüftdysplasie, Patellaluxation, Epilepsie, progressive Retinaatrophie, Empfindlichkeit gegenüber bestimmten Medikamenten (MDR1).",
        "Displasia de cadera, luxación de rótula, epilepsia, atrofia progresiva de retina, sensibilidad a ciertos medicamentos (MDR1).",
        "13 à 16 ans", "13 to 16 years", "13 bis 16 Jahre", "de 13 a 16 años"),

    "flat-coated-retriever" to listOf(
        "Éternel adolescent, il saute, mâchonne tout ce qu'il trouve et a du mal à se calmer, souvent jusqu'à trois ou quatre ans. Très sociable, il vit mal la solitude et peut alors aboyer ou détruire. Gourmand, il se sert volontiers sur la table.",
        "An eternal teenager, he jumps up, chews whatever he finds and struggles to calm down, often until three or four years old. Very sociable, he copes badly with being alone and may then bark or destroy things. Greedy, he readily helps himself from the table.",
        "Als ewiger Teenager springt er hoch, kaut alles an, was er findet, und kommt schwer zur Ruhe, oft bis zum Alter von drei oder vier Jahren. Sehr gesellig, verkraftet er das Alleinsein schlecht und kann dann bellen oder zerstören. Verfressen, bedient er sich gern am Tisch.",
        "Eterno adolescente, salta, mordisquea todo lo que encuentra y le cuesta calmarse, a menudo hasta los tres o cuatro años. Muy sociable, lleva mal la soledad y puede entonces ladrar o destrozar. Glotón, se sirve de la mesa con gusto.",
        "Cancers (dont le sarcome histiocytaire), glaucome, luxation de la rotule, dysplasie de la hanche, dilatation-torsion de l'estomac.",
        "Cancers (including histiocytic sarcoma), glaucoma, luxating kneecap, hip dysplasia, gastric dilatation-volvulus.",
        "Krebs (darunter das histiozytäre Sarkom), Glaukom, Patellaluxation, Hüftdysplasie, Magendrehung.",
        "Cánceres (entre ellos el sarcoma histiocítico), glaucoma, luxación de rótula, displasia de cadera, dilatación-torsión gástrica.",
        "8 à 10 ans", "8 to 10 years", "8 bis 10 Jahre", "de 8 a 10 años"),

    "retriever-de-la-nouvelle-ecosse" to listOf(
        "Excité, il pousse un cri strident très typique de la race. Sans assez de dépense, il ne tient pas en place, et certains deviennent obsédés par la balle. Peu socialisé, il peut se montrer réservé ou craintif avec les inconnus.",
        "When excited, he lets out a shrill scream typical of the breed. Without enough exercise he can't keep still, and some become obsessed with the ball. If poorly socialized, he may be reserved or fearful with strangers.",
        "Aufgeregt stößt er einen schrillen, rassetypischen Schrei aus. Ohne genug Auslastung kommt er nicht zur Ruhe, und manche werden ballbesessen. Wenig sozialisiert, kann er Fremden gegenüber zurückhaltend oder ängstlich sein.",
        "Cuando se excita, lanza un grito estridente típico de la raza. Sin suficiente desgaste no para quieto, y algunos se obsesionan con la pelota. Poco socializado, puede mostrarse reservado o temeroso con los desconocidos.",
        "Maladies auto-immunes (dont la méningite-artérite répondant aux corticoïdes), maladie d'Addison, hypothyroïdie, atrophie progressive de la rétine, anomalie de l'œil du colley, dysplasie de la hanche.",
        "Autoimmune diseases (including steroid-responsive meningitis-arteritis), Addison's disease, hypothyroidism, progressive retinal atrophy, collie eye anomaly, hip dysplasia.",
        "Autoimmunerkrankungen (darunter die steroidresponsive Meningitis-Arteriitis), Morbus Addison, Schilddrüsenunterfunktion, progressive Retinaatrophie, Collie-Eye-Anomalie, Hüftdysplasie.",
        "Enfermedades autoinmunes (entre ellas la meningitis-arteritis que responde a corticoides), enfermedad de Addison, hipotiroidismo, atrofia progresiva de retina, anomalía del ojo del collie, displasia de cadera.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "airedale-terrier" to listOf(
        "S'il s'ennuie, il creuse, mâchonne et vide les poubelles. Il garde un fort instinct de chasse envers les chats et les petits animaux, et certains mâles supportent mal les chiens du même sexe. Lancé sur une piste, il n'entend plus le rappel.",
        "If bored, he digs, chews and empties the bins. He keeps a strong hunting instinct toward cats and small animals, and some males don't get on with dogs of the same sex. Once on a scent, he no longer hears the recall.",
        "Langweilt er sich, gräbt, kaut und leert er die Mülleimer. Er hat einen starken Jagdtrieb gegenüber Katzen und Kleintieren, und manche Rüden vertragen sich schlecht mit gleichgeschlechtlichen Hunden. Auf einer Fährte hört er den Rückruf nicht mehr.",
        "Si se aburre, excava, mordisquea y vacía las papeleras. Conserva un fuerte instinto de caza hacia gatos y animales pequeños, y algunos machos llevan mal a los perros del mismo sexo. Cuando sigue un rastro, deja de oír la llamada.",
        "Dysplasie de la hanche, hypothyroïdie, dermatite atopique, alopécie saisonnière des flancs, tumeurs de la peau et cancers, dilatation-torsion de l'estomac.",
        "Hip dysplasia, hypothyroidism, atopic dermatitis, seasonal flank alopecia, skin tumors and cancers, gastric dilatation-volvulus.",
        "Hüftdysplasie, Schilddrüsenunterfunktion, atopische Dermatitis, saisonale Flankenalopezie, Hauttumoren und Krebs, Magendrehung.",
        "Displasia de cadera, hipotiroidismo, dermatitis atópica, alopecia estacional de los flancos, tumores de piel y cánceres, dilatación-torsión gástrica.",
        "11 à 13 ans", "11 to 13 years", "11 bis 13 Jahre", "de 11 a 13 años"),

    "cairn-terrier" to listOf(
        "Il creuse, aboie facilement et chasse tout ce qui court. Il ne mesure pas sa taille et peut provoquer des chiens bien plus grands que lui, surtout s'il est porté dans les bras.",
        "He digs, barks easily and chases anything that runs. He doesn't realize how small he is and may provoke much bigger dogs, especially when carried in your arms.",
        "Er gräbt, bellt leicht und jagt alles, was rennt. Er unterschätzt seine Größe und kann viel größere Hunde provozieren, vor allem wenn er auf dem Arm getragen wird.",
        "Excava, ladra con facilidad y persigue todo lo que corre. No es consciente de su tamaño y puede provocar a perros mucho más grandes, sobre todo si se le lleva en brazos.",
        "Luxation de la rotule, shunt porto-systémique, glaucome pigmentaire, cataracte, dermatite atopique, leucodystrophie (maladie de Krabbe).",
        "Luxating kneecap, portosystemic shunt, pigmentary glaucoma, cataracts, atopic dermatitis, leukodystrophy (Krabbe disease).",
        "Patellaluxation, portosystemischer Shunt, Pigmentglaukom, Katarakt, atopische Dermatitis, Leukodystrophie (Krabbe-Krankheit).",
        "Luxación de rótula, shunt portosistémico, glaucoma pigmentario, cataratas, dermatitis atópica, leucodistrofia (enfermedad de Krabbe).",
        "13 à 15 ans", "13 to 15 years", "13 bis 15 Jahre", "de 13 a 15 años"),

    "fox-terrier" to listOf(
        "Concentré d'énergie, il ne tient pas en place, aboie beaucoup et poursuit chats, rongeurs et vélos. Intrépide, il peut provoquer les autres chiens. Il est sujet au syndrome HSHA.",
        "A bundle of energy, he can't keep still, barks a lot and chases cats, rodents and bikes. Fearless, he may provoke other dogs. He is prone to hypersensitivity-hyperactivity syndrome (HSHA).",
        "Als Energiebündel kommt er nicht zur Ruhe, bellt viel und jagt Katzen, Nagetiere und Fahrräder. Furchtlos, kann er andere Hunde provozieren. Er neigt zum Hypersensibilitäts-Hyperaktivitäts-Syndrom (HSHA).",
        "Concentrado de energía, no para quieto, ladra mucho y persigue gatos, roedores y bicicletas. Intrépido, puede provocar a otros perros. Es propenso al síndrome de hipersensibilidad-hiperactividad (HSHA).",
        "Luxation primaire du cristallin, luxation de la rotule, maladie de Legg-Calvé-Perthes, dermatite atopique, ataxie héréditaire, épilepsie.",
        "Primary lens luxation, luxating kneecap, Legg-Calvé-Perthes disease, atopic dermatitis, hereditary ataxia, epilepsy.",
        "Primäre Linsenluxation, Patellaluxation, Legg-Calvé-Perthes-Krankheit, atopische Dermatitis, erbliche Ataxie, Epilepsie.",
        "Luxación primaria del cristalino, luxación de rótula, enfermedad de Legg-Calvé-Perthes, dermatitis atópica, ataxia hereditaria, epilepsia.",
        "13 à 15 ans", "13 to 15 years", "13 bis 15 Jahre", "de 13 a 15 años"),

    "west-highland-white-terrier" to listOf(
        "Vigilant, il aboie facilement et peut défendre sa gamelle, ses jouets ou sa place. Il accepte parfois mal les manipulations et les soins. Son instinct de chasse le pousse à poursuivre et à fuguer, et il peut se montrer tendu avec les autres chiens.",
        "Alert, he barks easily and may guard his bowl, toys or spot. He sometimes dislikes being handled or groomed. His hunting instinct pushes him to chase and run off, and he can be tense with other dogs.",
        "Wachsam, bellt er leicht und kann Napf, Spielzeug oder Platz verteidigen. Anfassen und Pflege mag er manchmal nicht. Sein Jagdtrieb lässt ihn hinterherjagen und ausbüxen, und mit anderen Hunden kann er angespannt sein.",
        "Vigilante, ladra con facilidad y puede defender su comida, sus juguetes o su sitio. A veces acepta mal que lo manipulen o lo cuiden. Su instinto de caza lo lleva a perseguir y escaparse, y puede mostrarse tenso con otros perros.",
        "Dermatite atopique (très fréquente), maladie de Legg-Calvé-Perthes, luxation de la rotule, ostéopathie cranio-mandibulaire, fibrose pulmonaire, kératoconjonctivite sèche. Les démangeaisons peuvent le rendre irritable.",
        "Atopic dermatitis (very common), Legg-Calvé-Perthes disease, luxating kneecap, craniomandibular osteopathy, pulmonary fibrosis, dry eye. Itching can make him irritable.",
        "Atopische Dermatitis (sehr häufig), Legg-Calvé-Perthes-Krankheit, Patellaluxation, kraniomandibuläre Osteopathie, Lungenfibrose, Keratoconjunctivitis sicca. Juckreiz kann ihn reizbar machen.",
        "Dermatitis atópica (muy frecuente), enfermedad de Legg-Calvé-Perthes, luxación de rótula, osteopatía craneomandibular, fibrosis pulmonar, queratoconjuntivitis seca. El picor puede volverlo irritable.",
        "13 à 15 ans", "13 to 15 years", "13 bis 15 Jahre", "de 13 a 15 años"),

    "dogue-allemand" to listOf(
        "Très attaché aux siens, il vit souvent mal la solitude. Certains sont craintifs face aux nouveautés, et il peut protéger la maison. Sa taille lui permet de se servir sur la table et rend toute réaction impressionnante.",
        "Very attached to his people, he often copes badly with being alone. Some are fearful of new things, and he may guard the house. His size lets him help himself from the table and makes any reaction impressive.",
        "Sehr an seinen Menschen hängend, verkraftet er das Alleinsein oft schlecht. Manche sind ängstlich bei Neuem, und er kann das Haus beschützen. Durch seine Größe bedient er sich am Tisch, und jede Reaktion wirkt beeindruckend.",
        "Muy apegado a los suyos, a menudo lleva mal la soledad. Algunos son temerosos ante las novedades, y puede proteger la casa. Su tamaño le permite servirse de la mesa y hace impresionante cualquier reacción.",
        "Dilatation-torsion de l'estomac (urgence fréquente), cardiomyopathie dilatée, dysplasie de la hanche, syndrome de Wobbler, troubles de croissance, ostéosarcome, hypothyroïdie.",
        "Gastric dilatation-volvulus (a common emergency), dilated cardiomyopathy, hip dysplasia, Wobbler syndrome, growth problems, osteosarcoma, hypothyroidism.",
        "Magendrehung (häufiger Notfall), dilatative Kardiomyopathie, Hüftdysplasie, Wobbler-Syndrom, Wachstumsstörungen, Osteosarkom, Schilddrüsenunterfunktion.",
        "Dilatación-torsión gástrica (urgencia frecuente), miocardiopatía dilatada, displasia de cadera, síndrome de Wobbler, problemas de crecimiento, osteosarcoma, hipotiroidismo.",
        "7 à 10 ans", "7 to 10 years", "7 bis 10 Jahre", "de 7 a 10 años"),

    "mastiff" to listOf(
        "Protecteur, il peut bloquer l'accès à la maison ou se montrer menaçant avec les inconnus, surtout s'il a été peu socialisé. À 80 kg, la traction en laisse devient dangereuse, et certains gardent leur gamelle ou leur couchage.",
        "Protective, he may block access to the house or act threateningly toward strangers, especially if poorly socialized. At 80 kg, pulling on the lead becomes dangerous, and some guard their bowl or bed.",
        "Beschützend, kann er den Zugang zum Haus versperren oder Fremden gegenüber drohen, vor allem wenn er wenig sozialisiert wurde. Mit 80 kg wird Ziehen an der Leine gefährlich, und manche verteidigen Napf oder Liegeplatz.",
        "Protector, puede bloquear el acceso a la casa o mostrarse amenazante con los desconocidos, sobre todo si está poco socializado. Con 80 kg, tirar de la correa se vuelve peligroso, y algunos defienden su comida o su cama.",
        "Dilatation-torsion de l'estomac, dysplasie de la hanche et du coude, rupture du ligament croisé, cardiomyopathie dilatée, entropion et ectropion, atrophie progressive de la rétine, ostéosarcome, cystinurie.",
        "Gastric dilatation-volvulus, hip and elbow dysplasia, cruciate ligament rupture, dilated cardiomyopathy, entropion and ectropion, progressive retinal atrophy, osteosarcoma, cystinuria.",
        "Magendrehung, Hüft- und Ellenbogendysplasie, Kreuzbandriss, dilatative Kardiomyopathie, Entropium und Ektropium, progressive Retinaatrophie, Osteosarkom, Zystinurie.",
        "Dilatación-torsión gástrica, displasia de cadera y de codo, rotura del ligamento cruzado, miocardiopatía dilatada, entropión y ectropión, atrofia progresiva de retina, osteosarcoma, cistinuria.",
        "8 à 10 ans", "8 to 10 years", "8 bis 10 Jahre", "de 8 a 10 años"),

    "shar-pei" to listOf(
        "Gardien réservé, il peut protéger son territoire et se montrer tendu avec les autres chiens. Ses plis réduisent sa vision : il peut sursauter ou réagir s'il est approché par surprise. Les soins sont parfois mal acceptés.",
        "A reserved guardian, he may protect his territory and be tense with other dogs. His skin folds limit his vision: he may startle or react if approached by surprise. Care is sometimes poorly accepted.",
        "Als zurückhaltender Wächter kann er sein Revier verteidigen und mit anderen Hunden angespannt sein. Seine Falten schränken die Sicht ein: Er kann erschrecken oder reagieren, wenn man sich ihm überraschend nähert. Pflege nimmt er manchmal schlecht an.",
        "Guardián reservado, puede proteger su territorio y mostrarse tenso con otros perros. Sus pliegues reducen su visión: puede sobresaltarse o reaccionar si se le acerca por sorpresa. A veces acepta mal los cuidados.",
        "Entropion, fièvre familiale du shar pei, amylose, dermatite atopique, infections des plis, démodécie, otites, hypothyroïdie, dysplasie. La douleur peut le rendre irritable.",
        "Entropion, familial Shar Pei fever, amyloidosis, atopic dermatitis, skin fold infections, demodicosis, ear infections, hypothyroidism, dysplasia. Pain can make him irritable.",
        "Entropium, familiäres Shar-Pei-Fieber, Amyloidose, atopische Dermatitis, Faltenentzündungen, Demodikose, Ohrentzündungen, Schilddrüsenunterfunktion, Dysplasie. Schmerzen können ihn reizbar machen.",
        "Entropión, fiebre familiar del shar pei, amiloidosis, dermatitis atópica, infecciones de los pliegues, demodicosis, otitis, hipotiroidismo, displasia. El dolor puede volverlo irritable.",
        "9 à 11 ans", "9 to 11 years", "9 bis 11 Jahre", "de 9 a 11 años"),

    "basenji" to listOf(
        "Chasseur dans l'âme, il poursuit tout ce qui court et fugue facilement. S'il s'ennuie, il détruit. Il n'aboie presque pas mais peut se montrer tendu avec les autres chiens.",
        "A hunter at heart, he chases anything that runs and easily runs off. If bored, he destroys things. He hardly barks but can be tense with other dogs.",
        "Ein Jäger durch und durch, jagt er alles, was rennt, und büxt leicht aus. Langweilt er sich, zerstört er. Er bellt kaum, kann aber mit anderen Hunden angespannt sein.",
        "Cazador por naturaleza, persigue todo lo que corre y se escapa con facilidad. Si se aburre, destroza. Casi no ladra, pero puede mostrarse tenso con otros perros.",
        "Syndrome de Fanconi (reins), atrophie progressive de la rétine, persistance de la membrane pupillaire, déficit en pyruvate kinase, maladie inflammatoire de l'intestin, hypothyroïdie.",
        "Fanconi syndrome (kidneys), progressive retinal atrophy, persistent pupillary membrane, pyruvate kinase deficiency, inflammatory bowel disease, hypothyroidism.",
        "Fanconi-Syndrom (Nieren), progressive Retinaatrophie, persistierende Pupillarmembran, Pyruvatkinase-Mangel, chronisch-entzündliche Darmerkrankung, Schilddrüsenunterfunktion.",
        "Síndrome de Fanconi (riñones), atrofia progresiva de retina, persistencia de la membrana pupilar, déficit de piruvato quinasa, enfermedad inflamatoria intestinal, hipotiroidismo.",
        "12 à 16 ans", "12 to 16 years", "12 bis 16 Jahre", "de 12 a 16 años"),

    "chow-chow" to listOf(
        "Très protecteur envers son territoire et les siens, il se méfie des inconnus. Il accepte mal d'être manipulé et, sa vision étant réduite, peut réagir s'il est surpris. Il peut se montrer tendu avec les autres chiens.",
        "Very protective of his territory and his people, he is wary of strangers. He dislikes being handled and, with limited vision, may react if surprised. He can be tense with other dogs.",
        "Sehr beschützend gegenüber seinem Revier und seinen Menschen, misstraut er Fremden. Anfassen mag er nicht, und da seine Sicht eingeschränkt ist, kann er reagieren, wenn er überrascht wird. Mit anderen Hunden kann er angespannt sein.",
        "Muy protector con su territorio y los suyos, desconfía de los desconocidos. Acepta mal que lo manipulen y, con la visión reducida, puede reaccionar si lo sorprenden. Puede mostrarse tenso con otros perros.",
        "Entropion, dysplasie de la hanche et du coude, luxation de la rotule, rupture du ligament croisé, dermatite atopique, pemphigus, hypothyroïdie, grande sensibilité à la chaleur.",
        "Entropion, hip and elbow dysplasia, luxating kneecap, cruciate ligament rupture, atopic dermatitis, pemphigus, hypothyroidism, high sensitivity to heat.",
        "Entropium, Hüft- und Ellenbogendysplasie, Patellaluxation, Kreuzbandriss, atopische Dermatitis, Pemphigus, Schilddrüsenunterfunktion, große Hitzeempfindlichkeit.",
        "Entropión, displasia de cadera y de codo, luxación de rótula, rotura del ligamento cruzado, dermatitis atópica, pénfigo, hipotiroidismo, gran sensibilidad al calor.",
        "9 à 12 ans", "9 to 12 years", "9 bis 12 Jahre", "de 9 a 12 años"),

    "chien-du-groenland" to listOf(
        "Chien de traîneau très indépendant, il a un fort instinct de chasse et fugue facilement. Seul ou sous-dépensé, il détruit et hurle. Il peut être tendu avec les autres chiens, surtout autour de la nourriture.",
        "A very independent sled dog, he has a strong hunting instinct and easily runs off. Alone or under-exercised, he destroys things and howls. He can be tense with other dogs, especially around food.",
        "Als sehr unabhängiger Schlittenhund hat er einen starken Jagdtrieb und büxt leicht aus. Allein oder unausgelastet zerstört und heult er. Mit anderen Hunden kann er angespannt sein, vor allem ums Futter.",
        "Perro de trineo muy independiente, tiene un fuerte instinto de caza y se escapa con facilidad. Solo o poco desgastado, destroza y aúlla. Puede mostrarse tenso con otros perros, sobre todo con la comida.",
        "Grande sensibilité à la chaleur, dysplasie de la hanche, dilatation-torsion de l'estomac, dermatose liée au zinc.",
        "High sensitivity to heat, hip dysplasia, gastric dilatation-volvulus, zinc-responsive dermatosis.",
        "Große Hitzeempfindlichkeit, Hüftdysplasie, Magendrehung, zinkreaktive Dermatose.",
        "Gran sensibilidad al calor, displasia de cadera, dilatación-torsión gástrica, dermatosis que responde al zinc.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "malamute-d-alaska" to listOf(
        "Très fort et indépendant, il fugue, creuse et poursuit les petits animaux. Il peut défendre sa nourriture et se montrer tendu avec les autres chiens. Seul ou sous-dépensé, il détruit et hurle.",
        "Very strong and independent, he runs off, digs and chases small animals. He may guard his food and be tense with other dogs. Alone or under-exercised, he destroys things and howls.",
        "Sehr kräftig und unabhängig, büxt er aus, gräbt und jagt Kleintiere. Er kann sein Futter verteidigen und mit anderen Hunden angespannt sein. Allein oder unausgelastet zerstört und heult er.",
        "Muy fuerte e independiente, se escapa, excava y persigue a los animales pequeños. Puede defender su comida y mostrarse tenso con otros perros. Solo o poco desgastado, destroza y aúlla.",
        "Dysplasie de la hanche, chondrodysplasie, polyneuropathie, héméralopie, cataracte, dermatose liée au zinc, hypothyroïdie, dilatation-torsion de l'estomac.",
        "Hip dysplasia, chondrodysplasia, polyneuropathy, day blindness, cataracts, zinc-responsive dermatosis, hypothyroidism, gastric dilatation-volvulus.",
        "Hüftdysplasie, Chondrodysplasie, Polyneuropathie, Tagblindheit, Katarakt, zinkreaktive Dermatose, Schilddrüsenunterfunktion, Magendrehung.",
        "Displasia de cadera, condrodisplasia, polineuropatía, ceguera diurna, cataratas, dermatosis que responde al zinc, hipotiroidismo, dilatación-torsión gástrica.",
        "10 à 13 ans", "10 to 13 years", "10 bis 13 Jahre", "de 10 a 13 años"),

    "samoyede" to listOf(
        "Très bavard, il aboie et vocalise beaucoup. Très sociable, il vit mal la solitude et saute volontiers sur les gens. Il peut fuguer et poursuivre ce qui bouge.",
        "Very talkative, he barks and vocalizes a lot. Very sociable, he copes badly with being alone and readily jumps on people. He may run off and chase moving things.",
        "Sehr gesprächig, bellt und vokalisiert er viel. Sehr gesellig, verkraftet er das Alleinsein schlecht und springt gern Menschen an. Er kann ausbüxen und Bewegtem hinterherjagen.",
        "Muy hablador, ladra y vocaliza mucho. Muy sociable, lleva mal la soledad y salta con gusto sobre la gente. Puede escaparse y perseguir lo que se mueve.",
        "Néphropathie héréditaire, diabète, hypothyroïdie, atrophie progressive de la rétine, glaucome, cataracte, dysplasie de la hanche, sténoses cardiaques.",
        "Hereditary nephropathy, diabetes, hypothyroidism, progressive retinal atrophy, glaucoma, cataracts, hip dysplasia, heart valve stenosis.",
        "Erbliche Nephropathie, Diabetes, Schilddrüsenunterfunktion, progressive Retinaatrophie, Glaukom, Katarakt, Hüftdysplasie, Herzklappenstenosen.",
        "Nefropatía hereditaria, diabetes, hipotiroidismo, atrofia progresiva de retina, glaucoma, cataratas, displasia de cadera, estenosis cardíacas.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "spitz-allemand" to listOf(
        "Vigilant, il aboie beaucoup et se méfie des inconnus. Très attaché aux siens, il supporte mal la solitude. Les petits formats peuvent jouer les petits chefs avec les autres chiens, surtout portés dans les bras.",
        "Alert, he barks a lot and is wary of strangers. Very attached to his people, he copes badly with being alone. The smaller sizes may act bossy with other dogs, especially when carried.",
        "Wachsam, bellt er viel und misstraut Fremden. Sehr an seinen Menschen hängend, verkraftet er das Alleinsein schlecht. Die kleineren Größen können sich anderen Hunden gegenüber als kleiner Chef aufspielen, vor allem auf dem Arm.",
        "Vigilante, ladra mucho y desconfía de los desconocidos. Muy apegado a los suyos, lleva mal la soledad. Los tamaños pequeños pueden hacerse los jefes con otros perros, sobre todo en brazos.",
        "Luxation de la rotule, alopécie X (perte de poils), atrophie progressive de la rétine, épilepsie, tartre.",
        "Luxating kneecap, alopecia X (hair loss), progressive retinal atrophy, epilepsy, tartar.",
        "Patellaluxation, Alopezie X (Haarausfall), progressive Retinaatrophie, Epilepsie, Zahnstein.",
        "Luxación de rótula, alopecia X (pérdida de pelo), atrofia progresiva de retina, epilepsia, sarro.",
        "13 à 15 ans", "13 to 15 years", "13 bis 15 Jahre", "de 13 a 15 años"),

    "levrier-afghan" to listOf(
        "Chasseur à vue, il part dès qu'il voit bouger et son rappel est fragile. Fier et sensible, il accepte mal les manipulations et la brusquerie, et supporte mal la solitude.",
        "A sighthound, he takes off as soon as he sees movement and his recall is fragile. Proud and sensitive, he dislikes handling and roughness, and copes badly with being alone.",
        "Als Sichtjäger startet er, sobald er Bewegung sieht, und sein Rückruf ist unsicher. Stolz und sensibel, mag er weder Anfassen noch Grobheit und verkraftet das Alleinsein schlecht.",
        "Cazador de vista, sale corriendo en cuanto ve algo moverse y su llamada es frágil. Orgulloso y sensible, acepta mal la manipulación y la brusquedad, y lleva mal la soledad.",
        "Sensibilité aux anesthésiques, hypothyroïdie, cataracte, dysplasie de la hanche, chylothorax.",
        "Sensitivity to anesthetics, hypothyroidism, cataracts, hip dysplasia, chylothorax.",
        "Empfindlichkeit gegenüber Narkosemitteln, Schilddrüsenunterfunktion, Katarakt, Hüftdysplasie, Chylothorax.",
        "Sensibilidad a los anestésicos, hipotiroidismo, cataratas, displasia de cadera, quilotórax.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "barzoi" to listOf(
        "Chasseur à vue, il poursuit tout ce qui court et son rappel est fragile. Sensible et digne, il supporte mal la brusquerie et les manipulations insistantes.",
        "A sighthound, he chases anything that runs and his recall is fragile. Sensitive and dignified, he dislikes roughness and persistent handling.",
        "Als Sichtjäger jagt er alles, was rennt, und sein Rückruf ist unsicher. Sensibel und würdevoll, mag er keine Grobheit und kein aufdringliches Anfassen.",
        "Cazador de vista, persigue todo lo que corre y su llamada es frágil. Sensible y digno, lleva mal la brusquedad y la manipulación insistente.",
        "Dilatation-torsion de l'estomac, cardiomyopathie dilatée et troubles du rythme, ostéosarcome, sensibilité aux anesthésiques, hypothyroïdie.",
        "Gastric dilatation-volvulus, dilated cardiomyopathy and arrhythmias, osteosarcoma, sensitivity to anesthetics, hypothyroidism.",
        "Magendrehung, dilatative Kardiomyopathie und Herzrhythmusstörungen, Osteosarkom, Empfindlichkeit gegenüber Narkosemitteln, Schilddrüsenunterfunktion.",
        "Dilatación-torsión gástrica, miocardiopatía dilatada y arritmias, osteosarcoma, sensibilidad a los anestésicos, hipotiroidismo.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "galgo-espagnol" to listOf(
        "Souvent adopté après une vie difficile, il peut être craintif et sursauter s'il est surpris, notamment pendant son sommeil. Chasseur à vue, il poursuit les petits animaux, et beaucoup vivent mal la solitude au début.",
        "Often adopted after a hard life, he may be fearful and startle if surprised, especially while asleep. A sighthound, he chases small animals, and many cope badly with being alone at first.",
        "Oft nach einem schweren Leben adoptiert, kann er ängstlich sein und erschrecken, wenn er überrascht wird, vor allem im Schlaf. Als Sichtjäger jagt er Kleintiere, und viele verkraften das Alleinsein anfangs schlecht.",
        "A menudo adoptado tras una vida difícil, puede ser temeroso y sobresaltarse si lo sorprenden, sobre todo mientras duerme. Cazador de vista, persigue a los animales pequeños, y muchos llevan mal la soledad al principio.",
        "Leishmaniose, piroplasmose, ehrlichiose, filariose (souvent liées à son origine), sensibilité aux anesthésiques, plaies de la peau, tartre.",
        "Leishmaniasis, babesiosis, ehrlichiosis, heartworm (often linked to his origin), sensitivity to anesthetics, skin wounds, tartar.",
        "Leishmaniose, Babesiose, Ehrlichiose, Herzwurm (oft herkunftsbedingt), Empfindlichkeit gegenüber Narkosemitteln, Hautverletzungen, Zahnstein.",
        "Leishmaniosis, babesiosis, ehrlichiosis, filariosis (a menudo ligadas a su origen), sensibilidad a los anestésicos, heridas en la piel, sarro.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "greyhound" to listOf(
        "Ancien coureur souvent, il poursuit tout ce qui court. Il peut sursauter ou grogner s'il est réveillé brusquement, et découvrir la vie en maison peut l'inquiéter. Certains vivent mal la solitude.",
        "Often a former racer, he chases anything that runs. He may startle or growl if woken abruptly, and discovering home life can worry him. Some cope badly with being alone.",
        "Oft ein ehemaliger Rennhund, jagt er alles, was rennt. Er kann erschrecken oder knurren, wenn er abrupt geweckt wird, und das Leben im Haus kann ihn verunsichern. Manche verkraften das Alleinsein schlecht.",
        "A menudo antiguo corredor, persigue todo lo que corre. Puede sobresaltarse o gruñir si lo despiertan de golpe, y descubrir la vida en casa puede inquietarlo. Algunos llevan mal la soledad.",
        "Sensibilité aux anesthésiques et saignements, ostéosarcome, cors aux coussinets, tartre. Ses analyses sanguines diffèrent de celles des autres chiens.",
        "Sensitivity to anesthetics and bleeding, osteosarcoma, corns on the pads, tartar. His blood test values differ from other dogs'.",
        "Empfindlichkeit gegenüber Narkosemitteln und Blutungen, Osteosarkom, Hühneraugen an den Ballen, Zahnstein. Seine Blutwerte unterscheiden sich von denen anderer Hunde.",
        "Sensibilidad a los anestésicos y hemorragias, osteosarcoma, callos en las almohadillas, sarro. Sus análisis de sangre difieren de los de otros perros.",
        "10 à 14 ans", "10 to 14 years", "10 bis 14 Jahre", "de 10 a 14 años"),

    "levrier-irlandais" to listOf(
        "Doux géant, il garde l'instinct de chasse des lévriers. Très sensible, il vit mal la brusquerie et la solitude. Jeune, sa taille et sa maladresse peuvent bousculer sans le vouloir.",
        "A gentle giant, he keeps the sighthound's hunting instinct. Very sensitive, he copes badly with roughness and being alone. When young, his size and clumsiness can knock people over unintentionally.",
        "Ein sanfter Riese, der den Jagdtrieb der Windhunde behält. Sehr sensibel, verkraftet er Grobheit und Alleinsein schlecht. Jung kann er mit seiner Größe und Tollpatschigkeit unabsichtlich umrempeln.",
        "Gigante dulce, conserva el instinto de caza de los lebreles. Muy sensible, lleva mal la brusquedad y la soledad. De joven, su tamaño y su torpeza pueden atropellar sin querer.",
        "Cardiomyopathie dilatée, fibrillation auriculaire, ostéosarcome, dilatation-torsion de l'estomac, shunt hépatique, pneumonies.",
        "Dilated cardiomyopathy, atrial fibrillation, osteosarcoma, gastric dilatation-volvulus, liver shunt, pneumonia.",
        "Dilatative Kardiomyopathie, Vorhofflimmern, Osteosarkom, Magendrehung, Lebershunt, Lungenentzündungen.",
        "Miocardiopatía dilatada, fibrilación auricular, osteosarcoma, dilatación-torsión gástrica, shunt hepático, neumonías.",
        "7 à 9 ans", "7 to 9 years", "7 bis 9 Jahre", "de 7 a 9 años"),

    "levrier-italien" to listOf(
        "La propreté est souvent longue à obtenir, surtout quand il fait froid. Très attaché, il supporte mal la solitude et peut être craintif. Il poursuit les petits animaux et peut jouer les petits chefs avec les autres chiens.",
        "House-training often takes a long time, especially when it's cold. Very attached, he copes badly with being alone and may be fearful. He chases small animals and may act bossy with other dogs.",
        "Die Stubenreinheit dauert oft lange, vor allem bei Kälte. Sehr anhänglich, verkraftet er das Alleinsein schlecht und kann ängstlich sein. Er jagt Kleintiere und kann sich anderen Hunden gegenüber als kleiner Chef aufspielen.",
        "Aprender a hacer sus necesidades fuera suele llevar tiempo, sobre todo cuando hace frío. Muy apegado, lleva mal la soledad y puede ser temeroso. Persigue a los animales pequeños y puede hacerse el jefe con otros perros.",
        "Fractures des pattes, problèmes dentaires, atrophie progressive de la rétine, luxation de la rotule, maladie de Legg-Calvé-Perthes, épilepsie, sensibilité aux anesthésiques.",
        "Leg fractures, dental problems, progressive retinal atrophy, luxating kneecap, Legg-Calvé-Perthes disease, epilepsy, sensitivity to anesthetics.",
        "Beinbrüche, Zahnprobleme, progressive Retinaatrophie, Patellaluxation, Legg-Calvé-Perthes-Krankheit, Epilepsie, Empfindlichkeit gegenüber Narkosemitteln.",
        "Fracturas de las patas, problemas dentales, atrofia progresiva de retina, luxación de rótula, enfermedad de Legg-Calvé-Perthes, epilepsia, sensibilidad a los anestésicos.",
        "13 à 15 ans", "13 to 15 years", "13 bis 15 Jahre", "de 13 a 15 años"),

    "saluki" to listOf(
        "Chasseur à vue, il poursuit tout ce qui court, fugue facilement et son rappel est fragile. Sensible et réservé, il accepte mal les manipulations et la brusquerie.",
        "A sighthound, he chases anything that runs, easily runs off and his recall is fragile. Sensitive and reserved, he dislikes handling and roughness.",
        "Als Sichtjäger jagt er alles, was rennt, büxt leicht aus, und sein Rückruf ist unsicher. Sensibel und zurückhaltend, mag er weder Anfassen noch Grobheit.",
        "Cazador de vista, persigue todo lo que corre, se escapa con facilidad y su llamada es frágil. Sensible y reservado, acepta mal la manipulación y la brusquedad.",
        "Cardiomyopathie dilatée et souffles cardiaques, hémangiosarcome, hypothyroïdie, sensibilité aux anesthésiques.",
        "Dilated cardiomyopathy and heart murmurs, hemangiosarcoma, hypothyroidism, sensitivity to anesthetics.",
        "Dilatative Kardiomyopathie und Herzgeräusche, Hämangiosarkom, Schilddrüsenunterfunktion, Empfindlichkeit gegenüber Narkosemitteln.",
        "Miocardiopatía dilatada y soplos cardíacos, hemangiosarcoma, hipotiroidismo, sensibilidad a los anestésicos.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "whippet" to listOf(
        "Chasseur à vue, il poursuit tout ce qui court et son rappel est fragile. Sensible, il peut être craintif, et très attaché, il vit souvent mal la solitude.",
        "A sighthound, he chases anything that runs and his recall is fragile. Sensitive, he may be fearful, and very attached, he often copes badly with being alone.",
        "Als Sichtjäger jagt er alles, was rennt, und sein Rückruf ist unsicher. Sensibel, kann er ängstlich sein, und sehr anhänglich verkraftet er das Alleinsein oft schlecht.",
        "Cazador de vista, persigue todo lo que corre y su llamada es frágil. Sensible, puede ser temeroso, y muy apegado, a menudo lleva mal la soledad.",
        "Sensibilité aux anesthésiques, plaies de la peau, maladie de la valve mitrale, atrophie progressive de la rétine.",
        "Sensitivity to anesthetics, skin wounds, mitral valve disease, progressive retinal atrophy.",
        "Empfindlichkeit gegenüber Narkosemitteln, Hautverletzungen, Mitralklappenerkrankung, progressive Retinaatrophie.",
        "Sensibilidad a los anestésicos, heridas en la piel, enfermedad de la válvula mitral, atrofia progresiva de retina.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "lhassa-apso" to listOf(
        "Ancienne sentinelle, il aboie à chaque bruit et se méfie des inconnus. Mal habitué, il peut grogner ou pincer pendant le brossage et les soins, et défendre sa gamelle ou sa place.",
        "A former sentinel, he barks at every noise and is wary of strangers. If not used to it, he may growl or nip during brushing and care, and guard his bowl or spot.",
        "Als einstiger Wächter bellt er bei jedem Geräusch und misstraut Fremden. Nicht daran gewöhnt, kann er beim Bürsten und bei der Pflege knurren oder zwicken und Napf oder Platz verteidigen.",
        "Antiguo centinela, ladra a cada ruido y desconfía de los desconocidos. Si no está acostumbrado, puede gruñir o pellizcar durante el cepillado y los cuidados, y defender su comida o su sitio.",
        "Kératoconjonctivite sèche, procidence de la glande de la troisième paupière, atrophie progressive de la rétine, luxation de la rotule, dysplasie rénale, hernie discale.",
        "Dry eye, prolapsed third eyelid gland (cherry eye), progressive retinal atrophy, luxating kneecap, renal dysplasia, slipped disc.",
        "Keratoconjunctivitis sicca, Vorfall der Nickhautdrüse (Cherry Eye), progressive Retinaatrophie, Patellaluxation, Nierendysplasie, Bandscheibenvorfall.",
        "Queratoconjuntivitis seca, prolapso de la glándula del tercer párpado (ojo de cereza), atrofia progresiva de retina, luxación de rótula, displasia renal, hernia discal.",
        "13 à 16 ans", "13 to 16 years", "13 bis 16 Jahre", "de 13 a 16 años"),

    "pekinois" to listOf(
        "Indépendant et fier, il peut grogner ou mordre quand on le prend, le brosse ou le soigne. Il défend volontiers ses affaires ou sa personne préférée, se méfie des visiteurs, et sa propreté est parfois longue à obtenir.",
        "Independent and proud, he may growl or bite when picked up, brushed or cared for. He readily guards his things or his favorite person, is wary of visitors, and house-training can take a long time.",
        "Unabhängig und stolz, kann er knurren oder beißen, wenn man ihn hochnimmt, bürstet oder pflegt. Er verteidigt gern seine Sachen oder seinen Lieblingsmenschen, misstraut Besuchern, und die Stubenreinheit kann lange dauern.",
        "Independiente y orgulloso, puede gruñir o morder cuando se le coge, se le cepilla o se le cuida. Defiende con gusto sus cosas o a su persona preferida, desconfía de las visitas, y aprender a hacer sus necesidades fuera puede llevar tiempo.",
        "Syndrome obstructif des races brachycéphales, ulcères de la cornée, proptose de l'œil, hernie discale, luxation de la rotule, infections des plis du visage. La gêne respiratoire peut le rendre irritable.",
        "Brachycephalic obstructive airway syndrome, corneal ulcers, eye proptosis, slipped disc, luxating kneecap, facial fold infections. Breathing difficulty can make him irritable.",
        "Brachyzephales obstruktives Atemwegssyndrom, Hornhautgeschwüre, Proptosis des Auges, Bandscheibenvorfall, Patellaluxation, Entzündungen der Gesichtsfalten. Atemnot kann ihn reizbar machen.",
        "Síndrome obstructivo de las razas braquicéfalas, úlceras de córnea, proptosis del ojo, hernia discal, luxación de rótula, infecciones de los pliegues de la cara. La dificultad respiratoria puede volverlo irritable.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "basset-hound" to listOf(
        "Seul, il peut hurler longtemps. Guidé par son nez, il oublie le rappel dès qu'il sent une piste et fugue facilement. Très gourmand, il vole la nourriture, et sa propreté est parfois longue à acquérir.",
        "Left alone, he may howl for a long time. Led by his nose, he forgets the recall as soon as he picks up a scent and easily runs off. Very greedy, he steals food, and house-training can take a long time.",
        "Allein kann er lange heulen. Von seiner Nase geleitet, vergisst er den Rückruf, sobald er eine Fährte wittert, und büxt leicht aus. Sehr verfressen, stiehlt er Futter, und die Stubenreinheit kann lange dauern.",
        "Solo, puede aullar mucho tiempo. Guiado por su nariz, olvida la llamada en cuanto huele un rastro y se escapa con facilidad. Muy glotón, roba comida, y aprender a hacer sus necesidades fuera puede llevar tiempo.",
        "Otites, ectropion et entropion, glaucome, hernie discale, dilatation-torsion de l'estomac, obésité. Le mal de dos peut le rendre grognon quand on le soulève.",
        "Ear infections, ectropion and entropion, glaucoma, slipped disc, gastric dilatation-volvulus, obesity. Back pain can make him grumpy when lifted.",
        "Ohrentzündungen, Ektropium und Entropium, Glaukom, Bandscheibenvorfall, Magendrehung, Übergewicht. Rückenschmerzen können ihn beim Hochheben brummig machen.",
        "Otitis, ectropión y entropión, glaucoma, hernia discal, dilatación-torsión gástrica, obesidad. El dolor de espalda puede volverlo gruñón cuando se le levanta.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "braque-de-weimar" to listOf(
        "Surnommé le « chien fantôme », il colle à son humain et vit très mal la solitude. Sans assez d'activité, il devient agité. Il chasse les petits animaux et vole sur la table. Il est sujet au syndrome HSHA.",
        "Nicknamed the \"grey ghost\", he sticks to his human and copes very badly with being alone. Without enough activity he becomes restless. He chases small animals and steals from the table. He is prone to hypersensitivity-hyperactivity syndrome (HSHA).",
        "Man nennt ihn den „grauen Geist“: Er klebt an seinem Menschen und verkraftet das Alleinsein sehr schlecht. Ohne genug Beschäftigung wird er unruhig. Er jagt Kleintiere und stiehlt vom Tisch. Er neigt zum Hypersensibilitäts-Hyperaktivitäts-Syndrom (HSHA).",
        "Apodado el «fantasma gris», está pegado a su persona y lleva muy mal la soledad. Sin suficiente actividad se agita. Persigue a los animales pequeños y roba de la mesa. Es propenso al síndrome de hipersensibilidad-hiperactividad (HSHA).",
        "Dilatation-torsion de l'estomac, dysplasie de la hanche, ostéodystrophie hypertrophique, entropion, distichiasis, maladie de von Willebrand, troubles immunitaires, hypothyroïdie.",
        "Gastric dilatation-volvulus, hip dysplasia, hypertrophic osteodystrophy, entropion, distichiasis, von Willebrand disease, immune disorders, hypothyroidism.",
        "Magendrehung, Hüftdysplasie, hypertrophe Osteodystrophie, Entropium, Distichiasis, Von-Willebrand-Krankheit, Immunstörungen, Schilddrüsenunterfunktion.",
        "Dilatación-torsión gástrica, displasia de cadera, osteodistrofia hipertrófica, entropión, distiquiasis, enfermedad de von Willebrand, trastornos inmunitarios, hipotiroidismo.",
        "10 à 13 ans", "10 to 13 years", "10 bis 13 Jahre", "de 10 a 13 años"),

    "pointer" to listOf(
        "Athlète infatigable, il tourne en rond et gémit s'il est sous-dépensé, et peut détruire quand il est seul. Lancé sur une piste, il part très loin. Sensible, certains sont craintifs face aux bruits et aux nouveautés.",
        "A tireless athlete, he paces and whines if under-exercised, and may destroy things when alone. Once on a scent, he can go a very long way. Sensitive, some are fearful of noises and new things.",
        "Als unermüdlicher Athlet läuft er im Kreis und winselt, wenn er nicht ausgelastet ist, und kann allein zerstören. Auf einer Fährte läuft er sehr weit. Sensibel, sind manche ängstlich bei Geräuschen und Neuem.",
        "Atleta incansable, da vueltas y gime si no se desgasta, y puede destrozar cuando está solo. Lanzado tras un rastro, puede irse muy lejos. Sensible, algunos son temerosos ante los ruidos y las novedades.",
        "Dysplasie de la hanche, entropion, cataracte, hypothyroïdie, neuropathie sensitive, callosités aux coudes.",
        "Hip dysplasia, entropion, cataracts, hypothyroidism, sensory neuropathy, elbow calluses.",
        "Hüftdysplasie, Entropium, Katarakt, Schilddrüsenunterfunktion, sensorische Neuropathie, Ellbogenschwielen.",
        "Displasia de cadera, entropión, cataratas, hipotiroidismo, neuropatía sensitiva, callosidades en los codos.",
        "12 à 15 ans", "12 to 15 years", "12 bis 15 Jahre", "de 12 a 15 años"),

    "rhodesian-ridgeback" to listOf(
        "Indépendant et réservé, il peut se montrer distant, voire dissuasif, avec les inconnus. Il garde un fort instinct de chasse, vole volontiers sur le plan de travail et n'obéit que s'il en voit l'intérêt.",
        "Independent and reserved, he may be aloof, even off-putting, with strangers. He keeps a strong hunting instinct, readily steals from the worktop and only obeys if he sees the point.",
        "Unabhängig und zurückhaltend, kann er Fremden gegenüber distanziert, ja abschreckend sein. Er hat einen starken Jagdtrieb, bedient sich gern an der Arbeitsplatte und gehorcht nur, wenn er einen Sinn darin sieht.",
        "Independiente y reservado, puede mostrarse distante, incluso disuasorio, con los desconocidos. Conserva un fuerte instinto de caza, roba con gusto de la encimera y solo obedece si le ve sentido.",
        "Sinus dermoïde, dysplasie de la hanche et du coude, hypothyroïdie, épilepsie myoclonique juvénile, dilatation-torsion de l'estomac.",
        "Dermoid sinus, hip and elbow dysplasia, hypothyroidism, juvenile myoclonic epilepsy, gastric dilatation-volvulus.",
        "Dermoidsinus, Hüft- und Ellenbogendysplasie, Schilddrüsenunterfunktion, juvenile myoklonische Epilepsie, Magendrehung.",
        "Seno dermoide, displasia de cadera y de codo, hipotiroidismo, epilepsia mioclónica juvenil, dilatación-torsión gástrica.",
        "10 à 12 ans", "10 to 12 years", "10 bis 12 Jahre", "de 10 a 12 años"),

    "setter-irlandais" to listOf(
        "Éternel adolescent, il saute, court partout et a du mal à se concentrer, souvent jusqu'à trois ans ou plus. Une odeur ou un oiseau, et il fugue. Seul et inactif, il peut détruire ou gémir.",
        "An eternal teenager, he jumps up, runs everywhere and struggles to concentrate, often until three years old or more. One scent or one bird, and he runs off. Alone and idle, he may destroy things or whine.",
        "Als ewiger Teenager springt er hoch, rennt überall herum und kann sich schwer konzentrieren, oft bis zum Alter von drei Jahren oder länger. Ein Geruch oder ein Vogel, und er büxt aus. Allein und untätig kann er zerstören oder jammern.",
        "Eterno adolescente, salta, corre por todas partes y le cuesta concentrarse, a menudo hasta los tres años o más. Un olor o un pájaro, y se escapa. Solo y sin actividad, puede destrozar o gemir.",
        "Dilatation-torsion de l'estomac (très fréquente), atrophie progressive de la rétine, entéropathie sensible au gluten, hypothyroïdie, dysplasie de la hanche, épilepsie.",
        "Gastric dilatation-volvulus (very common), progressive retinal atrophy, gluten-sensitive enteropathy, hypothyroidism, hip dysplasia, epilepsy.",
        "Magendrehung (sehr häufig), progressive Retinaatrophie, glutensensitive Enteropathie, Schilddrüsenunterfunktion, Hüftdysplasie, Epilepsie.",
        "Dilatación-torsión gástrica (muy frecuente), atrofia progresiva de retina, enteropatía sensible al gluten, hipotiroidismo, displasia de cadera, epilepsia.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años"),

    "vizsla" to listOf(
        "Surnommé le « chien velcro », il vous suit partout et supporte très mal la moindre séparation : seul, il peut aboyer, gémir ou détruire. Sous-dépensé, il ne se pose jamais. Certains sont craintifs face aux bruits.",
        "Nicknamed the \"velcro dog\", he follows you everywhere and copes very badly with the slightest separation: alone, he may bark, whine or destroy things. Under-exercised, he never settles. Some are fearful of noises.",
        "Man nennt ihn den „Klettenhund“: Er folgt Ihnen überallhin und verkraftet die kleinste Trennung sehr schlecht. Allein kann er bellen, winseln oder zerstören. Nicht ausgelastet, kommt er nie zur Ruhe. Manche sind geräuschängstlich.",
        "Apodado el «perro velcro», te sigue a todas partes y lleva muy mal la más mínima separación: solo, puede ladrar, gemir o destrozar. Poco desgastado, nunca se calma. Algunos son temerosos ante los ruidos.",
        "Épilepsie, dysplasie de la hanche, hypothyroïdie, dermatite atopique, adénite sébacée, polymyosite, hémangiosarcome et lymphome.",
        "Epilepsy, hip dysplasia, hypothyroidism, atopic dermatitis, sebaceous adenitis, polymyositis, hemangiosarcoma and lymphoma.",
        "Epilepsie, Hüftdysplasie, Schilddrüsenunterfunktion, atopische Dermatitis, Sebadenitis, Polymyositis, Hämangiosarkom und Lymphom.",
        "Epilepsia, displasia de cadera, hipotiroidismo, dermatitis atópica, adenitis sebácea, polimiositis, hemangiosarcoma y linfoma.",
        "12 à 14 ans", "12 to 14 years", "12 bis 14 Jahre", "de 12 a 14 años")
)
