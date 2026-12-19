package com.laurena.comprendremonchien

enum class Axe { PEUR, ATTACHEMENT, IMPULSIVITE, REACTIVITE }

enum class NiveauVigilance { FAIBLE, MODEREE, ELEVEE }

enum class NiveauSituation { STABLE, A_TRAVAILLER, SENSIBLE }

enum class PrioriteAction {
    FAIBLE,
    MODEREE,
    ELEVEE,
    URGENTE
}

enum class NiveauAxe {
    PEU_MARQUE,
    A_SURVEILLER,
    MARQUE,
    TRES_MARQUE
}

sealed class Question(
    open val id: String,
    open val titre: String
)

data class QuestionTexte(
    override val id: String,
    override val titre: String
) : Question(id, titre)

data class QuestionChoix(
    override val id: String,
    override val titre: String,
    val options: List<String>,
    val axe: Axe? = null,
    val scoreParOption: List<Int>? = null,
    val poids: Int = 1,
    val signalAlerte: Boolean = false,
    val signalCritique: Boolean = false
) : Question(id, titre)

data class ProfilGlobal(
    val titre: String,
    val resume: String,
    val profilType: String,
    val scoreGlobal: Int,
    val phraseHumaine: String
)

data class ContexteAnalyse(
    val temporalite: Int,
    val evolution: Int,
    val frequence: Int,
    val intensite: Int,
    val generalisation: Int,
    val changement: Int,
    val physique: Int,
    val scoreContexte: Int
)

data class PlanAction(
    val aFaire: List<String>,
    val aEviter: List<String>,
    val aObserver: List<String>
)

data class ExplicationResultat(
    val raisonsPrincipales: List<String>,
    val facteursAggravants: List<String>,
    val facteursProtecteurs: List<String>
)

data class PrioriteImmediate(
    val niveau: PrioriteAction,
    val titre: String,
    val message: String,
    val actionsImmediates: List<String>
)

data class ResultatAnalyse(
    val peur: Int,
    val attachement: Int,
    val impulsivite: Int,
    val reactivite: Int,

    val niveauPeur: NiveauAxe,
    val niveauAttachement: NiveauAxe,
    val niveauImpulsivite: NiveauAxe,
    val niveauReactivite: NiveauAxe,

    val profil: ProfilGlobal,
    val vigilance: NiveauVigilance,
    val niveauSituation: NiveauSituation,
    val contexte: ContexteAnalyse,
    val problemePrincipal: Axe,
    val problemesImportants: List<Axe>,

    val explicationPrincipale: String,
    val conseilPrincipal: String,
    val conseilsPratiques: List<String>,
    val planAction: PlanAction,

    val messageSituation: String,
    val raisonSituation: String,
    val messageAide: String?,

    val apparitionBrutale: Boolean,
    val aDejaMordu: Boolean,

    val hypothesePrincipale: String,
    val prioriteAction: PrioriteAction,

    val prioriteImmediate: PrioriteImmediate,
    val explicationResultat: ExplicationResultat,

    val facteursAggravants: List<String>,
    val facteursProtecteurs: List<String>,
    val syntheseAvancee: String,

    // ── Race ─────────────────────────────────────────────────────────────────
    val raceCategorie: String? = null,
    val racePrecise: String? = null,

    // ── NOUVEAU : Origines possibles ──────────────────────────────────────────
    val originesPossibles: String = "",
    val lieuResidence: Int? = null,
    val hypotheseCle: String = ""
)

data class SavedQuestionnaireState(
    val hasInProgress: Boolean = false,
    val ecran: String = "accueil",
    val indexQuestion: Int = 0,
    val reponsesTexte: Map<String, String> = emptyMap(),
    val reponsesChoix: Map<String, Int> = emptyMap()
)

data class QuestionnaireUiState(
    val isReady: Boolean = false,
    val hasSavedProgress: Boolean = false,
    val ecran: AppScreen = AppScreen.Accueil,
    val indexQuestion: Int = 0,
    val reponsesTexte: Map<String, String> = emptyMap(),
    val reponsesChoix: Map<String, Int> = emptyMap()
)

fun niveauPourcentage(pourcentage: Int): String {
    return when {
        pourcentage <= 30 -> tr("faible", "low", "gering", "bajo")
        pourcentage <= 60 -> tr("modéré", "moderate", "mittel", "moderado")
        else -> tr("élevé", "high", "hoch", "alto")
    }
}

fun nomChienAffiche(nom: String): String =
    nom.trim().ifBlank { tr("votre chien", "your dog", "Ihr Hund", "tu perro") }

fun texteVigilance(niveau: NiveauVigilance, nomChien: String = ""): String =
    strTexteVigilance(niveau, nomChienAffiche(nomChien))

fun texteNiveauSituation(niveau: NiveauSituation): String = strNiveauSituation(niveau)

fun textePrioriteAction(priorite: PrioriteAction): String = strPrioriteAction(priorite)

fun libelleAxe(axe: Axe): String = strLibelleAxe(axe)

fun resumeEmotionnel(axe: Axe): String = strResumeEmotionnel(axe)

fun intentionChien(axe: Axe): String = strIntentionChien(axe)

fun besoinPrincipal(axe: Axe): String = strBesoinPrincipal(axe)

fun phraseFin(nomChien: String = ""): String {
    val nom = nomChienAffiche(nomChien)
    return tr(
        "Chaque chien est unique. Ce bilan donne des repères pour $nom, mais l'observation du quotidien reste essentielle.",
        "Every dog is unique. This assessment offers pointers for $nom, but daily observation remains essential.",
        "Jeder Hund ist einzigartig. Diese Einschätzung gibt Orientierung: $nom im Alltag zu beobachten bleibt unerlässlich.",
        "Cada perro es único. Esta evaluación ofrece pautas para $nom, pero la observación del día a día sigue siendo esencial."
    )
}