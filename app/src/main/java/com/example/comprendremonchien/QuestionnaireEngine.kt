package com.laurena.comprendremonchien

import kotlin.math.roundToInt

// ═══════════════════════════════════════════════════════════
// HELPERS SEXE/STÉRILISATION
// 0 = mâle stérilisé, 1 = femelle stérilisée, 2 = mâle entier, 3 = femelle entière
// ═══════════════════════════════════════════════════════════

fun estSterilise(reponsesChoix: Map<String, Int>): Boolean =
    reponsesChoix["sterilise"] == 0 || reponsesChoix["sterilise"] == 1

fun estMaleEntier(reponsesChoix: Map<String, Int>): Boolean =
    reponsesChoix["sterilise"] == 2

fun estFemelleEntiere(reponsesChoix: Map<String, Int>): Boolean =
    reponsesChoix["sterilise"] == 3

object QuestionnaireEngine {

    // ── Morsure : on tient compte de l'ancienneté et de la fréquence ──
    // derniere_morsure : 0 = moins de 6 mois, 1 = 6 mois à 2 ans, 2 = plus de 2 ans
    // frequence_morsure : 0 = une seule fois (contexte particulier), 1 = quelques fois, 2 = régulièrement
    /** Une seule morsure, il y a plus de 2 ans : elle ne fait plus monter la priorité. */
    fun morsureAncienneIsolee(r: Map<String, Int>): Boolean =
        r["a_deja_mordu"] == 1 && r["derniere_morsure"] == 2 && r["frequence_morsure"] == 0
    /** Morsure qui compte encore dans l'analyse (toutes sauf l'ancienne et isolée). */
    fun morsurePesante(r: Map<String, Int>): Boolean = r["a_deja_mordu"] == 1 && !morsureAncienneIsolee(r)
    /** Une seule morsure, il y a 6 mois à 2 ans : priorité élevée plutôt qu'urgente. */
    fun morsureIntermediaire(r: Map<String, Int>): Boolean =
        r["a_deja_mordu"] == 1 && r["derniere_morsure"] == 1 && r["frequence_morsure"] == 0
    /** Morsure récente (moins de 6 mois) ou répétée — ou ancienneté non renseignée. */
    fun morsureForte(r: Map<String, Int>): Boolean = morsurePesante(r) && !morsureIntermediaire(r)

    fun convertirChoixEnPoints(question: QuestionChoix, indexChoisi: Int): Int {
        val scoreBase = question.scoreParOption?.getOrNull(indexChoisi) ?: when (indexChoisi) {
            0 -> 0; 1 -> 1; 2 -> 2; 3 -> 3; else -> 0
        }
        return scoreBase * question.poids
    }

    fun calculerPourcentageAxe(axe: Axe, questions: List<Question>, reponsesChoix: Map<String, Int>): Int {
        val questionsAxe = questions.filterIsInstance<QuestionChoix>().filter { it.axe == axe }
        if (questionsAxe.isEmpty()) return 0
        val scoreMax = questionsAxe.sumOf { q -> (q.scoreParOption?.maxOrNull() ?: 2) * q.poids }
        val score = questionsAxe.sumOf { q -> convertirChoixEnPoints(q, reponsesChoix[q.id] ?: 0) }
        if (scoreMax == 0) return 0
        return ((score.toFloat() / scoreMax.toFloat()) * 100f).roundToInt()
    }

    fun calculerScoreGlobal(peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): Int =
        ((peur + attachement + impulsivite + reactivite) / 4f).roundToInt()

    fun calculerNiveauAxe(score: Int): NiveauAxe = when {
        score <= 29 -> NiveauAxe.PEU_MARQUE
        score <= 54 -> NiveauAxe.A_SURVEILLER
        score <= 74 -> NiveauAxe.MARQUE
        else -> NiveauAxe.TRES_MARQUE
    }

    // Délègue à AppStrings pour la traduction
    fun libelleNiveauAxe(niveau: NiveauAxe): String = strNiveauAxe(niveau)

    fun determinerProblemePrincipal(peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): Axe =
        listOf(Axe.PEUR to peur, Axe.ATTACHEMENT to attachement, Axe.IMPULSIVITE to impulsivite, Axe.REACTIVITE to reactivite)
            .maxByOrNull { it.second }!!.first

    fun determinerProfilType(peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): String {
        val top = listOf(Axe.PEUR to peur, Axe.ATTACHEMENT to attachement, Axe.IMPULSIVITE to impulsivite, Axe.REACTIVITE to reactivite)
            .sortedByDescending { it.second }
        val first = top[0].first
        val second = top[1].first
        val firstScore = top[0].second
        if (firstScore <= 30) return tr("Compagnon bien ancré", "Well-grounded companion", "Stabiler, ausgeglichener Begleiter", "Compañero con buena base")
        return when {
            first == Axe.PEUR && second == Axe.REACTIVITE -> tr("Explorateur sensible", "Sensitive explorer", "Sensibler Entdecker", "Explorador sensible")
            first == Axe.ATTACHEMENT && second == Axe.PEUR -> tr("Cœur collé-serré", "Velcro heart", "Anhängliches Herz", "Corazón pegadito")
            first == Axe.ATTACHEMENT && second == Axe.REACTIVITE -> tr("Très attaché", "Very attached", "Sehr anhänglich", "Muy apegado")
            first == Axe.IMPULSIVITE && second == Axe.REACTIVITE -> tr("Débordant d'énergie", "Bursting with energy", "Voller Energie", "Desbordante de energía")
            first == Axe.IMPULSIVITE && second == Axe.PEUR -> tr("Vif et sensible", "Lively and sensitive", "Lebhaft und sensibel", "Vivaz y sensible")
            first == Axe.REACTIVITE -> tr("Chien très réactif", "Highly reactive dog", "Sehr reaktiver Hund", "Perro muy reactivo")
            first == Axe.PEUR -> tr("Émotif vigilant", "Watchful and emotional", "Wachsam und emotional", "Emotivo y vigilante")
            first == Axe.ATTACHEMENT -> tr("Fusionnel", "Inseparable", "Eng verbunden", "Inseparable")
            first == Axe.IMPULSIVITE -> tr("Moteur sensible", "Sensitive livewire", "Sensibler Wirbelwind", "Torbellino sensible")
            else -> tr("Profil équilibré", "Balanced profile", "Ausgeglichenes Profil", "Perfil equilibrado")
        }
    }

    fun phraseHumaineProfil(nomChien: String, scoreGlobal: Int, profilType: String, peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): String {
        val maxAxe = maxOf(peur, attachement, impulsivite, reactivite)
        val nom = nomChienAffiche(nomChien)
        return when {
            maxAxe <= 30 -> tr("$nom semble évoluer sur une base globalement stable et adaptée.", "$nom seems to be doing well overall, on a stable and well-adapted footing.", "$nom scheint sich auf einer insgesamt stabilen und angemessenen Grundlage zu entwickeln.", "$nom parece evolucionar sobre una base globalmente estable y adecuada.")
            maxAxe <= 60 -> tr("$nom présente quelques points de fragilité, sans que cela ne prenne toute la place.", "$nom shows a few areas of fragility, without them taking over.", "$nom zeigt einige Schwachstellen, ohne dass diese alles bestimmen.", "$nom presenta algunos puntos frágiles, sin que ocupen todo el espacio.")
            else -> tr("$nom semble actuellement en difficulté dans certaines situations. Cette lecture reste indicative et gagnerait à être confrontée à l'observation réelle de son quotidien.", "$nom currently seems to be struggling in some situations. This assessment is for guidance only and is best checked against what you actually observe day to day.", "$nom scheint derzeit in manchen Situationen Schwierigkeiten zu haben. Diese Einschätzung dient nur zur Orientierung und sollte mit der tatsächlichen Beobachtung des Alltags abgeglichen werden.", "$nom parece tener dificultades en algunas situaciones en este momento. Esta lectura es orientativa y conviene contrastarla con lo que observas realmente en su día a día.")
        }
    }

    fun genererProfilGlobal(nomChien: String, peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): ProfilGlobal {
        val scoreGlobal = calculerScoreGlobal(peur, attachement, impulsivite, reactivite)
        val profilType = determinerProfilType(peur, attachement, impulsivite, reactivite)
        val ph = phraseHumaineProfil(nomChien, scoreGlobal, profilType, peur, attachement, impulsivite, reactivite)
        return when {
            peur <= 30 && attachement <= 30 && impulsivite <= 30 && reactivite <= 30 ->
                ProfilGlobal(
                    tr("Profil globalement équilibré", "Overall balanced profile", "Insgesamt ausgeglichenes Profil", "Perfil globalmente equilibrado"),
                    tr("Les réponses suggèrent un fonctionnement plutôt stable dans l'ensemble.", "The responses suggest fairly stable functioning overall.", "Die Antworten deuten insgesamt auf ein eher stabiles Verhalten hin.", "Las respuestas sugieren un funcionamiento bastante estable en general."),
                    profilType, scoreGlobal, ph)
            peur >= 60 && reactivite >= 60 ->
                ProfilGlobal(
                    tr("Sensibilité émotionnelle et réactivité marquées", "Marked emotional sensitivity and reactivity", "Ausgeprägte emotionale Sensibilität und Reaktivität", "Sensibilidad emocional y reactividad marcadas"),
                    tr("Le profil suggère une sensibilité importante, avec des réactions plus visibles lorsque certaines situations deviennent difficiles à gérer.", "The profile suggests significant sensitivity, with more visible reactions when certain situations become difficult to manage.", "Das Profil deutet auf eine hohe Sensibilität hin, mit deutlicheren Reaktionen, wenn bestimmte Situationen schwer zu bewältigen werden.", "El perfil sugiere una sensibilidad importante, con reacciones más visibles cuando algunas situaciones se vuelven difíciles de manejar."),
                    profilType, scoreGlobal, ph)
            attachement >= 60 && peur >= 60 ->
                ProfilGlobal(
                    tr("Besoin de proximité avec fragilité émotionnelle", "Need for closeness with emotional fragility", "Bedürfnis nach Nähe mit emotionaler Verletzlichkeit", "Necesidad de cercanía con fragilidad emocional"),
                    tr("Le fonctionnement évoque un besoin de repères relationnels forts associé à une sensibilité émotionnelle notable.", "The profile suggests a need for strong emotional anchors combined with notable emotional sensitivity.", "Das Profil deutet auf ein starkes Bedürfnis nach Halt in der Beziehung hin, verbunden mit einer deutlichen emotionalen Sensibilität.", "El perfil sugiere una necesidad de referencias afectivas fuertes, unida a una sensibilidad emocional notable."),
                    profilType, scoreGlobal, ph)
            attachement >= 60 && reactivite >= 60 ->
                ProfilGlobal(
                    tr("Proximité importante avec réactions intenses", "Strong need for closeness with intense reactions", "Großes Bedürfnis nach Nähe mit intensiven Reaktionen", "Gran necesidad de cercanía con reacciones intensas"),
                    tr("Le profil semble associer besoin de proximité et réactions plus marquées dans certains contextes.", "The profile seems to combine a need for closeness with more marked reactions in certain contexts.", "Das Profil scheint ein Bedürfnis nach Nähe mit deutlicheren Reaktionen in bestimmten Situationen zu verbinden.", "El perfil parece combinar necesidad de cercanía y reacciones más marcadas en algunos contextos."),
                    profilType, scoreGlobal, ph)
            impulsivite >= 60 && reactivite >= 60 ->
                ProfilGlobal(
                    tr("Réactions rapides avec difficulté de contrôle", "Quick reactions that are hard to control", "Schnelle Reaktionen mit Kontrollschwierigkeiten", "Reacciones rápidas difíciles de controlar"),
                    tr("Le profil suggère des montées émotionnelles rapides, avec une gestion plus difficile de certaines stimulations.", "The profile suggests rapid emotional escalation, with more difficulty coping with certain stimuli.", "Das Profil deutet auf schnelle emotionale Anstiege hin, mit einem schwierigeren Umgang mit bestimmten Reizen.", "El perfil sugiere subidas emocionales rápidas, con más dificultad para manejar algunos estímulos."),
                    profilType, scoreGlobal, ph)
            impulsivite >= 60 && peur >= 60 ->
                ProfilGlobal(
                    tr("Sensibilité avec régulation difficile", "Sensitivity with difficult regulation", "Sensibilität mit schwieriger Regulation", "Sensibilidad con regulación difícil"),
                    tr("Le fonctionnement évoque à la fois une sensibilité émotionnelle et une difficulté à retrouver rapidement l'équilibre.", "The profile suggests both emotional sensitivity and difficulty returning quickly to balance.", "Das Profil deutet sowohl auf emotionale Sensibilität als auch auf Schwierigkeiten hin, schnell wieder ins Gleichgewicht zu finden.", "El perfil sugiere a la vez una sensibilidad emocional y una dificultad para recuperar rápidamente el equilibrio."),
                    profilType, scoreGlobal, ph)
            reactivite >= 60 ->
                ProfilGlobal(
                    tr("Réactivité plus marquée", "More marked reactivity", "Ausgeprägtere Reaktivität", "Reactividad más marcada"),
                    tr("Le profil suggère une tendance à réagir fortement à certains éléments de l'environnement.", "The profile suggests a tendency to react strongly to certain triggers in the environment.", "Das Profil deutet auf eine Neigung hin, stark auf bestimmte Reize in der Umgebung zu reagieren.", "El perfil sugiere una tendencia a reaccionar con fuerza ante algunos estímulos del entorno."),
                    profilType, scoreGlobal, ph)
            attachement >= 60 ->
                ProfilGlobal(
                    tr("Besoin de proximité plus important", "Greater need for closeness", "Größeres Bedürfnis nach Nähe", "Mayor necesidad de cercanía"),
                    tr("Les réponses font ressortir un besoin de proximité plus marqué que la moyenne.", "The responses highlight a more marked need for closeness than average.", "Die Antworten zeigen ein überdurchschnittlich ausgeprägtes Bedürfnis nach Nähe.", "Las respuestas muestran una necesidad de cercanía más marcada que la media."),
                    profilType, scoreGlobal, ph)
            impulsivite >= 60 ->
                ProfilGlobal(
                    tr("Régulation plus difficile", "More difficult regulation", "Schwierigere Regulation", "Regulación más difícil"),
                    tr("Le profil évoque une difficulté dans la gestion de l'excitation et des retours au calme.", "The profile suggests difficulty managing excitement and returning to calm.", "Das Profil deutet auf Schwierigkeiten beim Umgang mit Erregung und beim Zurückfinden zur Ruhe hin.", "El perfil sugiere dificultades para manejar la excitación y volver a la calma."),
                    profilType, scoreGlobal, ph)
            peur >= 60 ->
                ProfilGlobal(
                    tr("Sensibilité émotionnelle plus marquée", "More marked emotional sensitivity", "Ausgeprägtere emotionale Sensibilität", "Sensibilidad emocional más marcada"),
                    tr("Les réponses suggèrent une sensibilité plus importante à certains changements ou situations.", "The responses suggest greater sensitivity to certain changes or situations.", "Die Antworten deuten auf eine höhere Sensibilität gegenüber bestimmten Veränderungen oder Situationen hin.", "Las respuestas sugieren una mayor sensibilidad a algunos cambios o situaciones."),
                    profilType, scoreGlobal, ph)
            else ->
                ProfilGlobal(
                    tr("Profil à nuancer", "A nuanced profile", "Differenziert zu betrachtendes Profil", "Perfil con matices"),
                    tr("Les réponses font apparaître quelques points de vigilance, sans qu'un aspect ne domine clairement.", "The responses reveal a few points to watch, without any single aspect clearly dominating.", "Die Antworten zeigen einige Punkte, die Aufmerksamkeit verdienen, ohne dass ein Aspekt klar überwiegt.", "Las respuestas muestran algunos puntos a vigilar, sin que ningún aspecto predomine claramente."),
                    profilType, scoreGlobal, ph)
        }
    }

    fun calculerContexte(reponsesChoix: Map<String, Int>): ContexteAnalyse {
        val temporalite = when (reponsesChoix["duree_probleme"]) { 0 -> 2; 1 -> 1; 2 -> 0; 3 -> 0; else -> 0 }
        val evolution = when (reponsesChoix["evolution_probleme"]) { 0 -> 0; 1 -> 1; 2 -> 3; else -> 0 }
        val frequence = when (reponsesChoix["frequence_probleme"]) { 0 -> 0; 1 -> 1; 2 -> 2; 3 -> 3; else -> 0 }
        val intensite = when (reponsesChoix["intensite_probleme"]) { 0 -> 0; 1 -> 1; 2 -> 3; 3 -> 4; else -> 0 }
        val generalisation = when (reponsesChoix["generalisation_probleme"]) { 0 -> 0; 1 -> 1; 2 -> 2; else -> 0 }
        val changement = when (reponsesChoix["changement_recent"]) { 0 -> 0; 1 -> 1; 2 -> 3; else -> 0 }
        val physique = when (reponsesChoix["signe_physique"]) { 0 -> 0; 1 -> 2; 2 -> 4; 3 -> 4; else -> 0 }
        val scoreContexte = temporalite + evolution + frequence + intensite + generalisation + changement + physique
        return ContexteAnalyse(temporalite, evolution, frequence, intensite, generalisation, changement, physique, scoreContexte)
    }

    fun calculerNiveauVigilance(questions: List<Question>, reponsesChoix: Map<String, Int>,
                                peur: Int, attachement: Int, impulsivite: Int, reactivite: Int, contexte: ContexteAnalyse): NiveauVigilance {
        val questionsChoix = questions.filterIsInstance<QuestionChoix>()
        val critiqueDetecte = questionsChoix.any { q ->
            q.signalCritique && (reponsesChoix[q.id] ?: 0) > 0 &&
                !(q.id == "a_deja_mordu" && morsureAncienneIsolee(reponsesChoix))
        }
        val nbAlertes = questionsChoix.count { q -> q.signalAlerte && (reponsesChoix[q.id] ?: 0) >= 2 }
        val scoreMax = maxOf(peur, attachement, impulsivite, reactivite)
        return when {
            critiqueDetecte -> NiveauVigilance.ELEVEE
            contexte.physique >= 4 -> NiveauVigilance.ELEVEE
            reponsesChoix["apparition"] == 1 && scoreMax >= 50 -> NiveauVigilance.ELEVEE
            contexte.scoreContexte >= 10 -> NiveauVigilance.ELEVEE
            nbAlertes >= 2 -> NiveauVigilance.MODEREE
            scoreMax >= 70 -> NiveauVigilance.MODEREE
            contexte.scoreContexte >= 6 -> NiveauVigilance.MODEREE
            estMaleEntier(reponsesChoix) && reactivite >= 50 -> NiveauVigilance.MODEREE
            estFemelleEntiere(reponsesChoix) && (peur >= 50 || impulsivite >= 50) -> NiveauVigilance.MODEREE
            else -> NiveauVigilance.FAIBLE
        }
    }

    fun calculerNiveauSituation(reponsesChoix: Map<String, Int>, contexte: ContexteAnalyse,
                                peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): NiveauSituation {
        val maxAxe = maxOf(peur, attachement, impulsivite, reactivite)
        return when {
            contexte.physique >= 4 -> NiveauSituation.SENSIBLE
            morsureForte(reponsesChoix) -> NiveauSituation.SENSIBLE
            morsureIntermediaire(reponsesChoix) -> NiveauSituation.A_TRAVAILLER
            reponsesChoix["evolution_probleme"] == 2 && (reponsesChoix["intensite_probleme"] == 3 || reponsesChoix["duree_probleme"] == 0) -> NiveauSituation.SENSIBLE
            contexte.scoreContexte >= 10 -> NiveauSituation.SENSIBLE
            maxAxe >= 75 && contexte.scoreContexte >= 6 -> NiveauSituation.SENSIBLE
            contexte.scoreContexte >= 5 -> NiveauSituation.A_TRAVAILLER
            maxAxe >= 55 -> NiveauSituation.A_TRAVAILLER
            else -> NiveauSituation.STABLE
        }
    }

    fun genererMessageSituation(niveauSituation: NiveauSituation, nomChien: String): String {
        val nom = nomChienAffiche(nomChien)
        return when (niveauSituation) {
            NiveauSituation.STABLE -> tr("À ce stade, la situation semble plutôt stable pour $nom.", "At this stage, the situation seems fairly stable for $nom.", "$nom scheint im Moment in einer eher stabilen Situation zu sein.", "Por ahora, la situación de $nom parece bastante estable.")
            NiveauSituation.A_TRAVAILLER -> tr("La situation mérite probablement d'être travaillée de manière progressive pour $nom.", "$nom's situation probably needs to be worked on gradually.", "$nom sollte wahrscheinlich schrittweise begleitet werden, um die Situation zu verbessern.", "Probablemente convenga trabajar la situación de $nom de forma progresiva.")
            NiveauSituation.SENSIBLE -> tr("La situation paraît plus sensible pour $nom et justifie une attention particulière.", "The situation seems more sensitive for $nom and warrants particular attention.", "$nom befindet sich in einer heikleren Situation und verdient besondere Aufmerksamkeit.", "La situación de $nom parece más delicada y merece una atención especial.")
        }
    }

    fun genererRaisonSituation(reponsesChoix: Map<String, Int>, contexte: ContexteAnalyse): String {
        val raisons = mutableListOf<String>()
        if (reponsesChoix["duree_probleme"] == 0) raisons += tr("Le caractère très récent du comportement invite à une vigilance particulière.", "The very recent nature of the behavior calls for particular vigilance.", "Dass das Verhalten erst ganz neu ist, erfordert besondere Aufmerksamkeit.", "El hecho de que el comportamiento sea muy reciente requiere una vigilancia especial.")
        if (reponsesChoix["evolution_probleme"] == 2) raisons += tr("Le fait que cela semble s'aggraver peut indiquer que le problème prend plus de place.", "The fact that this seems to be getting worse may indicate that the problem is gaining ground.", "Dass es sich zu verschlimmern scheint, kann darauf hindeuten, dass das Problem mehr Raum einnimmt.", "Si parece estar empeorando, puede que el problema esté ganando terreno.")
        if (contexte.physique >= 4) raisons += tr("Des signes physiques ou une gêne possible invitent à la prudence.", "Physical signs or possible discomfort call for caution.", "Körperliche Anzeichen oder ein mögliches Unwohlsein mahnen zur Vorsicht.", "Los signos físicos o una posible molestia invitan a la prudencia.")
        return raisons.firstOrNull() ?: tr("L'ensemble des réponses invite surtout à avancer progressivement.", "Overall, the responses suggest moving forward gradually.", "Die Antworten insgesamt legen vor allem ein schrittweises Vorgehen nahe.", "En conjunto, las respuestas invitan sobre todo a avanzar de forma progresiva.")
    }

    fun genererConseilsPratiquesPersonnalises(nomChien: String, reponsesChoix: Map<String, Int>,
                                              peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): List<String> {
        val nom = nomChienAffiche(nomChien)
        val scoreMax = maxOf(peur, attachement, impulsivite, reactivite)
        if (scoreMax == 0) return listOf(
            tr("Continuer l'observation du quotidien et maintenir les repères déjà en place.", "Continue daily observation and maintain the routines already in place.", "Beobachten Sie den Alltag weiter und behalten Sie die bestehenden Gewohnheiten bei.", "Seguir observando el día a día y mantener las rutinas que ya funcionan.")
        )
        val conseils = mutableListOf<String>()
        if (reponsesChoix["age"] == 0 && reponsesChoix["proprete_type"] != null) conseils += tr("Renforcez une routine de sorties régulières (après les repas, les siestes et le jeu) et récompensez calmement chaque fois que $nom fait ses besoins dehors — la patience est essentielle à cet âge.", "Build a routine of regular trips outside (after meals, naps and play) and calmly reward $nom every time they relieve themselves outdoors — patience is key at this age.", "Festigen Sie eine Routine mit regelmäßigen Gassigängen (nach dem Fressen, nach dem Schlafen und nach dem Spielen) und belohnen Sie ruhig, jedes Mal wenn $nom sich draußen löst – in diesem Alter ist Geduld entscheidend.", "Refuerza una rutina de salidas regulares (después de las comidas, las siestas y el juego) y premia con calma a $nom cada vez que haga sus necesidades fuera: a esta edad, la paciencia es clave.")
        if (estMaleEntier(reponsesChoix) && reponsesChoix["age"] != 0 && (reponsesChoix["proprete_type"] == 0 || reponsesChoix["proprete_type"] == 2)) conseils += tr("Notez si les traces sont de petites quantités sur des surfaces verticales plutôt qu'une vidange complète de la vessie — cela aide à confirmer un marquage territorial, et la stérilisation peut être discutée avec votre vétérinaire.", "Note whether the marks are small amounts on vertical surfaces rather than a fully emptied bladder — this helps confirm territorial marking, and neutering can be discussed with your vet.", "Achten Sie darauf, ob es sich um kleine Mengen an senkrechten Flächen handelt statt um eine vollständige Blasenentleerung – das hilft, eine Reviermarkierung zu bestätigen, und eine Kastration kann mit Ihrem Tierarzt besprochen werden.", "Fíjate si las marcas son pequeñas cantidades sobre superficies verticales en lugar de una micción completa: eso ayuda a confirmar un marcaje territorial, y la esterilización puede comentarse con tu veterinario.")
        if (reponsesChoix["marquage_habitude_post_sterilisation"] == 0) conseils += tr("Notez la fréquence et les lieux de ce marquage pour identifier d'éventuels déclencheurs encore présents (odeurs, changement récent) — même si l'origine est devenue une habitude, un accompagnement comportemental ciblé peut aider $nom à désapprendre ce geste précis.", "Note how often and where this marking happens to identify any remaining triggers (smells, a recent change) — even though it has become a habit, targeted behavioral support can help $nom unlearn this specific behavior.", "Notieren Sie Häufigkeit und Orte dieser Markierungen, um mögliche noch vorhandene Auslöser zu erkennen (Gerüche, kürzliche Veränderung) – auch wenn daraus eine Gewohnheit geworden ist, kann $nom durch eine gezielte Verhaltensbegleitung lernen, dieses Verhalten zu verlernen.", "Anota la frecuencia y los lugares de este marcaje para identificar posibles desencadenantes que sigan presentes (olores, un cambio reciente). Aunque se haya convertido en un hábito, el apoyo de un profesional del comportamiento puede ayudar a $nom a desaprender este hábito concreto.")
        if (reponsesChoix["proprete_type"] == 0 || reponsesChoix["proprete_type"] == 2) conseils += tr("Notez les lieux et horaires de chaque accident, ainsi que le comportement de $nom au moment d'uriner — ces observations aideront votre vétérinaire à orienter son diagnostic.", "Write down the location and time of each accident, along with $nom's behavior while urinating — these notes will help your vet make a diagnosis.", "Notieren Sie Ort und Uhrzeit jedes Missgeschicks sowie, wie $nom sich beim Urinieren verhält – diese Beobachtungen helfen Ihrem Tierarzt bei der Diagnose.", "Anota el lugar y la hora de cada accidente, así como el comportamiento de $nom al orinar: estas observaciones ayudarán a tu veterinario a orientar el diagnóstico.")
        if (reponsesChoix["age"] == 3 && (reponsesChoix["senior_desorientation"] == 2 || reponsesChoix["senior_vocalise_nocturne"] == 2)) conseils += tr("Gardez l'environnement de $nom aussi stable et prévisible que possible — évitez de déplacer meubles, gamelles et couchage.", "Keep $nom's environment as stable and predictable as possible — avoid moving furniture, bowls and bedding.", "Sorgen Sie dafür, dass $nom eine möglichst stabile und vorhersehbare Umgebung behält – vermeiden Sie es, Möbel, Näpfe und Liegeplatz umzustellen.", "Mantén el entorno de $nom lo más estable y predecible posible: evita mover muebles, comederos y su cama.")
        if (estMaleEntier(reponsesChoix) && reactivite >= 50) conseils += tr("Chez un mâle entier, la réactivité peut être amplifiée par les hormones. Un avis vétérinaire sur la castration peut valoir la peine d'être discuté.", "In an intact male, reactivity can be amplified by hormones. It may be worth discussing neutering with your vet.", "Bei einem unkastrierten Rüden kann die Reaktivität durch Hormone verstärkt werden. Es kann sich lohnen, eine Kastration mit dem Tierarzt zu besprechen.", "En un macho sin esterilizar, las hormonas pueden amplificar la reactividad. Puede valer la pena hablar de la castración con tu veterinario.")
        if (estFemelleEntiere(reponsesChoix) && (peur >= 50 || impulsivite >= 50)) conseils += tr("Chez une femelle entière, certains comportements peuvent varier selon le cycle. Observer si les comportements s'intensifient à certaines périodes peut donner des repères utiles.", "In an intact female, some behaviors can vary with her cycle. Noticing whether they intensify at certain times can provide useful clues.", "Bei einer unkastrierten Hündin können manche Verhaltensweisen je nach Zyklus schwanken. Zu beobachten, ob sie sich in bestimmten Phasen verstärken, kann hilfreiche Anhaltspunkte geben.", "En una hembra sin esterilizar, algunos comportamientos pueden variar según el ciclo. Observar si se intensifican en ciertos momentos puede darte pistas útiles.")
        val scores = listOf(Axe.PEUR to peur, Axe.ATTACHEMENT to attachement, Axe.IMPULSIVITE to impulsivite, Axe.REACTIVITE to reactivite)
        val axesDominants = scores.filter { it.second == scoreMax }.map { it.first }
        if (axesDominants.size > 1) {
            val nomsAxes = axesDominants.map {
                when (it) {
                    Axe.PEUR -> tr("la sensibilité émotionnelle", "emotional sensitivity", "die emotionale Sensibilität", "la sensibilidad emocional")
                    Axe.ATTACHEMENT -> tr("le besoin de proximité", "need for closeness", "das Bedürfnis nach Nähe", "la necesidad de cercanía")
                    Axe.IMPULSIVITE -> tr("la régulation de l'excitation", "excitement regulation", "die Regulation der Erregung", "la regulación de la excitación")
                    Axe.REACTIVITE -> tr("la réactivité à l'environnement", "reactivity to the environment", "die Reaktivität auf die Umgebung", "la reactividad al entorno")
                }
            }
            val texteAxes = if (nomsAxes.size == 2) {
                nomsAxes.joinToString(tr(" et ", " and ", " und ", " y "))
            } else {
                nomsAxes.dropLast(1).joinToString(", ") +
                    tr(" et ", ", and ", " und ", " y ") + nomsAxes.last()
            }
            conseils += tr("Plusieurs dimensions semblent ressortir conjointement : $texteAxes. Une approche progressive, un axe après l'autre, paraît préférable.", "Several dimensions seem to stand out together: $texteAxes. A gradual approach, one area at a time, seems preferable.", "Mehrere Dimensionen scheinen gleichzeitig hervorzutreten: $texteAxes. Ein schrittweises Vorgehen, einen Bereich nach dem anderen, erscheint sinnvoller.", "Varias dimensiones parecen destacar a la vez: $texteAxes. Un enfoque progresivo, trabajando un eje tras otro, parece preferible.")
        }
        return conseils.distinct().take(4)
    }

    fun determinerProblemesImportants(peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): List<Axe> {
        return mutableListOf<Axe>().apply {
            if (peur >= 70) add(Axe.PEUR)
            if (attachement >= 70) add(Axe.ATTACHEMENT)
            if (impulsivite >= 70) add(Axe.IMPULSIVITE)
            if (reactivite >= 70) add(Axe.REACTIVITE)
        }
    }

    fun explicationProbleme(axe: Axe, peur: Int, attachement: Int, impulsivite: Int, reactivite: Int, reponsesChoix: Map<String, Int> = emptyMap(), situationStable: Boolean = false): String {
        if (reponsesChoix["age"] == 3 && (reponsesChoix["senior_desorientation"] == 2 || reponsesChoix["senior_vocalise_nocturne"] == 2)) return tr("Chez un chien âgé, la désorientation et les vocalises nocturnes inexpliquées peuvent refléter un vieillissement cérébral normal (déclin cognitif lié à l'âge) plutôt qu'un problème comportemental à corriger — un phénomène assez proche de ce que l'on observe parfois chez l'humain vieillissant.", "In an older dog, disorientation and unexplained vocalizing at night can reflect normal brain aging (age-related cognitive decline) rather than a behavioral problem to correct — much like what is sometimes seen in older people.", "Bei einem älteren Hund können Orientierungslosigkeit und unerklärliches nächtliches Bellen oder Winseln eher auf ein normales Altern des Gehirns (altersbedingter kognitiver Abbau) hinweisen als auf ein Verhaltensproblem, das korrigiert werden muss – ähnlich wie man es manchmal bei älteren Menschen beobachtet.", "En un perro mayor, la desorientación y las vocalizaciones nocturnas sin explicación pueden reflejar un envejecimiento cerebral normal (deterioro cognitivo asociado a la edad) más que un problema de comportamiento que haya que corregir, algo bastante parecido a lo que a veces se observa en las personas mayores.")
        if (reponsesChoix["age"] == 0 && reponsesChoix["proprete_type"] != null) return tr("À moins d'un an, la propreté est souvent encore un apprentissage en cours plutôt qu'un problème comportemental. Le contrôle de la vessie et des intestins met du temps à se mettre en place, et certains accidents font partie normale de cet apprentissage.", "Under one year old, house-training is often still an ongoing learning process rather than a behavioral problem. Bladder and bowel control takes time to develop, and some accidents are a normal part of this learning curve.", "Unter einem Jahr ist die Stubenreinheit oft noch ein laufender Lernprozess und kein Verhaltensproblem. Die Kontrolle über Blase und Darm braucht Zeit, und einzelne Missgeschicke gehören zu diesem Lernen dazu.", "Antes del año de edad, aprender a hacer sus necesidades fuera suele ser todavía un aprendizaje en curso más que un problema de comportamiento. El control de la vejiga y del intestino tarda en desarrollarse, y algunos accidentes forman parte normal de este aprendizaje.")
        if (reponsesChoix["marquage_habitude_post_sterilisation"] == 0) return tr("Ce marquage semble avoir débuté avant la stérilisation, à une période où les hormones jouaient un rôle. La cause hormonale d'origine a disparu, mais le geste s'est transformé en habitude acquise — il reste ancré même si la raison initiale n'existe plus. Ce type de marquage devenu habituel est souvent plus long à corriger qu'un marquage purement lié au stress ou aux hormones, car il faut désapprendre un geste répété plutôt que simplement réduire une source de tension.", "This marking seems to have started before neutering/spaying, at a time when hormones played a role. The original hormonal cause is gone, but the behavior has turned into a learned habit — it remains ingrained even though the initial reason no longer exists. This kind of habitual marking often takes longer to correct than marking linked purely to stress or hormones, because a repeated behavior has to be unlearned, rather than simply easing a source of tension.", "Diese Markierung scheint vor der Kastration begonnen zu haben, in einer Zeit, in der Hormone eine Rolle spielten. Die ursprüngliche hormonelle Ursache ist verschwunden, doch das Verhalten hat sich zu einer erlernten Gewohnheit entwickelt – es bleibt bestehen, auch wenn der ursprüngliche Grund nicht mehr existiert. Eine solche zur Gewohnheit gewordene Markierung lässt sich oft langsamer korrigieren als eine rein stress- oder hormonbedingte, weil ein wiederholtes Verhalten verlernt werden muss, statt nur eine Spannungsquelle zu verringern.", "Este marcaje parece haber empezado antes de la esterilización, en una etapa en la que las hormonas tenían un papel. La causa hormonal original ha desaparecido, pero el gesto se ha convertido en un hábito adquirido: sigue arraigado aunque la razón inicial ya no exista. Este tipo de marcaje convertido en hábito suele tardar más en corregirse que un marcaje relacionado solo con el estrés o las hormonas, porque hay que desaprender un gesto repetido en lugar de simplemente reducir una fuente de tensión.")
        if (estMaleEntier(reponsesChoix) && reponsesChoix["age"] != 0 && (reponsesChoix["proprete_type"] == 0 || reponsesChoix["proprete_type"] == 2)) return tr("Chez un mâle entier, ce type de malpropreté peut correspondre à du marquage territorial plutôt qu'à une malpropreté classique — de petites quantités déposées sur des surfaces verticales, souvent déclenchées par la présence d'autres animaux ou des changements dans l'environnement, plutôt qu'un simple manque de contrôle de la vessie.", "In an intact male, this kind of house-soiling may be territorial marking rather than ordinary house-soiling — small amounts left on vertical surfaces, often triggered by the presence of other animals or changes in the environment, rather than a simple lack of bladder control.", "Bei einem unkastrierten Rüden kann diese Unsauberkeit eher eine Reviermarkierung sein als gewöhnliche Unsauberkeit – kleine Mengen an senkrechten Flächen, oft ausgelöst durch andere Tiere oder Veränderungen in der Umgebung, statt einer einfachen fehlenden Blasenkontrolle.", "En un macho sin esterilizar, este tipo de necesidades fuera de lugar puede corresponder a un marcaje territorial más que a un problema de control: pequeñas cantidades sobre superficies verticales, a menudo desencadenadas por la presencia de otros animales o por cambios en el entorno, más que una simple falta de control de la vejiga.")
        if (reponsesChoix["proprete_type"] == 0 || reponsesChoix["proprete_type"] == 2) return tr("Cette malpropreté urinaire peut avoir des causes purement médicales (infection urinaire, calculs, incontinence liée à l'âge ou à la stérilisation, problème de prostate chez un mâle entier) qui produisent exactement les mêmes symptômes qu'un problème comportemental.", "This urinary house-soiling can have purely medical causes (urinary infection, bladder stones, age-related or post-neutering incontinence, prostate issues in an intact male) that produce exactly the same symptoms as a behavioral problem.", "Diese Harn-Unsauberkeit kann rein medizinische Ursachen haben (Harnwegsinfektion, Blasensteine, alters- oder kastrationsbedingte Inkontinenz, Prostataprobleme beim unkastrierten Rüden), die genau dieselben Symptome hervorrufen wie ein Verhaltensproblem.", "Orinar fuera de lugar puede tener causas puramente médicas (infección urinaria, cálculos, incontinencia relacionada con la edad o la esterilización, problemas de próstata en un macho sin esterilizar) que producen exactamente los mismos síntomas que un problema de comportamiento.")
        val maxAxe = maxOf(peur, attachement, impulsivite, reactivite)
        if (maxAxe <= 30) return tr("Les éléments recueillis ne mettent pas en évidence de difficulté comportementale marquée à ce stade.", "The information collected does not highlight any marked behavioral difficulty at this stage.", "Die gesammelten Angaben zeigen derzeit keine ausgeprägte Verhaltensschwierigkeit.", "La información recopilada no muestra ninguna dificultad de comportamiento marcada por ahora.")
        // Situation jugée stable : on garde un ton cohérent avec « Stable » (axe principal entre 31 et 54 %)
        if (situationStable) return when (axe) {
            Axe.PEUR -> tr("Les réponses laissent apparaître une légère sensibilité émotionnelle, sans que cela semble poser de difficulté particulière au quotidien. Certains changements peuvent simplement lui demander un peu plus de temps d'adaptation.", "The responses show a slight emotional sensitivity, without it seeming to cause any particular difficulty in daily life. Some changes may simply take a little more time to adjust to.", "Die Antworten lassen eine leichte emotionale Sensibilität erkennen, ohne dass sie im Alltag besondere Schwierigkeiten zu bereiten scheint. Manche Veränderungen brauchen vielleicht einfach etwas mehr Eingewöhnungszeit.", "Las respuestas dejan ver una ligera sensibilidad emocional, sin que parezca causar dificultades particulares en el día a día. Algunos cambios pueden simplemente requerir algo más de tiempo de adaptación.")
            Axe.ATTACHEMENT -> tr("Les réponses montrent un attachement marqué mais équilibré. Rien n'indique pour l'instant de difficulté particulière lors des séparations.", "The responses show a strong but balanced attachment. For now, nothing points to any particular difficulty with separations.", "Die Antworten zeigen eine ausgeprägte, aber ausgewogene Bindung. Im Moment deutet nichts auf besondere Schwierigkeiten bei Trennungen hin.", "Las respuestas muestran un apego marcado pero equilibrado. Por ahora, nada indica dificultades particulares en las separaciones.")
            Axe.IMPULSIVITE -> tr("Les réponses évoquent une énergie parfois un peu vive, sans débordement problématique. Quelques moments de calme bien installés suffisent généralement à garder l'équilibre.", "The responses suggest energy that can sometimes be a little lively, without problematic outbursts. A few well-established calm moments are usually enough to keep things balanced.", "Die Antworten deuten auf eine manchmal etwas lebhafte Energie hin, ohne problematisches Überdrehen. Ein paar fest verankerte ruhige Momente reichen meist aus, um das Gleichgewicht zu halten.", "Las respuestas sugieren una energía a veces algo intensa, sin desbordes problemáticos. Unos momentos de calma bien establecidos suelen bastar para mantener el equilibrio.")
            Axe.REACTIVITE -> tr("Les réponses montrent une certaine attention à son environnement, sans réaction excessive à ce stade. Il peut simplement avoir besoin d'un peu de distance face à ce qui l'interpelle.", "The responses show a certain attentiveness to the environment, without excessive reactions at this stage. The dog may simply need a little distance from what catches their attention.", "Die Antworten zeigen eine gewisse Aufmerksamkeit für die Umgebung, ohne übermäßige Reaktionen zum jetzigen Zeitpunkt. Ihr Hund braucht vielleicht einfach etwas Abstand zu dem, was Aufmerksamkeit weckt.", "Las respuestas muestran cierta atención a su entorno, sin reacciones excesivas por ahora. Puede que simplemente necesite algo de distancia ante lo que le llama la atención.")
        }
        return when (axe) {
            Axe.PEUR -> tr("Les réactions observées semblent s'inscrire dans une sensibilité émotionnelle relativement élevée. Dans ce type de fonctionnement, certains changements ou situations peuvent être perçus comme plus intenses ou difficiles à gérer.", "The observed reactions seem to reflect relatively high emotional sensitivity. In this type of profile, certain changes or situations may feel more intense or harder to manage.", "Die beobachteten Reaktionen scheinen auf eine relativ hohe emotionale Sensibilität zurückzugehen. Bei einem solchen Profil können manche Veränderungen oder Situationen als intensiver oder schwerer zu bewältigen empfunden werden.", "Las reacciones observadas parecen responder a una sensibilidad emocional relativamente alta. En este tipo de perfil, algunos cambios o situaciones pueden vivirse como más intensos o difíciles de manejar.")
            Axe.ATTACHEMENT -> tr("Les éléments recueillis suggèrent un besoin de proximité relativement important. Dans ce type de fonctionnement, l'autonomie émotionnelle peut être encore fragile, ce qui peut rendre certaines séparations ou absences plus difficiles à vivre.", "The information collected suggests a relatively strong need for closeness. In this type of profile, emotional independence can still be fragile, which may make certain separations or absences harder to cope with.", "Die gesammelten Angaben deuten auf ein relativ großes Bedürfnis nach Nähe hin. Bei einem solchen Profil kann die emotionale Selbstständigkeit noch zerbrechlich sein, wodurch manche Trennungen oder Abwesenheiten schwerer zu ertragen sind.", "La información recopilada sugiere una necesidad de cercanía relativamente importante. En este tipo de perfil, la autonomía emocional puede ser todavía frágil, lo que puede hacer que algunas separaciones o ausencias se vivan peor.")
            Axe.IMPULSIVITE -> tr("Les réponses évoquent une difficulté possible dans la régulation de l'excitation. Il ne s'agit généralement pas d'un manque de volonté, mais plutôt d'un seuil de montée émotionnelle rapidement atteint, avec un retour au calme plus lent.", "The responses suggest a possible difficulty in regulating excitement. This is generally not a lack of willpower, but rather an emotional threshold that is reached quickly, followed by a slower return to calm.", "Die Antworten deuten auf mögliche Schwierigkeiten bei der Regulation der Erregung hin. Meist ist das kein mangelnder Wille, sondern eine emotionale Reizschwelle, die schnell erreicht ist, gefolgt von einer langsameren Rückkehr zur Ruhe.", "Las respuestas sugieren una posible dificultad para regular la excitación. Por lo general no es falta de voluntad, sino un umbral emocional que se alcanza rápido, seguido de una vuelta a la calma más lenta.")
            Axe.REACTIVITE -> tr("Les éléments recueillis suggèrent une réactivité marquée face à certains éléments de son environnement. Ce type de réponse peut apparaître lorsque le chien se sent en tension, incertain ou dépassé dans certaines situations.", "The information collected suggests marked reactivity to certain triggers in the environment. This type of response may appear when the dog feels tense, uncertain or overwhelmed in certain situations.", "Die gesammelten Angaben deuten auf eine ausgeprägte Reaktivität gegenüber bestimmten Reizen in der Umgebung hin. Eine solche Reaktion kann auftreten, wenn sich der Hund in bestimmten Situationen angespannt, unsicher oder überfordert fühlt.", "La información recopilada sugiere una reactividad marcada ante algunos estímulos de su entorno. Este tipo de respuesta puede aparecer cuando el perro se siente tenso, inseguro o desbordado en ciertas situaciones.")
        }
    }

    fun conseilPrincipal(axe: Axe, peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): String {
        val maxAxe = maxOf(peur, attachement, impulsivite, reactivite)
        if (maxAxe <= 30) return tr("À ce stade, aucun axe de travail prioritaire ne se dégage clairement. L'objectif peut simplement être de maintenir un cadre stable, cohérent et prévisible.", "At this stage, no clear priority stands out. The goal can simply be to maintain a stable, consistent and predictable routine.", "Im Moment zeichnet sich kein vorrangiger Arbeitsschwerpunkt klar ab. Ziel kann einfach sein, einen stabilen, stimmigen und vorhersehbaren Rahmen zu bewahren.", "Por ahora, no destaca claramente ningún eje de trabajo prioritario. El objetivo puede ser simplemente mantener un marco estable, coherente y predecible.")
        return when (axe) {
            Axe.ATTACHEMENT -> tr("Une première piste consiste à travailler progressivement les moments de séparation, en restant sur des durées très courtes et maîtrisées. L'objectif est de renforcer la capacité du chien à rester apaisé sans dépendre constamment de la présence humaine.", "A first step is to gradually work on moments of separation, keeping them very short and controlled. The aim is to strengthen the dog's ability to stay calm without constantly depending on human presence.", "Ein erster Ansatz besteht darin, schrittweise an Trennungsmomenten zu arbeiten, mit sehr kurzen und kontrollierten Zeitspannen. Ziel ist es, die Fähigkeit des Hundes zu stärken, ruhig zu bleiben, ohne ständig auf die Anwesenheit eines Menschen angewiesen zu sein.", "Una primera pista consiste en trabajar progresivamente los momentos de separación, con duraciones muy cortas y controladas. El objetivo es reforzar la capacidad del perro para mantenerse tranquilo sin depender constantemente de la presencia humana.")
            Axe.PEUR -> tr("Il est généralement pertinent de respecter les seuils de tolérance du chien. Travailler à distance des éléments déclencheurs, dans des conditions calmes, permet souvent de favoriser une évolution progressive.", "It is generally helpful to respect the dog's tolerance thresholds. Working at a distance from triggers, in calm conditions, often helps to promote gradual progress.", "Es ist meist sinnvoll, die Toleranzschwellen des Hundes zu respektieren. In ruhigen Bedingungen und mit Abstand zu den Auslösern zu arbeiten, fördert oft eine schrittweise Entwicklung.", "Por lo general es útil respetar los umbrales de tolerancia del perro. Trabajar a distancia de los desencadenantes, en condiciones tranquilas, suele favorecer una evolución progresiva.")
            Axe.REACTIVITE -> tr("Une approche progressive basée sur la gestion de la distance et la réduction de la pression environnementale est souvent recommandée. L'objectif est de maintenir le chien dans une zone où il reste encore capable de traiter l'information.", "A gradual approach based on distance management and reducing environmental pressure is often recommended. The goal is to keep the dog in a zone where they can still process information.", "Häufig wird ein schrittweises Vorgehen empfohlen, das auf dem Umgang mit Abstand und der Verringerung des Drucks durch die Umgebung beruht. Ziel ist es, Ihren Hund in einem Bereich zu halten, in dem noch Informationen verarbeitet werden können.", "A menudo se recomienda un enfoque progresivo basado en el manejo de la distancia y la reducción de la presión del entorno. El objetivo es mantener al perro en una zona en la que todavía pueda procesar la información.")
            Axe.IMPULSIVITE -> tr("Structurer les interactions avec des temps courts et des pauses régulières peut aider à améliorer la régulation. Le travail consiste surtout à favoriser des retours au calme fréquents et prévisibles.", "Structuring interactions with short sequences and regular pauses can help improve regulation. The aim is mainly to encourage frequent, predictable returns to calm.", "Die Interaktionen mit kurzen Einheiten und regelmäßigen Pausen zu strukturieren, kann helfen, die Regulation zu verbessern. Es geht vor allem darum, häufige und vorhersehbare Ruhephasen zu fördern.", "Estructurar las interacciones con momentos cortos y pausas regulares puede ayudar a mejorar la regulación. El trabajo consiste sobre todo en favorecer vueltas a la calma frecuentes y predecibles.")
        }
    }

    fun genererPlanAction(axe: Axe, reponsesChoix: Map<String, Int>, nomChien: String): PlanAction {
        val aFaire = mutableListOf<String>()
        val aEviter = mutableListOf<String>()
        val aObserver = mutableListOf<String>()
        when (axe) {
            Axe.ATTACHEMENT -> {
                aFaire += tr("Réduire la charge émotionnelle autour des départs et des retours.", "Reduce the emotional intensity around departures and returns.", "Die emotionale Anspannung rund um das Weggehen und Wiederkommen verringern.", "Reducir la carga emocional de las salidas y los regresos.")
                aFaire += tr("Proposer progressivement de petits moments d'autonomie dans des situations faciles.", "Gradually introduce small moments of independence in easy situations.", "Nach und nach kleine Momente der Selbstständigkeit in einfachen Situationen anbieten.", "Proponer poco a poco pequeños momentos de autonomía en situaciones fáciles.")
                aFaire += tr("Commencer par des absences très courtes et maîtrisées.", "Start with very short, controlled absences.", "Mit sehr kurzen und kontrollierten Abwesenheiten beginnen.", "Empezar con ausencias muy cortas y controladas.")
                aEviter += tr("Les rituels de départ ou de retrouvailles très marqués.", "Very emotional goodbyes or greetings.", "Sehr emotionale Abschiede oder Begrüßungen.", "Las despedidas o los reencuentros muy efusivos.")
                aEviter += tr("Les absences trop longues ou trop difficiles d'emblée.", "Absences that are too long or too difficult from the start.", "Zu lange oder von Anfang an zu schwierige Abwesenheiten.", "Las ausencias demasiado largas o difíciles desde el principio.")
                aEviter += tr("Les réactions émotionnelles face aux manifestations liées à l'absence.", "Reacting emotionally to signs of distress linked to your absence.", "Emotional auf Stressanzeichen reagieren, die mit Ihrer Abwesenheit zusammenhängen.", "Reaccionar emocionalmente ante las señales de malestar relacionadas con tu ausencia.")
                aObserver += tr("Le moment précis où la tension apparaît.", "The exact moment when tension appears.", "Den genauen Moment, in dem die Anspannung auftritt.", "El momento exacto en que aparece la tensión.")
                aObserver += tr("La capacité du chien à se poser seul dans les moments neutres.", "The dog's ability to settle alone during neutral moments.", "Die Fähigkeit des Hundes, in neutralen Momenten allein zur Ruhe zu kommen.", "La capacidad del perro para tranquilizarse solo en momentos neutros.")
                aObserver += tr("L'évolution lorsque les interactions deviennent plus prévisibles.", "Progress when interactions become more predictable.", "Die Entwicklung, wenn die Interaktionen vorhersehbarer werden.", "La evolución cuando las interacciones se vuelven más predecibles.")
            }
            Axe.PEUR -> {
                aFaire += tr("Travailler à distance suffisante pour que le chien reste encore calme.", "Work at enough distance for the dog to remain calm.", "Mit so viel Abstand arbeiten, dass der Hund noch ruhig bleibt.", "Trabajar a una distancia suficiente para que el perro siga tranquilo.")
                aFaire += tr("Laisser le chien observer sans le contraindre.", "Let the dog observe without forcing them.", "Ihren Hund beobachten lassen, ohne Zwang auszuüben.", "Dejar que el perro observe sin obligarlo.")
                aFaire += tr("Créer des expériences positives dans des contextes maîtrisés.", "Create positive experiences in controlled conditions.", "Positive Erfahrungen in kontrollierten Situationen schaffen.", "Crear experiencias positivas en contextos controlados.")
                aEviter += tr("Forcer le chien à affronter ce qui l'inquiète.", "Forcing the dog to face what worries them.", "Ihren Hund zwingen, sich dem zu stellen, was beunruhigend wirkt.", "Obligar al perro a enfrentarse a lo que le preocupa.")
                aEviter += tr("Réduire trop vite la distance.", "Reducing the distance too quickly.", "Den Abstand zu schnell verringern.", "Reducir la distancia demasiado rápido.")
                aEviter += tr("Maintenir le chien dans une situation où il est déjà en difficulté.", "Keeping the dog in a situation where they are already struggling.", "Ihren Hund in einer Situation halten, die bereits überfordernd ist.", "Mantener al perro en una situación en la que ya tiene dificultades.")
                aObserver += tr("La distance à laquelle la tension apparaît.", "The distance at which tension appears.", "Den Abstand, ab dem die Anspannung auftritt.", "La distancia a la que aparece la tensión.")
                aObserver += tr("Les signaux précoces de stress.", "Early stress signals.", "Frühe Stresssignale.", "Las primeras señales de estrés.")
                aObserver += tr("Les contextes dans lesquels il reste à l'aise.", "The contexts in which the dog remains comfortable.", "Die Situationen, in denen Ihr Hund entspannt bleibt.", "Los contextos en los que se siente cómodo.")
            }
            Axe.IMPULSIVITE -> {
                aFaire += tr("Structurer les interactions avec des séquences courtes et des pauses.", "Structure interactions with short sequences and pauses.", "Die Interaktionen mit kurzen Abschnitten und Pausen strukturieren.", "Estructurar las interacciones con secuencias cortas y pausas.")
                aFaire += tr("Interrompre calmement les situations où l'excitation monte trop.", "Calmly interrupt situations where excitement rises too high.", "Situationen, in denen die Erregung zu stark steigt, ruhig unterbrechen.", "Interrumpir con calma las situaciones en las que la excitación sube demasiado.")
                aFaire += tr("Valoriser davantage les moments de calme.", "Reward calm moments more.", "Ruhige Momente stärker belohnen.", "Valorar más los momentos de calma.")
                aEviter += tr("Les interactions trop longues ou trop stimulantes.", "Interactions that are too long or too stimulating.", "Zu lange oder zu aufregende Interaktionen.", "Las interacciones demasiado largas o demasiado estimulantes.")
                aEviter += tr("Répondre à l'excitation par plus d'excitation.", "Responding to excitement with more excitement.", "Auf Erregung mit noch mehr Erregung reagieren.", "Responder a la excitación con más excitación.")
                aEviter += tr("Attendre le débordement complet avant d'agir.", "Waiting until the dog completely boils over before acting.", "Warten, bis der Hund völlig überdreht ist, bevor man handelt.", "Esperar a que se desborde por completo antes de actuar.")
                aObserver += tr("La rapidité de montée en excitation.", "The speed at which excitement escalates.", "Wie schnell die Erregung steigt.", "La rapidez con la que sube la excitación.")
                aObserver += tr("Le temps nécessaire pour retrouver le calme.", "The time needed to return to calm.", "Die Zeit, die Ihr Hund braucht, um wieder zur Ruhe zu finden.", "El tiempo que necesita para recuperar la calma.")
                aObserver += tr("Les situations qui déclenchent le plus vite les débordements.", "The situations that trigger outbursts most quickly.", "Die Situationen, die am schnellsten zum Überdrehen führen.", "Las situaciones que desencadenan antes los desbordes.")
            }
            Axe.REACTIVITE -> {
                aFaire += tr("Augmenter la distance avec les déclencheurs pour rester dans une zone gérable.", "Increase distance from triggers to stay in a manageable zone.", "Den Abstand zu den Auslösern vergrößern, um in einem noch bewältigbaren Bereich zu bleiben.", "Aumentar la distancia con los desencadenantes para mantenerse en una zona manejable.")
                aFaire += tr("Choisir des environnements plus faciles.", "Choose easier environments.", "Einfachere Umgebungen wählen.", "Elegir entornos más fáciles.")
                aFaire += tr("Travailler dans des situations où le chien peut encore observer sans réagir.", "Work in situations where the dog can still observe without reacting.", "In Situationen arbeiten, in denen der Hund noch beobachten kann, ohne zu reagieren.", "Trabajar en situaciones en las que el perro todavía puede observar sin reaccionar.")
                aEviter += tr("Les confrontations directes ou trop rapprochées.", "Head-on or overly close encounters.", "Direkte oder zu nahe Konfrontationen.", "Los enfrentamientos directos o demasiado cercanos.")
                aEviter += tr("Les situations que le chien ne peut pas gérer.", "Situations the dog cannot manage.", "Situationen, die der Hund nicht bewältigen kann.", "Las situaciones que el perro no puede manejar.")
                aEviter += tr("Insister une fois la réaction enclenchée.", "Pushing on once the reaction has started.", "Beharren, wenn die Reaktion bereits ausgelöst ist.", "Insistir una vez que la reacción se ha desencadenado.")
                aObserver += tr("Les déclencheurs précis et leur intensité.", "The specific triggers and their intensity.", "Die genauen Auslöser und ihre Intensität.", "Los desencadenantes concretos y su intensidad.")
                aObserver += tr("La distance à laquelle le chien bascule.", "The distance at which the dog loses control.", "Den Abstand, ab dem der Hund die Fassung verliert.", "La distancia a la que el perro pierde el control.")
                aObserver += tr("Les signaux annonciateurs juste avant la réaction.", "Warning signals just before the reaction.", "Die Warnsignale kurz vor der Reaktion.", "Las señales de aviso justo antes de la reacción.")
            }
        }
        if (reponsesChoix["signe_physique"] == 2 || reponsesChoix["signe_physique"] == 3)
            aFaire += tr("Prévoir un avis vétérinaire pour écarter une cause physique associée.", "Plan a vet visit to rule out an associated physical cause.", "Einen Tierarzt aufsuchen, um eine begleitende körperliche Ursache auszuschließen.", "Pedir la opinión de un veterinario para descartar una causa física asociada.")
        return PlanAction(aFaire.distinct().take(3), aEviter.distinct().take(3), aObserver.distinct().take(3))
    }

    fun genererMessageAide(reponsesChoix: Map<String, Int>, contexte: ContexteAnalyse, niveauSituation: NiveauSituation, nomChien: String): String? {
        val nom = nomChienAffiche(nomChien)
        return when {
            morsurePesante(reponsesChoix) && reponsesChoix["cible_agression"] == 1 -> tr("Une morsure envers un autre animal a été signalée. Cela évoque souvent un manque de sociabilisation ou une cohabitation à reprendre autrement — un comportementaliste canin peut vous aider à reconstruire une présentation plus progressive et sécurisée entre les animaux.", "A bite toward another animal has been reported. This often points to a lack of sociability with other animals or to a living arrangement between the animals that needs a fresh start — a dog behavior consultant can help you rebuild a safer, more gradual introduction between them.", "Es wurde ein Biss gegenüber einem anderen Tier gemeldet. Das deutet oft auf mangelnde Verträglichkeit mit anderen Tieren oder ein Zusammenleben hin, das neu aufgebaut werden sollte – eine Fachperson für Hundeverhalten kann Ihnen helfen, eine schrittweisere und sicherere Zusammenführung der Tiere zu gestalten.", "Se ha registrado una mordedura a otro animal. A menudo esto indica una falta de sociabilidad con otros animales o una convivencia que hay que replantear: un especialista en comportamiento canino puede ayudarte a reconstruir una presentación más progresiva y segura entre los animales.")
            morsurePesante(reponsesChoix) -> tr("Le fait qu'il y ait déjà eu morsure envers une personne justifie de ne pas rester seul avec cette situation. Un accompagnement professionnel individualisé est recommandé pour $nom.", "The fact that there has already been a bite toward a person means this situation should not be handled alone. Individual professional support is recommended for $nom.", "Da es bereits einen Biss gegenüber einem Menschen gab, sollten Sie mit dieser Situation nicht allein bleiben. $nom sollte individuell professionell begleitet werden.", "El hecho de que ya haya habido una mordedura a una persona justifica no afrontar esta situación en solitario. Se recomienda un acompañamiento profesional individualizado para $nom.")
            morsureAncienneIsolee(reponsesChoix) -> tr("Une morsure ancienne et isolée a été signalée : restez simplement attentif aux situations qui l'avaient provoquée.", "An old, isolated bite has been reported: simply stay attentive to the situations that triggered it.", "Ein alter, einmaliger Biss wurde gemeldet: Achten Sie einfach auf die Situationen, die ihn ausgelöst hatten.", "Se ha registrado una mordedura antigua y aislada: simplemente presta atención a las situaciones que la provocaron.")
            reponsesChoix["age"] == 3 && (reponsesChoix["senior_desorientation"] == 2 || reponsesChoix["senior_vocalise_nocturne"] == 2) -> tr("Compte tenu de l'âge de $nom et des signes décrits, un bilan vétérinaire est recommandé en priorité pour écarter ou confirmer un déclin cognitif lié à l'âge avant d'envisager une approche comportementale.", "Given $nom's age and the signs described, a veterinary check-up is recommended as a priority to rule out or confirm age-related cognitive decline before considering a behavioral approach.", "$nom ist bereits älter: Angesichts der beschriebenen Anzeichen wird vorrangig eine tierärztliche Untersuchung empfohlen, um einen altersbedingten kognitiven Abbau auszuschließen oder zu bestätigen, bevor an einen verhaltensbezogenen Ansatz gedacht wird.", "Teniendo en cuenta la edad de $nom y los signos descritos, se recomienda en primer lugar una revisión veterinaria para descartar o confirmar un deterioro cognitivo asociado a la edad antes de plantear un enfoque de comportamiento.")
            reponsesChoix["age"] == 0 && reponsesChoix["proprete_type"] != null -> tr("Ne consultez que si l'apprentissage de la propreté semble anormalement long à se mettre en place au-delà de quelques mois, ou si vous remarquez de la douleur, du sang, ou des efforts inhabituels quand $nom fait ses besoins.", "Only consult a vet if house-training is still unusually slow after a few months, or if you notice pain, blood or straining when $nom relieves themselves.", "Suchen Sie nur dann einen Tierarzt auf, wenn die Stubenreinheit über einige Monate hinaus ungewöhnlich lange braucht oder wenn Sie Schmerzen, Blut oder ungewöhnliches Pressen bemerken, wenn $nom sich löst.", "Solo consulta al veterinario si el aprendizaje parece anormalmente lento después de unos meses, o si notas dolor, sangre o esfuerzos inusuales cuando $nom hace sus necesidades.")
            reponsesChoix["marquage_habitude_post_sterilisation"] == 0 -> tr("Ce marquage est devenu une habitude acquise plutôt qu'un comportement hormonal — un comportementaliste canin peut aider $nom à désapprendre ce geste précis, ce qui prend souvent plus de temps qu'un marquage lié au stress ou aux hormones.", "This marking has become a learned habit rather than a hormonal behavior — a dog behavior consultant can help $nom unlearn this specific behavior, which often takes longer than addressing stress- or hormone-related marking.", "Diese Markierung ist eher zu einer erlernten Gewohnheit als zu einem hormonellen Verhalten geworden – $nom kann mit Hilfe einer Fachperson für Hundeverhalten lernen, dieses Verhalten zu verlernen, was oft länger dauert als bei einer stress- oder hormonbedingten Markierung.", "Este marcaje se ha convertido en un hábito adquirido más que en un comportamiento hormonal: un especialista en comportamiento canino puede ayudar a $nom a desaprender este gesto concreto, algo que suele llevar más tiempo que un marcaje relacionado con el estrés o las hormonas.")
            estMaleEntier(reponsesChoix) && reponsesChoix["age"] != 0 && (reponsesChoix["proprete_type"] == 0 || reponsesChoix["proprete_type"] == 2) -> tr("Si le marquage est confirmé, une visite vétérinaire reste utile pour écarter une cause urinaire ou prostatique et discuter de la stérilisation comme option pour $nom.", "If marking is confirmed, a vet visit can still be useful to rule out a urinary or prostate cause and to discuss neutering as an option for $nom.", "Wenn sich die Markierung bestätigt, bleibt ein Tierarztbesuch sinnvoll, um eine Harnwegs- oder Prostataursache auszuschließen dabei kann auch besprochen werden, ob $nom kastriert werden sollte.", "Si se confirma el marcaje, sigue siendo útil una visita al veterinario para descartar una causa urinaria o de próstata y hablar de la esterilización como opción para $nom.")
            reponsesChoix["proprete_type"] == 0 || reponsesChoix["proprete_type"] == 2 -> tr("Un bilan vétérinaire est recommandé en priorité pour $nom pour écarter une infection urinaire, des calculs ou une incontinence avant d'envisager une approche comportementale.", "A veterinary check-up is recommended as a priority for $nom to rule out a urinary infection, bladder stones or incontinence before considering a behavioral approach.", "$nom sollte vorrangig tierärztlich untersucht werden, um eine Harnwegsinfektion, Blasensteine oder Inkontinenz auszuschließen, bevor an einen verhaltensbezogenen Ansatz gedacht wird.", "Se recomienda en primer lugar una revisión veterinaria para $nom con el fin de descartar una infección urinaria, cálculos o incontinencia antes de plantear un enfoque de comportamiento.")
            contexte.physique >= 4 -> tr("Certains éléments font penser qu'une gêne, une douleur ou une composante physique pourrait participer au problème. Un avis vétérinaire est recommandé pour $nom.", "Some signs suggest that discomfort, pain or a physical component may be contributing to the problem. A vet's opinion is recommended for $nom.", "Einige Anzeichen lassen vermuten, dass ein Unwohlsein, ein Schmerz oder eine körperliche Ursache zum Problem beitragen könnte. $nom sollte tierärztlich untersucht werden.", "Algunos indicios hacen pensar que una molestia, un dolor o un componente físico podría estar influyendo en el problema. Se recomienda la opinión de un veterinario para $nom.")
            reponsesChoix["apparition"] == 1 -> tr("Lorsque des comportements apparaissent brutalement, il est prudent d'écarter d'abord une cause médicale. Un point vétérinaire peut être utile pour $nom.", "When behaviors appear suddenly, it is wise to first rule out a medical cause. A vet check-up may be useful for $nom.", "Wenn Verhaltensweisen plötzlich auftreten, ist es ratsam, zuerst eine medizinische Ursache auszuschließen. Ein Tierarztbesuch kann sinnvoll sein, damit $nom untersucht wird.", "Cuando los comportamientos aparecen de golpe, es prudente descartar primero una causa médica. Una revisión veterinaria puede ser útil para $nom.")
            niveauSituation == NiveauSituation.SENSIBLE -> tr("Au vu des réponses, la situation mérite un regard professionnel afin d'éviter qu'elle ne se fixe ou ne s'aggrave.", "Based on the responses, the situation warrants a professional's opinion to prevent it from becoming entrenched or worsening.", "Angesichts der Antworten sollte sich eine Fachperson die Situation ansehen, damit sie sich nicht festsetzt oder verschlimmert.", "A la vista de las respuestas, la situación merece la mirada de un profesional para evitar que se consolide o empeore.")
            else -> null
        }
    }

    fun detecterFacteursAggravants(reponsesChoix: Map<String, Int>, contexte: ContexteAnalyse, peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): List<String> {
        val facteurs = mutableListOf<String>()
        if (reponsesChoix["apparition"] == 1) facteurs += tr("Apparition brutale", "Sudden onset", "Plötzliches Auftreten", "Aparición repentina")
        if (reponsesChoix["evolution_probleme"] == 2) facteurs += tr("Comportement en aggravation", "Worsening behavior", "Verhalten verschlimmert sich", "Comportamiento que empeora")
        if (reponsesChoix["intensite_probleme"] == 3) facteurs += tr("Intensité très forte", "Very high intensity", "Sehr hohe Intensität", "Intensidad muy fuerte")
        if (reponsesChoix["generalisation_probleme"] == 2) facteurs += tr("Présence dans de nombreuses situations", "Present in many situations", "Tritt in vielen Situationen auf", "Presente en muchas situaciones")
        if (contexte.physique >= 4) facteurs += tr("Suspicion de gêne ou cause physique", "Suspected discomfort or physical cause", "Verdacht auf Unwohlsein oder körperliche Ursache", "Sospecha de molestia o causa física")
        if (maxOf(peur, attachement, impulsivite, reactivite) >= 75) facteurs += tr("Niveau élevé sur au moins un axe", "High level in at least one area", "Hoher Wert in mindestens einem Bereich", "Nivel alto en al menos un eje")
        if (estMaleEntier(reponsesChoix) && reactivite >= 50) facteurs += tr("Mâle entier avec réactivité marquée", "Intact male with marked reactivity", "Unkastrierter Rüde mit ausgeprägter Reaktivität", "Macho sin esterilizar con reactividad marcada")
        return facteurs.distinct()
    }

    fun detecterFacteursProtecteurs(reponsesChoix: Map<String, Int>, contexte: ContexteAnalyse): List<String> {
        val facteurs = mutableListOf<String>()
        if (reponsesChoix["evolution_probleme"] == 0) facteurs += tr("Une amélioration semble déjà présente", "Some improvement already seems to be happening", "Eine Verbesserung scheint bereits eingetreten zu sein", "Parece que ya hay una mejoría")
        if (reponsesChoix["frequence_probleme"] == 0) facteurs += tr("Le comportement reste peu fréquent", "The behavior remains infrequent", "Das Verhalten tritt eher selten auf", "El comportamiento sigue siendo poco frecuente")
        if (reponsesChoix["intensite_probleme"] == 0 || reponsesChoix["intensite_probleme"] == 1) facteurs += tr("L'intensité reste encore contenue", "Intensity remains contained", "Die Intensität bleibt noch begrenzt", "La intensidad todavía es contenida")
        if (reponsesChoix["generalisation_probleme"] == 0) facteurs += tr("Le problème semble limité à des contextes précis", "The problem seems limited to specific contexts", "Das Problem scheint auf bestimmte Situationen beschränkt zu sein", "El problema parece limitado a contextos concretos")
        if (contexte.scoreContexte <= 3) facteurs += tr("Le contexte global ne suggère pas une situation fortement dégradée", "The overall context does not suggest a seriously deteriorated situation", "Die Gesamtsituation deutet nicht auf eine stark verschlechterte Lage hin", "El contexto general no sugiere una situación muy deteriorada")
        if (estSterilise(reponsesChoix)) facteurs += tr("Chien stérilisé — facteur stabilisant possible", "Neutered/spayed dog — possible stabilizing factor", "Kastration – möglicher stabilisierender Faktor", "Perro esterilizado: posible factor estabilizador")
        return facteurs.distinct()
    }

    fun detecterHypothesePrincipale(reponsesChoix: Map<String, Int>, peur: Int, attachement: Int, impulsivite: Int, reactivite: Int, contexte: ContexteAnalyse): String {
        return when {
            contexte.physique >= 4 -> tr("Les éléments recueillis invitent d'abord à écarter une composante physique avant d'aller plus loin dans l'interprétation comportementale.", "The information collected suggests first ruling out a physical component before going any further in interpreting the behavior.", "Die gesammelten Angaben legen nahe, zuerst eine körperliche Ursache auszuschließen, bevor man die Verhaltensdeutung weiterführt.", "La información recopilada invita primero a descartar un componente físico antes de seguir con la interpretación del comportamiento.")
            reponsesChoix["age"] == 3 && (reponsesChoix["senior_desorientation"] == 2 || reponsesChoix["senior_vocalise_nocturne"] == 2) -> tr("Certains signes (désorientation, vocalises nocturnes inexpliquées) peuvent évoquer un déclin cognitif lié à l'âge plutôt qu'un souci purement comportemental.", "Some signs (disorientation, unexplained vocalizing at night) may suggest age-related cognitive changes rather than a purely behavioral issue.", "Manche Anzeichen (Orientierungslosigkeit, unerklärliches nächtliches Bellen oder Winseln) können eher auf einen altersbedingten kognitiven Abbau hinweisen als auf ein reines Verhaltensproblem.", "Algunos signos (desorientación, vocalizaciones nocturnas sin explicación) pueden sugerir un deterioro cognitivo asociado a la edad más que un problema puramente de comportamiento.")
            reponsesChoix["age"] == 0 && reponsesChoix["proprete_type"] != null -> tr("À moins d'un an, cette malpropreté reflète le plus probablement un apprentissage de la propreté encore en cours plutôt qu'un souci comportemental à corriger.", "Under one year old, this house-soiling most likely reflects house-training still in progress rather than a behavioral issue to correct.", "Unter einem Jahr spiegelt diese Unsauberkeit höchstwahrscheinlich eine noch laufende Erziehung zur Stubenreinheit wider und kein Verhaltensproblem, das korrigiert werden muss.", "Antes del año de edad, hacer sus necesidades dentro de casa refleja muy probablemente un aprendizaje todavía en curso, más que un problema de comportamiento que haya que corregir.")
            reponsesChoix["marquage_habitude_post_sterilisation"] == 0 -> tr("Ce marquage semble avoir débuté avant la stérilisation et s'est transformé depuis en habitude acquise plutôt qu'en comportement hormonal.", "This marking seems to have started before neutering/spaying and has since become a learned habit rather than a hormonal behavior.", "Diese Markierung scheint vor der Kastration begonnen zu haben und hat sich seitdem eher zu einer erlernten Gewohnheit als zu einem hormonellen Verhalten entwickelt.", "Este marcaje parece haber empezado antes de la esterilización y desde entonces se ha convertido en un hábito adquirido más que en un comportamiento hormonal.")
            estMaleEntier(reponsesChoix) && reponsesChoix["age"] != 0 && (reponsesChoix["proprete_type"] == 0 || reponsesChoix["proprete_type"] == 2) -> tr("Chez un mâle entier, cette malpropreté peut correspondre à du marquage territorial plutôt qu'à une malpropreté classique.", "In an intact male, this house-soiling may be territorial marking rather than ordinary house-soiling.", "Bei einem unkastrierten Rüden kann diese Unsauberkeit eher eine Reviermarkierung sein als gewöhnliche Unsauberkeit.", "En un macho sin esterilizar, orinar dentro de casa puede corresponder a un marcaje territorial más que a un problema de control.")
            reponsesChoix["proprete_type"] == 0 || reponsesChoix["proprete_type"] == 2 -> tr("Puisque cette malpropreté concerne de l'urine, une cause médicale doit d'abord être écartée avec un vétérinaire.", "Since this house-soiling involves urine, a medical cause should be ruled out first with a veterinarian.", "Da diese Unsauberkeit Urin betrifft, sollte zuerst mit einem Tierarzt eine medizinische Ursache ausgeschlossen werden.", "Como se trata de orina, primero hay que descartar una causa médica con un veterinario.")
            attachement >= 60 && reponsesChoix["vecu_absence"] == 2 -> tr("Les réponses peuvent évoquer une difficulté autour de la gestion de la séparation et de l'absence.", "The responses may suggest difficulty coping with separation and absence.", "Die Antworten können auf Schwierigkeiten im Umgang mit Trennung und Abwesenheit hindeuten.", "Las respuestas pueden sugerir una dificultad para manejar la separación y la ausencia.")
            peur >= 60 && reactivite >= 60 -> tr("Les éléments recueillis suggèrent une sensibilité émotionnelle associée à des réactions marquées face à l'environnement.", "The information collected suggests emotional sensitivity combined with marked reactions to the environment.", "Die gesammelten Angaben deuten auf eine emotionale Sensibilität hin, verbunden mit deutlichen Reaktionen auf die Umgebung.", "La información recopilada sugiere una sensibilidad emocional unida a reacciones marcadas ante el entorno.")
            impulsivite >= 60 && reponsesChoix["regulation_excitation"] == 2 -> tr("Les réponses orientent vers une difficulté possible dans la régulation émotionnelle, avec des montées en excitation rapides.", "The responses point toward a possible difficulty in emotional regulation, with rapid escalations in excitement.", "Die Antworten deuten auf mögliche Schwierigkeiten bei der emotionalen Regulation hin, mit schnellen Anstiegen der Erregung.", "Las respuestas apuntan a una posible dificultad de regulación emocional, con subidas rápidas de excitación.")
            reactivite >= 60 && reponsesChoix["reaction_chiens"] == 2 -> tr("Les réponses peuvent évoquer une réactivité importante dans les interactions avec les autres chiens.", "The responses may suggest significant reactivity in interactions with other dogs.", "Die Antworten können auf eine ausgeprägte Reaktivität im Kontakt mit anderen Hunden hindeuten.", "Las respuestas pueden sugerir una reactividad importante en las interacciones con otros perros.")
            reactivite >= 60 && reponsesChoix["reaction_inconnus"] == 2 -> tr("Les réponses peuvent évoquer une réactivité importante face aux personnes inconnues.", "The responses may suggest significant reactivity toward strangers.", "Die Antworten können auf eine ausgeprägte Reaktivität gegenüber fremden Menschen hindeuten.", "Las respuestas pueden sugerir una reactividad importante ante personas desconocidas.")
            peur >= 60 -> tr("Les réponses suggèrent une sensibilité émotionnelle importante. Certains environnements ou situations peuvent être perçus comme plus difficiles à tolérer.", "The responses suggest significant emotional sensitivity. Some environments or situations may be harder to tolerate.", "Die Antworten deuten auf eine hohe emotionale Sensibilität hin. Manche Umgebungen oder Situationen können als schwerer erträglich empfunden werden.", "Las respuestas sugieren una sensibilidad emocional importante. Algunos entornos o situaciones pueden vivirse como más difíciles de tolerar.")
            attachement >= 60 -> tr("Le profil suggère surtout un besoin de proximité important, avec une autonomie émotionnelle qui paraît encore fragile dans certaines situations.", "The profile mainly suggests a strong need for closeness, with emotional independence that still seems fragile in some situations.", "Das Profil deutet vor allem auf ein großes Bedürfnis nach Nähe hin, mit einer emotionalen Selbstständigkeit, die in manchen Situationen noch zerbrechlich wirkt.", "El perfil sugiere sobre todo una gran necesidad de cercanía, con una autonomía emocional que todavía parece frágil en algunas situaciones.")
            impulsivite >= 60 -> tr("Les réponses orientent vers une difficulté possible dans la régulation émotionnelle, avec des montées rapides en excitation.", "The responses point toward a possible difficulty in emotional regulation, with rapid excitement escalations.", "Die Antworten deuten auf mögliche Schwierigkeiten bei der emotionalen Regulation hin, mit schnellen Anstiegen der Erregung.", "Las respuestas apuntan a una posible dificultad de regulación emocional, con subidas rápidas de excitación.")
            reactivite >= 60 -> tr("Les éléments recueillis peuvent correspondre à une réactivité accrue face à certains éléments de son environnement.", "The information collected may correspond to increased reactivity to certain triggers in the environment.", "Die gesammelten Angaben können auf eine erhöhte Reaktivität gegenüber bestimmten Reizen in der Umgebung hindeuten.", "La información recopilada puede corresponder a una mayor reactividad ante algunos estímulos de su entorno.")
            else -> tr("Aucune hypothèse dominante ne se dégage clairement à partir des réponses. Plusieurs facteurs peuvent être impliqués.", "No dominant hypothesis stands out clearly from the responses. Several factors may be involved.", "Aus den Antworten ergibt sich keine klar vorherrschende Hypothese. Mehrere Faktoren können beteiligt sein.", "Ninguna hipótesis destaca claramente a partir de las respuestas. Pueden estar implicados varios factores.")
        }
    }

    /** Clé stable de l'hypothèse principale, pour pouvoir retraduire l'historique.
     *  Reproduit exactement les conditions de detecterHypothesePrincipale, dans le même ordre. */
    fun cleHypothesePrincipale(reponsesChoix: Map<String, Int>, peur: Int, attachement: Int, impulsivite: Int, reactivite: Int, contexte: ContexteAnalyse): String {
        return when {
            contexte.physique >= 4 -> "physique"
            reponsesChoix["age"] == 3 && (reponsesChoix["senior_desorientation"] == 2 || reponsesChoix["senior_vocalise_nocturne"] == 2) -> "senior_cognitif"
            reponsesChoix["age"] == 0 && reponsesChoix["proprete_type"] != null -> "chiot_proprete"
            reponsesChoix["marquage_habitude_post_sterilisation"] == 0 -> "marquage_habitude"
            estMaleEntier(reponsesChoix) && reponsesChoix["age"] != 0 && (reponsesChoix["proprete_type"] == 0 || reponsesChoix["proprete_type"] == 2) -> "male_entier_marquage"
            reponsesChoix["proprete_type"] == 0 || reponsesChoix["proprete_type"] == 2 -> "urine_medical"
            attachement >= 60 && reponsesChoix["vecu_absence"] == 2 -> "separation"
            peur >= 60 && reactivite >= 60 -> "peur_reactivite"
            impulsivite >= 60 && reponsesChoix["regulation_excitation"] == 2 -> "impulsivite_regulation"
            reactivite >= 60 && reponsesChoix["reaction_chiens"] == 2 -> "reactivite_chiens"
            reactivite >= 60 && reponsesChoix["reaction_inconnus"] == 2 -> "reactivite_inconnus"
            peur >= 60 -> "peur"
            attachement >= 60 -> "attachement"
            impulsivite >= 60 -> "impulsivite"
            reactivite >= 60 -> "reactivite"
            else -> "aucune"
        }
    }

    fun determinerPrioriteAction(reponsesChoix: Map<String, Int>, contexte: ContexteAnalyse, peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): PrioriteAction {
        val maxAxe = maxOf(peur, attachement, impulsivite, reactivite)
        return when {
            morsureForte(reponsesChoix) && reponsesChoix["cible_agression"] == 1 -> PrioriteAction.ELEVEE
            morsureForte(reponsesChoix) -> PrioriteAction.URGENTE
            morsureIntermediaire(reponsesChoix) -> PrioriteAction.ELEVEE
            contexte.physique >= 4 -> PrioriteAction.URGENTE
            reponsesChoix["apparition"] == 1 && reponsesChoix["intensite_probleme"] == 3 -> PrioriteAction.URGENTE
            reponsesChoix["evolution_probleme"] == 2 && (reponsesChoix["generalisation_probleme"] == 2 || reponsesChoix["intensite_probleme"] == 3) -> PrioriteAction.ELEVEE
            contexte.scoreContexte >= 10 -> PrioriteAction.ELEVEE
            maxAxe >= 75 -> PrioriteAction.ELEVEE
            contexte.scoreContexte >= 5 -> PrioriteAction.MODEREE
            maxAxe >= 55 -> PrioriteAction.MODEREE
            else -> PrioriteAction.FAIBLE
        }
    }

    fun construirePrioriteImmediate(reponsesChoix: Map<String, Int>, contexte: ContexteAnalyse, priorite: PrioriteAction, niveauSituation: NiveauSituation, nomChien: String): PrioriteImmediate {
        val nom = nomChienAffiche(nomChien)
        return when {
            morsureForte(reponsesChoix) && reponsesChoix["cible_agression"] == 1 -> PrioriteImmediate(PrioriteAction.ELEVEE,
                tr("Priorité immédiate : reprendre la présentation avec les autres animaux", "Immediate priority: rework the introduction with other animals", "Sofortige Priorität: die Zusammenführung mit den anderen Tieren neu aufbauen", "Prioridad inmediata: replantear la presentación con los otros animales"),
                tr("Comme il y a déjà eu morsure envers un autre animal, la cohabitation doit être reprise calmement pour $nom.", "Since there has already been a bite toward another animal, living together needs to be rebuilt calmly for $nom.", "Da es bereits einen Biss gegenüber einem anderen Tier gab, sollte $nom in Ruhe wieder an das Zusammenleben mit den anderen Tieren herangeführt werden.", "Como ya ha habido una mordedura a otro animal, la convivencia debe reconstruirse con calma para $nom."),
                trList(listOf("Séparer temporairement les animaux en conflit.", "Envisager un accompagnement par un comportementaliste canin pour une réintroduction progressive."),
                    listOf("Temporarily separate the animals in conflict.", "Consider support from a dog behavior consultant for a gradual reintroduction."),
                    listOf("Die Tiere im Konflikt vorübergehend trennen.", "Eine Begleitung durch eine Fachperson für Hundeverhalten für eine schrittweise Wiederzusammenführung in Betracht ziehen."),
                listOf("Separar temporalmente a los animales en conflicto.", "Considerar el acompañamiento de un especialista en comportamiento canino para una reintroducción progresiva.")))
            morsureForte(reponsesChoix) -> PrioriteImmediate(PrioriteAction.URGENTE,
                tr("Priorité immédiate : sécuriser et se faire accompagner", "Immediate priority: ensure safety and get support", "Sofortige Priorität: absichern und sich begleiten lassen", "Prioridad inmediata: garantizar la seguridad y buscar acompañamiento"),
                tr("Comme il y a déjà eu morsure envers une personne, la situation ne doit pas être banalisée pour $nom.", "As there has already been a bite toward a person, the situation should not be minimized for $nom.", "Da es bereits einen Biss gegenüber einem Menschen gab, befindet sich $nom in einer Situation, die nicht verharmlost werden sollte.", "Como ya ha habido una mordedura a una persona, la situación de $nom no debe tomarse a la ligera."),
                trList(listOf("Éviter les situations à risque.", "Demander rapidement l'aide d'un professionnel du comportement."),
                    listOf("Avoid risky situations.", "Seek professional behavior support quickly."),
                    listOf("Risikosituationen vermeiden.", "Rasch die Hilfe einer Fachperson für Hundeverhalten suchen."),
                listOf("Evitar las situaciones de riesgo.", "Pedir rápidamente la ayuda de un especialista en comportamiento.")))
            contexte.physique >= 4 -> PrioriteImmediate(PrioriteAction.URGENTE,
                tr("Priorité immédiate : écarter une cause physique", "Immediate priority: rule out a physical cause", "Sofortige Priorität: eine körperliche Ursache ausschließen", "Prioridad inmediata: descartar una causa física"),
                tr("Des signes physiques sont signalés chez $nom.", "Physical signs have been reported for $nom.", "$nom zeigt körperliche Anzeichen.", "Se han registrado signos físicos en $nom."),
                trList(listOf("Prendre un avis vétérinaire rapidement.", "Éviter les sollicitations difficiles en attendant."),
                    listOf("Get a vet's opinion quickly.", "Avoid difficult demands in the meantime."),
                    listOf("Rasch tierärztlichen Rat einholen.", "Schwierige Anforderungen in der Zwischenzeit vermeiden."),
                listOf("Consultar rápidamente a un veterinario.", "Evitar las exigencias difíciles mientras tanto.")))
            priorite == PrioriteAction.ELEVEE || niveauSituation == NiveauSituation.SENSIBLE -> PrioriteImmediate(PrioriteAction.ELEVEE,
                tr("Priorité immédiate : agir sans tarder", "Immediate priority: act without delay", "Sofortige Priorität: zügig handeln", "Prioridad inmediata: actuar sin demora"),
                tr("La situation semble suffisamment marquée pour justifier une action rapide pour $nom.", "The situation seems serious enough to warrant quick action for $nom.", "Die Situation scheint ernst genug zu sein, dass rasch gehandelt werden sollte und $nom Unterstützung braucht.", "La situación parece lo bastante marcada como para justificar una acción rápida para $nom."),
                trList(listOf("Alléger les contextes les plus difficiles.", "Envisager un accompagnement professionnel."),
                    listOf("Ease off in the most difficult situations.", "Consider professional support."),
                    listOf("Die schwierigsten Situationen entschärfen.", "Eine professionelle Begleitung in Betracht ziehen."),
                listOf("Reducir la dificultad de las situaciones más exigentes.", "Considerar un acompañamiento profesional.")))
            priorite == PrioriteAction.MODEREE -> PrioriteImmediate(PrioriteAction.MODEREE,
                tr("Priorité immédiate : avancer progressivement", "Immediate priority: move forward gradually", "Sofortige Priorität: schrittweise vorgehen", "Prioridad inmediata: avanzar progresivamente"),
                tr("La situation mérite d'être prise au sérieux pour $nom.", "The situation deserves to be taken seriously for $nom.", "$nom befindet sich in einer Situation, die ernst genommen werden sollte.", "La situación de $nom merece tomarse en serio."),
                trList(listOf("Commencer un travail progressif sur les situations difficiles.", "Observer fréquence et contexte pendant quelques jours."),
                    listOf("Start working gradually on difficult situations.", "Observe frequency and context for a few days."),
                    listOf("Schrittweise an den schwierigen Situationen arbeiten.", "Einige Tage lang Häufigkeit und Kontext beobachten."),
                listOf("Empezar un trabajo progresivo sobre las situaciones difíciles.", "Observar la frecuencia y el contexto durante unos días.")))
            else -> PrioriteImmediate(PrioriteAction.FAIBLE,
                tr("Priorité immédiate : surveiller calmement", "Immediate priority: keep a calm eye on things", "Sofortige Priorität: in Ruhe beobachten", "Prioridad inmediata: observar con calma"),
                tr("Rien ne ressort comme urgent à ce stade pour $nom.", "Nothing stands out as urgent at this stage for $nom.", "$nom wirkt im Moment nicht in einer dringenden Lage.", "Por ahora, nada parece urgente en el caso de $nom."),
                trList(listOf("Continuer l'observation du quotidien.", "Maintenir un cadre stable et prévisible."),
                    listOf("Continue daily observation.", "Maintain a stable and predictable routine."),
                    listOf("Den Alltag weiter beobachten.", "Einen stabilen und vorhersehbaren Rahmen bewahren."),
                listOf("Seguir observando el día a día.", "Mantener un marco estable y predecible.")))
        }
    }

    fun construireExplicationResultat(reponsesChoix: Map<String, Int>, contexte: ContexteAnalyse, peur: Int, attachement: Int, impulsivite: Int, reactivite: Int): ExplicationResultat {
        val raisons = mutableListOf<String>()
        if (reponsesChoix["evolution_probleme"] == 2) raisons += tr("Le comportement semble s'aggraver.", "The behavior seems to be getting worse.", "Das Verhalten scheint sich zu verschlimmern.", "El comportamiento parece estar empeorando.")
        if (reponsesChoix["frequence_probleme"] == 2 || reponsesChoix["frequence_probleme"] == 3) raisons += tr("Le comportement paraît revenir fréquemment.", "The behavior seems to recur frequently.", "Das Verhalten scheint häufig wiederzukehren.", "El comportamiento parece repetirse con frecuencia.")
        if (reponsesChoix["intensite_probleme"] == 2 || reponsesChoix["intensite_probleme"] == 3) raisons += tr("L'intensité décrite paraît importante.", "The described intensity appears significant.", "Die beschriebene Intensität erscheint hoch.", "La intensidad descrita parece importante.")
        if (raisons.isEmpty()) raisons += tr("Les réponses suggèrent surtout quelques points de vigilance.", "The responses mainly suggest a few points to watch.", "Die Antworten deuten vor allem auf einige Punkte hin, die Aufmerksamkeit verdienen.", "Las respuestas sugieren sobre todo algunos puntos a vigilar.")
        return ExplicationResultat(raisons.take(3),
            detecterFacteursAggravants(reponsesChoix, contexte, peur, attachement, impulsivite, reactivite),
            detecterFacteursProtecteurs(reponsesChoix, contexte))
    }

    fun genererSyntheseAvancee(nom: String, hypothese: String, priorite: PrioriteAction, aggravants: List<String>, protecteurs: List<String>): String {
        val intro = when (priorite) {
            PrioriteAction.FAIBLE -> tr("$nom présente un fonctionnement globalement stable avec quelques points de vigilance.", "$nom shows an overall stable profile with a few points to watch.", "$nom zeigt ein insgesamt stabiles Verhalten mit einigen Punkten, die Aufmerksamkeit verdienen.", "$nom presenta un funcionamiento globalmente estable con algunos puntos a vigilar.")
            PrioriteAction.MODEREE -> tr("$nom présente une difficulté réelle qui mérite une approche progressive.", "$nom shows a real difficulty that deserves a gradual approach.", "$nom zeigt eine echte Schwierigkeit, die ein schrittweises Vorgehen verdient.", "$nom presenta una dificultad real que merece un enfoque progresivo.")
            PrioriteAction.ELEVEE -> tr("$nom semble actuellement en difficulté sur un plan suffisamment marqué pour nécessiter une attention active.", "$nom currently seems to be struggling enough to need active attention.", "$nom scheint derzeit so deutliche Schwierigkeiten zu haben, dass aktive Aufmerksamkeit nötig ist.", "$nom parece tener actualmente una dificultad lo bastante marcada como para necesitar una atención activa.")
            PrioriteAction.URGENTE -> tr("$nom présente des éléments qui justifient une attention rapide.", "$nom shows signs that warrant prompt attention.", "$nom zeigt Anzeichen, die zeitnahe Aufmerksamkeit rechtfertigen.", "$nom presenta elementos que justifican una atención rápida.")
        }
        val hypotheseLabel = tr("Hypothèse de lecture : $hypothese", "Working hypothesis: $hypothese", "Arbeitshypothese: $hypothese", "Hipótesis de trabajo: $hypothese")
        val aggr = if (aggravants.isNotEmpty())
            tr("Les éléments qui majorent possiblement la situation sont : ${aggravants.joinToString(", ")}.",
                "Elements possibly worsening the situation: ${aggravants.joinToString(", ")}.",
                "Folgende Punkte könnten die Situation verschärfen: ${aggravants.joinToString(", ")}.",
                "Elementos que podrían agravar la situación: ${aggravants.joinToString(", ")}.")
        else ""
        val prot = if (protecteurs.isNotEmpty())
            tr("Les éléments plutôt favorables à ce stade sont : ${protecteurs.joinToString(", ")}.",
                "Factors currently working in your dog's favor: ${protecteurs.joinToString(", ")}.",
                "Folgende Punkte sind derzeit eher günstig: ${protecteurs.joinToString(", ")}.",
                "Elementos que por ahora juegan a favor de tu perro: ${protecteurs.joinToString(", ")}.")
        else ""
        return listOf(intro, hypotheseLabel, aggr, prot).filter { it.isNotBlank() }.joinToString("\n\n")
    }

    fun genererOriginesPossibles(
        nomChien: String, axe: Axe,
        peur: Int, attachement: Int, impulsivite: Int, reactivite: Int,
        reponsesChoix: Map<String, Int>
    ): String {
        val nom = nomChienAffiche(nomChien)
        val maxAxe = maxOf(peur, attachement, impulsivite, reactivite)
        if (maxAxe <= 30) return tr("$nom semble évoluer dans un équilibre global satisfaisant. Aucune origine comportementale particulière ne ressort à ce stade.", "$nom seems to be in a good overall balance. No particular behavioral cause stands out at this stage.", "$nom scheint sich insgesamt in einem zufriedenstellenden Gleichgewicht zu befinden. Zum jetzigen Zeitpunkt zeigt sich keine besondere verhaltensbezogene Ursache.", "$nom parece mantener un equilibrio general satisfactorio. Por ahora no destaca ningún origen de comportamiento en particular.")

        return when (axe) {
            Axe.PEUR -> buildString {
                when (appLang()) {
                    AppLang.EN -> {
                        append("$nom's emotional sensitivity may have several origins. ")
                        append("Limited early socialization — few varied exposures during the first weeks of life — is often involved. ")
                        append("Past negative experiences, even isolated ones, can also leave a lasting mark on how a dog perceives their environment. ")
                        if (estMaleEntier(reponsesChoix)) append("In an intact male, hormonal levels can sometimes amplify alertness and cautious reactions. ")
                        if (reponsesChoix["age"] == 0) append("Under one year, sensitivity is often more pronounced: the dog is still finding their bearings. ")
                        append("In some cases, a genetic predisposition also plays a role, regardless of experience.")
                    }
                    AppLang.DE -> {
                        append("Die emotionale Sensibilität, die $nom zeigt, kann mehrere Ursachen haben. ")
                        append("Oft spielt eine eingeschränkte frühe Sozialisierung eine Rolle – wenig abwechslungsreiche Erfahrungen in den ersten Lebenswochen. ")
                        append("Frühere negative Erlebnisse, selbst einzelne, können ebenfalls dauerhaft prägen, wie ein Hund die Umgebung wahrnimmt. ")
                        if (estMaleEntier(reponsesChoix)) append("Bei einem unkastrierten Rüden kann der Hormonspiegel die Wachsamkeit und vorsichtige Reaktionen manchmal verstärken. ")
                        if (reponsesChoix["age"] == 0) append("Unter einem Jahr ist die Sensibilität oft ausgeprägter: Ihr Hund baut noch Orientierungspunkte auf. ")
                        append("In manchen Fällen spielt auch eine genetische Veranlagung eine Rolle, unabhängig vom Erlebten.")
                    }
                    AppLang.ES -> {
                        append("La sensibilidad emocional de $nom puede tener varios orígenes. ")
                        append("Con frecuencia influye una socialización temprana limitada: pocas experiencias variadas durante las primeras semanas de vida. ")
                        append("Las experiencias negativas pasadas, incluso aisladas, también pueden dejar una huella duradera en la forma en que un perro percibe su entorno. ")
                        if (estMaleEntier(reponsesChoix)) append("En un macho sin esterilizar, el nivel hormonal a veces puede amplificar la vigilancia y las reacciones de prudencia. ")
                        if (reponsesChoix["age"] == 0) append("Antes del año de edad, la sensibilidad suele ser más marcada: el perro todavía está construyendo sus referencias. ")
                        append("En algunos casos, una predisposición genética también influye, independientemente de lo vivido.")
                    }
                    AppLang.FR -> {
                        append("La sensibilité émotionnelle de $nom peut avoir plusieurs origines. ")
                        append("Une socialisation précoce limitée — peu d'expositions variées pendant les premières semaines de vie — est souvent impliquée. ")
                        append("Des expériences négatives passées, même ponctuelles, peuvent aussi laisser une empreinte durable sur la façon dont un chien perçoit son environnement. ")
                        if (estMaleEntier(reponsesChoix)) append("Chez un mâle entier, le niveau hormonal peut parfois amplifier la vigilance et les réactions de prudence. ")
                        if (reponsesChoix["age"] == 0) append("À moins d'un an, la sensibilité est souvent plus marquée : le chien est encore en train de construire ses repères. ")
                        append("Dans certains cas, une prédisposition génétique joue également un rôle, indépendamment du vécu.")
                    }
                }
            }
            Axe.ATTACHEMENT -> buildString {
                when (appLang()) {
                    AppLang.EN -> {
                        append("$nom's strong need for closeness can be explained in several ways. ")
                        append("Too-early weaning or a difficult separation during the first weeks of life can weaken the building of emotional independence. ")
                        append("A very close-knit environment — where the dog was rarely exposed to moments alone — can also reinforce this need. ")
                        if (reponsesChoix["suit_partout"] == 2) append("Constantly following their human can be both a symptom and a factor that maintains this relational dependency. ")
                        append("This type of profile is not a matter of character or whim: it often reflects a genuine difficulty finding inner security when the reassuring presence isn't there.")
                    }
                    AppLang.DE -> {
                        append("$nom hat ein großes Bedürfnis nach Nähe, das sich auf verschiedene Weise erklären lässt. ")
                        append("Eine zu frühe Trennung von der Mutter oder eine schwierige Trennung in den ersten Lebenswochen kann den Aufbau emotionaler Selbstständigkeit schwächen. ")
                        append("Ein sehr enges Umfeld – in dem der Hund selten Momente allein erlebt hat – kann dieses Bedürfnis ebenfalls verstärken. ")
                        if (reponsesChoix["suit_partout"] == 2) append("Ihnen ständig zu folgen, kann zugleich ein Anzeichen und ein Faktor sein, der diese Abhängigkeit in der Beziehung aufrechterhält. ")
                        append("Ein solches Profil ist keine Frage des Charakters oder einer Laune: Oft spiegelt es eine echte Schwierigkeit wider, inneren Halt zu finden, wenn die beruhigende Anwesenheit fehlt.")
                    }
                    AppLang.ES -> {
                        append("La gran necesidad de cercanía de $nom puede explicarse de varias maneras. ")
                        append("Un destete demasiado temprano o una separación difícil durante las primeras semanas de vida puede debilitar la construcción de la autonomía emocional. ")
                        append("Un entorno muy fusional, en el que el perro rara vez ha pasado momentos solo, también puede reforzar esta necesidad. ")
                        if (reponsesChoix["suit_partout"] == 2) append("Seguir constantemente a su humano puede ser a la vez un síntoma y un factor que mantiene esta dependencia afectiva. ")
                        append("Este tipo de perfil no es una cuestión de carácter ni de capricho: a menudo refleja una verdadera dificultad para encontrar seguridad interior cuando falta la presencia que lo tranquiliza.")
                    }
                    AppLang.FR -> {
                        append("Le besoin de proximité important de $nom peut s'expliquer de plusieurs façons. ")
                        append("Un sevrage trop précoce ou une séparation difficile dans les premières semaines de vie peut fragiliser la construction de l'autonomie émotionnelle. ")
                        append("Un environnement très fusionnel — où le chien a rarement été exposé à des moments seul — peut aussi renforcer ce besoin. ")
                        if (reponsesChoix["suit_partout"] == 2) append("Le fait de suivre constamment son humain peut être à la fois un symptôme et un facteur qui entretient cette dépendance relationnelle. ")
                        append("Ce type de fonctionnement n'est pas une question de caractère ou de caprice : il reflète souvent une vraie difficulté à trouver un appui interne quand la présence rassurante n'est pas là.")
                    }
                }
            }
            Axe.IMPULSIVITE -> buildString {
                when (appLang()) {
                    AppLang.EN -> {
                        append("$nom's difficulty regulating excitement may have several origins. ")
                        append("Some dogs have a naturally low activation threshold: they escalate quickly and come down more slowly, regardless of the training they have received. ")
                        if (reponsesChoix["race_categorie"]?.let { it == 0 || it == 5 || it == 7 } == true) append("Some breed families were selected for high levels of energy and reactivity, which can weigh on emotional regulation. ")
                        append("A lack of structure in daily interactions — games that are too long, too intense, without breaks — can also maintain this pattern. ")
                        if (reponsesChoix["age"] == 0 || reponsesChoix["age"] == 1) append("At a young age, inhibitory control is still developing: some impulsivity is often normal before the age of 2–3. ")
                        append("Impulsivity is generally not a lack of willpower or intelligence, but a difficulty putting the brakes on an emotional surge that has already started.")
                    }
                    AppLang.DE -> {
                        append("$nom hat Schwierigkeiten, die eigene Erregung zu regulieren, und dafür kann es mehrere Ursachen geben. ")
                        append("Manche Hunde haben von Natur aus eine niedrige Aktivierungsschwelle: Sie steigern sich schnell und kommen langsamer wieder herunter, unabhängig von ihrer Erziehung. ")
                        if (reponsesChoix["race_categorie"]?.let { it == 0 || it == 5 || it == 7 } == true) append("Manche Rassegruppen wurden auf ein hohes Energie- und Reaktionsniveau gezüchtet, was die emotionale Regulation belasten kann. ")
                        append("Fehlende Struktur in den alltäglichen Interaktionen – zu lange, zu intensive Spiele ohne Pausen – kann dieses Muster ebenfalls aufrechterhalten. ")
                        if (reponsesChoix["age"] == 0 || reponsesChoix["age"] == 1) append("In jungem Alter entwickelt sich die Impulskontrolle noch: Eine gewisse Impulsivität ist bis zum Alter von 2–3 Jahren oft normal. ")
                        append("Impulsivität ist in der Regel kein Mangel an Willen oder Intelligenz, sondern die Schwierigkeit, einen bereits begonnenen emotionalen Anstieg zu bremsen.")
                    }
                    AppLang.ES -> {
                        append("La dificultad de $nom para regular su excitación puede tener varios orígenes. ")
                        append("Algunos perros tienen un umbral de activación naturalmente bajo: suben rápido de intensidad y bajan más despacio, sea cual sea la educación recibida. ")
                        if (reponsesChoix["race_categorie"]?.let { it == 0 || it == 5 || it == 7 } == true) append("Algunos grupos de razas fueron seleccionados por un alto nivel de energía y reactividad, lo que puede influir en la regulación emocional. ")
                        append("La falta de estructura en las interacciones diarias (juegos demasiado largos, demasiado intensos, sin pausas) también puede mantener este patrón. ")
                        if (reponsesChoix["age"] == 0 || reponsesChoix["age"] == 1) append("A una edad temprana, el control de los impulsos todavía se está desarrollando: cierta impulsividad suele ser normal hasta los 2 o 3 años. ")
                        append("La impulsividad no suele ser falta de voluntad ni de inteligencia, sino una dificultad para frenar una subida emocional que ya ha empezado.")
                    }
                    AppLang.FR -> {
                        append("La difficulté de $nom à réguler son excitation peut avoir plusieurs origines. ")
                        append("Certains chiens ont un seuil d'activation naturellement bas : ils montent vite en intensité et redescendent plus lentement, quelle que soit l'éducation reçue. ")
                        if (reponsesChoix["race_categorie"]?.let { it == 0 || it == 5 || it == 7 } == true) append("Certaines familles de races ont été sélectionnées pour un niveau d'énergie et de réactivité élevé, ce qui peut peser sur la régulation émotionnelle. ")
                        append("Un manque de structure dans les interactions quotidiennes — jeux trop longs, trop intenses, sans pauses — peut aussi entretenir ce mode de fonctionnement. ")
                        if (reponsesChoix["age"] == 0 || reponsesChoix["age"] == 1) append("À un jeune âge, le contrôle inhibiteur est encore en développement : une certaine impulsivité est souvent normale avant 2-3 ans. ")
                        append("L'impulsivité n'est généralement pas un manque de volonté ou d'intelligence, mais une difficulté à freiner une montée émotionnelle déjà enclenchée.")
                    }
                }
            }
            Axe.REACTIVITE -> buildString {
                when (appLang()) {
                    AppLang.EN -> {
                        append("$nom's reactivity may be explained by a combination of factors. ")
                        append("Incomplete socialization — few encounters with other dogs, varied people or different environments during sensitive periods — is often involved. ")
                        if (morsurePesante(reponsesChoix)) append("The fact that there has already been a bite may indicate that reactivity has crossed an important threshold, sometimes associated with a history of confrontations that went badly. ")
                        if (estMaleEntier(reponsesChoix)) append("In an intact male, interactions with other males may be more tense due to hormonal influence. ")
                        append("Repeated negative experiences with certain triggers may also have led the dog to anticipate threat and react preventively. ")
                        append("In some cases, reactivity is also a way of managing a safety distance when the dog feels overwhelmed.")
                    }
                    AppLang.DE -> {
                        append("Die Reaktivität, die $nom zeigt, lässt sich durch ein Zusammenspiel mehrerer Faktoren erklären. ")
                        append("Oft ist eine unvollständige Sozialisierung beteiligt – wenige Begegnungen mit anderen Hunden, verschiedenen Menschen oder unterschiedlichen Umgebungen in den sensiblen Phasen. ")
                        if (morsurePesante(reponsesChoix)) append("Dass es bereits einen Biss gab, kann darauf hindeuten, dass die Reaktivität eine wichtige Schwelle überschritten hat, manchmal verbunden mit schlecht erlebten Konfrontationen in der Vergangenheit. ")
                        if (estMaleEntier(reponsesChoix)) append("Bei einem unkastrierten Rüden können Begegnungen mit anderen Rüden durch hormonellen Einfluss angespannter sein. ")
                        append("Wiederholte negative Erfahrungen mit bestimmten Auslösern können den Hund auch dazu gebracht haben, eine Bedrohung vorwegzunehmen und vorbeugend zu reagieren. ")
                        append("In manchen Fällen ist Reaktivität auch eine Art, einen Sicherheitsabstand zu wahren, wenn sich der Hund überfordert fühlt.")
                    }
                    AppLang.ES -> {
                        append("La reactividad de $nom puede explicarse por una combinación de factores. ")
                        append("Con frecuencia influye una socialización incompleta: pocos encuentros con otros perros, con personas variadas o con entornos diferentes durante los periodos sensibles. ")
                        if (morsurePesante(reponsesChoix)) append("El hecho de que ya haya habido una mordedura puede indicar que la reactividad ha superado un umbral importante, a veces asociado a enfrentamientos que se vivieron mal. ")
                        if (estMaleEntier(reponsesChoix)) append("En un macho sin esterilizar, las interacciones con otros machos pueden ser más tensas por la influencia hormonal. ")
                        append("Las experiencias negativas repetidas con ciertos desencadenantes también pueden haber llevado al perro a anticipar la amenaza y a reaccionar de forma preventiva. ")
                        append("En algunos casos, la reactividad es también una forma de mantener una distancia de seguridad cuando el perro se siente desbordado.")
                    }
                    AppLang.FR -> {
                        append("La réactivité de $nom peut s'expliquer par une combinaison de facteurs. ")
                        append("Une socialisation incomplète — peu de rencontres avec d'autres chiens, des personnes variées ou des environnements différents pendant les périodes sensibles — est souvent en cause. ")
                        if (morsurePesante(reponsesChoix)) append("Le fait qu'il y ait déjà eu morsure peut indiquer que la réactivité a franchi un seuil important, parfois associé à une histoire de confrontations mal vécues. ")
                        if (estMaleEntier(reponsesChoix)) append("Chez un mâle entier, les interactions avec d'autres mâles peuvent être plus tendues en raison de l'influence hormonale. ")
                        append("Des expériences négatives répétées face à certains déclencheurs peuvent aussi avoir conduit le chien à anticiper la menace et à réagir de manière préventive. ")
                        append("Dans certains cas, la réactivité est aussi une façon de gérer une distance de sécurité quand le chien se sent dépassé.")
                    }
                }
            }
        }
    }

    private val listeCategoriesRaces = listOf(
        "Chiens de berger & troupeau", "Retrievers & Spaniels", "Terriers",
        "Molosses & Dogues", "Chiens nordiques & primitifs", "Lévriers & Races de course",
        "Races naines & compagnie", "Chiens de chasse & pisteurs", "Croisé / race inconnue"
    )

    fun calculerResultat(questions: List<Question>, reponsesTexte: Map<String, String>, reponsesChoix: Map<String, Int>): ResultatAnalyse {
        val peur = calculerPourcentageAxe(Axe.PEUR, questions, reponsesChoix)
        val attachement = calculerPourcentageAxe(Axe.ATTACHEMENT, questions, reponsesChoix)
        val impulsivite = calculerPourcentageAxe(Axe.IMPULSIVITE, questions, reponsesChoix)
        val reactivite = calculerPourcentageAxe(Axe.REACTIVITE, questions, reponsesChoix)
        val profil = genererProfilGlobal(reponsesTexte["nom_chien"].orEmpty(), peur, attachement, impulsivite, reactivite)
        val contexte = calculerContexte(reponsesChoix)
        val vigilance = calculerNiveauVigilance(questions, reponsesChoix, peur, attachement, impulsivite, reactivite, contexte)
        val niveauSituation = calculerNiveauSituation(reponsesChoix, contexte, peur, attachement, impulsivite, reactivite)
        val problemePrincipal = determinerProblemePrincipal(peur, attachement, impulsivite, reactivite)
        val planAction = genererPlanAction(problemePrincipal, reponsesChoix, reponsesTexte["nom_chien"].orEmpty())
        val hypothesePrincipale = detecterHypothesePrincipale(reponsesChoix, peur, attachement, impulsivite, reactivite, contexte)
        val prioriteAction = determinerPrioriteAction(reponsesChoix, contexte, peur, attachement, impulsivite, reactivite)
        val facteursAggravants = detecterFacteursAggravants(reponsesChoix, contexte, peur, attachement, impulsivite, reactivite)
        val facteursProtecteurs = detecterFacteursProtecteurs(reponsesChoix, contexte)
        val prioriteImmediate = construirePrioriteImmediate(reponsesChoix, contexte, prioriteAction, niveauSituation, reponsesTexte["nom_chien"].orEmpty())
        val explicationResultat = construireExplicationResultat(reponsesChoix, contexte, peur, attachement, impulsivite, reactivite)
        val syntheseAvancee = genererSyntheseAvancee(nomChienAffiche(reponsesTexte["nom_chien"].orEmpty()), hypothesePrincipale, prioriteAction, facteursAggravants, facteursProtecteurs)
        val originesPossibles = genererOriginesPossibles(reponsesTexte["nom_chien"].orEmpty(), problemePrincipal, peur, attachement, impulsivite, reactivite, reponsesChoix)
        val raceCategorieTexte = reponsesChoix["race_categorie"]?.let { listeCategoriesRaces.getOrNull(it) }
        return ResultatAnalyse(
            peur = peur, attachement = attachement, impulsivite = impulsivite, reactivite = reactivite,
            niveauPeur = calculerNiveauAxe(peur), niveauAttachement = calculerNiveauAxe(attachement),
            niveauImpulsivite = calculerNiveauAxe(impulsivite), niveauReactivite = calculerNiveauAxe(reactivite),
            profil = profil, vigilance = vigilance, niveauSituation = niveauSituation, contexte = contexte,
            problemePrincipal = problemePrincipal, problemesImportants = determinerProblemesImportants(peur, attachement, impulsivite, reactivite),
            explicationPrincipale = explicationProbleme(problemePrincipal, peur, attachement, impulsivite, reactivite, reponsesChoix, niveauSituation == NiveauSituation.STABLE),
            conseilPrincipal = conseilPrincipal(problemePrincipal, peur, attachement, impulsivite, reactivite),
            conseilsPratiques = genererConseilsPratiquesPersonnalises(reponsesTexte["nom_chien"].orEmpty(), reponsesChoix, peur, attachement, impulsivite, reactivite),
            planAction = planAction,
            messageSituation = genererMessageSituation(niveauSituation, reponsesTexte["nom_chien"].orEmpty()),
            raisonSituation = genererRaisonSituation(reponsesChoix, contexte),
            messageAide = genererMessageAide(reponsesChoix, contexte, niveauSituation, reponsesTexte["nom_chien"].orEmpty()),
            apparitionBrutale = reponsesChoix["apparition"] == 1,
            aDejaMordu = morsurePesante(reponsesChoix),
            hypothesePrincipale = hypothesePrincipale,
            hypotheseCle = cleHypothesePrincipale(reponsesChoix, peur, attachement, impulsivite, reactivite, contexte),
            prioriteAction = prioriteAction,
            prioriteImmediate = prioriteImmediate, explicationResultat = explicationResultat,
            facteursAggravants = facteursAggravants, facteursProtecteurs = facteursProtecteurs,
            syntheseAvancee = syntheseAvancee, raceCategorie = raceCategorieTexte, racePrecise = racePreciseChoisie(reponsesChoix),
            originesPossibles = originesPossibles,
            lieuResidence = reponsesChoix["lieu_residence"]
        )
    }

    fun doitAfficherQuestion(questionId: String, reponsesChoix: Map<String, Int>): Boolean {
        return when (questionId) {
            "senior_desorientation", "senior_vocalise_nocturne" -> reponsesChoix["age"] == 3
            in idsQuestionsRacePrecise -> reponsesChoix["race_categorie"] == idsQuestionsRacePrecise.indexOf(questionId)
            "cible_agression", "derniere_morsure", "frequence_morsure" -> reponsesChoix["a_deja_mordu"] == 1
            "lieu_residence" -> showConsultation()
            "proprete_type" -> reponsesChoix["proprete_maison"] != 0
            "marquage_habitude_post_sterilisation" -> estSterilise(reponsesChoix) && reponsesChoix["proprete_maison"] != 0 && (reponsesChoix["proprete_type"] == 0 || reponsesChoix["proprete_type"] == 2)
            "apparition", "situation_principale", "duree_probleme", "evolution_probleme",
            "frequence_probleme", "intensite_probleme", "generalisation_probleme",
            "changement_recent", "signe_physique" -> reponsesChoix["a_un_probleme"] != 1
            else -> true
        }
    }

    // Délègue à AppStrings pour la traduction
    fun titreSectionPourQuestion(questionId: String): String = strTitreSection(questionId)

    fun aideQuestion(questionId: String): String? = when (questionId) {
        in idsQuestionsRacePrecise -> tr("Si sa race n'est pas dans la liste, choisissez « Autre race ».", "If the breed isn't in the list, choose \"Other breed\".", "Wenn die Rasse nicht in der Liste steht, wählen Sie „Andere Rasse“.", "Si su raza no está en la lista, elige «Otra raza».")
        "race_categorie" -> tr("Choisissez la famille qui ressemble le plus à votre chien. Pour un croisé, choisissez la dernière option.", "Choose the family that best matches your dog. For a mixed breed, choose the last option.", "Wählen Sie die Gruppe, die Ihrem Hund am ähnlichsten ist. Für einen Mischling wählen Sie die letzte Option.", "Elige el grupo que más se parezca a tu perro. Si es mestizo, elige la última opción.")
        "sterilise" -> tr("La stérilisation influence certains comportements comme la réactivité ou les tensions entre chiens.", "Neutering/spaying influences certain behaviors such as reactivity or tensions between dogs.", "Die Kastration beeinflusst manche Verhaltensweisen wie die Reaktivität oder Spannungen zwischen Hunden.", "La esterilización influye en algunos comportamientos, como la reactividad o las tensiones entre perros.")
        "senior_desorientation" -> tr("Par exemple, il semble perdu près de sa gamelle, d'une porte familière ou de son couchage habituel.", "For example, they seem lost near their bowl, a familiar door or their usual resting spot.", "Zum Beispiel wirkt Ihr Hund verloren in der Nähe des Napfes, einer vertrauten Tür oder des gewohnten Liegeplatzes.", "Por ejemplo, parece perdido cerca de su comedero, de una puerta conocida o de su cama de siempre.")
        "senior_vocalise_nocturne" -> tr("Il s'agit d'aboiements ou de gémissements forts et insistants, sans déclencheur évident.", "This means loud, insistent barking or whining with no obvious trigger.", "Gemeint ist lautes und beharrliches Bellen oder Winseln ohne erkennbaren Auslöser.", "Se trata de ladridos o gemidos fuertes e insistentes, sin un desencadenante evidente.")
        "adaptation_changements" -> tr("Pensez aux changements d'habitudes, de lieu, de rythme ou d'environnement.", "Think about changes in habits, place, routine or environment.", "Denken Sie an Veränderungen von Gewohnheiten, Ort, Rhythmus oder Umgebung.", "Piensa en cambios de hábitos, de lugar, de ritmo o de entorno.")
        "comportement_exterieur" -> tr("Répondez en pensant surtout aux promenades et sorties habituelles.", "Answer thinking mainly about usual walks and outings.", "Denken Sie bei Ihrer Antwort vor allem an die üblichen Spaziergänge und Ausflüge.", "Responde pensando sobre todo en los paseos y salidas habituales.")
        "reaction_peur" -> tr("Choisissez la réaction la plus fréquente quand votre chien est inquiet.", "Choose the most frequent reaction when your dog is worried.", "Wählen Sie die häufigste Reaktion, wenn Ihr Hund beunruhigt ist.", "Elige la reacción más frecuente cuando tu perro está preocupado.")
        "vecu_absence" -> tr("Pensez à ce que vous observez à votre retour, ou ce que vos voisins vous rapportent.", "Think about what you observe on your return, or what your neighbors report.", "Denken Sie an das, was Sie bei Ihrer Rückkehr feststellen oder was Ihre Nachbarn Ihnen berichten.", "Piensa en lo que observas al volver a casa, o en lo que te cuentan tus vecinos.")
        "proprete_type" -> tr("Cette précision aide à distinguer un marquage territorial, une cause médicale, ou un apprentissage de la propreté encore en cours.", "This distinction helps tell apart territorial marking, a medical cause, or house-training still in progress.", "Diese Angabe hilft, eine Reviermarkierung, eine medizinische Ursache oder eine noch laufende Erziehung zur Stubenreinheit zu unterscheiden.", "Este dato ayuda a distinguir entre un marcaje territorial, una causa médica o un aprendizaje todavía en curso.")
        "marquage_habitude_post_sterilisation" -> tr("Même après la stérilisation, un geste appris auparavant peut persister comme une habitude.", "Even after neutering/spaying, a behavior learned beforehand can persist as a habit.", "Auch nach der Kastration kann ein zuvor erlerntes Verhalten als Gewohnheit bestehen bleiben.", "Incluso después de la esterilización, un gesto aprendido antes puede mantenerse como hábito.")
        "regulation_excitation" -> tr("Pensez au jeu, à une sortie, une visite, ou tout moment stimulant.", "Think about play, an outing, a visit, or any stimulating moment.", "Denken Sie an ein Spiel, einen Ausflug, einen Besuch oder jeden anderen aufregenden Moment.", "Piensa en el juego, una salida, una visita o cualquier momento estimulante.")
        "reaction_inconnus" -> tr("Par exemple : aboiements, évitement, tension, grognements.", "For example: barking, avoidance, tension, growling.", "Zum Beispiel: Bellen, Ausweichen, Anspannung, Knurren.", "Por ejemplo: ladridos, evitación, tensión, gruñidos.")
        "reaction_chiens" -> tr("Par exemple : tension, aboiements, charge, évitement ou agitation.", "For example: tension, barking, lunging, avoidance or agitation.", "Zum Beispiel: Anspannung, Bellen, Vorpreschen, Ausweichen oder Unruhe.", "Por ejemplo: tensión, ladridos, embestidas, evitación o agitación.")
        "a_deja_mordu" -> tr("Même une morsure ponctuelle compte.", "Even a single isolated bite counts.", "Auch ein einmaliger Biss zählt.", "Incluso una mordedura aislada cuenta.")
        "lieu_residence" -> tr("Pour vous proposer une consultation adaptée.", "To suggest a suitable consultation.", "Damit wir Ihnen eine passende Beratung vorschlagen können.", "Para proponerte una consulta adecuada.")
        "cible_agression" -> tr("Cela permet de distinguer un enjeu de sécurité envers des personnes d'une difficulté de sociabilisation avec d'autres animaux.", "This helps distinguish a safety concern toward people from a lack of sociability with other animals.", "So lässt sich ein Sicherheitsproblem gegenüber Menschen von einer Schwierigkeit im Umgang mit anderen Tieren unterscheiden.", "Esto permite distinguir un problema de seguridad con las personas de una dificultad de sociabilidad con otros animales.")
        "signe_physique" -> tr("Même un doute peut être utile à signaler.", "Even if you're unsure, it's worth mentioning.", "Auch wenn Sie unsicher sind, lohnt sich ein Hinweis.", "Incluso una duda vale la pena señalarla.")
        else -> null
    }
}

fun questionsApplication(): List<Question> {
    return listOf(
        QuestionTexte("nom_chien",
            tr("Quel est le nom de votre chien ?", "What is your dog's name?", "Wie heißt Ihr Hund?", "¿Cómo se llama tu perro?")),

        QuestionChoix("race_categorie",
            tr("À quelle famille de races appartient votre chien ?", "Which breed family does your dog belong to?", "Zu welcher Rassegruppe gehört Ihr Hund?", "¿A qué grupo de razas pertenece tu perro?"),
            trList(listOf("Chiens de berger & troupeau", "Retrievers & Spaniels", "Terriers",
                "Molosses & Dogues", "Chiens nordiques & primitifs", "Lévriers & Races de course",
                "Races naines & compagnie", "Chiens de chasse & pisteurs", "Croisé / race inconnue"),
                listOf("Herding dogs", "Retrievers & Spaniels", "Terriers",
                    "Molossers & Mastiffs", "Nordic & primitive dogs", "Sighthounds & racing dogs",
                    "Toy & companion breeds", "Hunting & tracking dogs", "Mixed breed / unknown breed"),
                listOf("Hüte- und Hirtenhunde", "Retriever & Spaniel", "Terrier", "Molosser & Doggen", "Nordische & ursprüngliche Hunde", "Windhunde & Rennhunde", "Klein- & Gesellschaftshunde", "Jagd- & Spürhunde", "Mischling / Rasse unbekannt"),
                listOf("Perros de pastoreo", "Retrievers y spaniels", "Terriers", "Molosos y dogos", "Perros nórdicos y primitivos", "Lebreles y perros de carrera", "Razas pequeñas y de compañía", "Perros de caza y rastreo", "Mestizo / raza desconocida"))),

        *idsQuestionsRacePrecise.mapIndexed { famille, id ->
            QuestionChoix(id,
                tr("Quelle est sa race ?", "What breed is your dog?", "Welche Rasse hat Ihr Hund?", "¿De qué raza es tu perro?"),
                optionsRacePrecise(famille))
        }.toTypedArray(),

        QuestionChoix("age",
            tr("Quel âge a votre chien ?", "How old is your dog?", "Wie alt ist Ihr Hund?", "¿Qué edad tiene tu perro?"),
            trList(listOf("Moins d'1 an", "Entre 1 et 3 ans", "Entre 4 et 7 ans", "8 ans et +"),
                listOf("Under 1 year", "Between 1 and 3 years", "Between 4 and 7 years", "8 years and over"),
                listOf("Unter 1 Jahr", "Zwischen 1 und 3 Jahren", "Zwischen 4 und 7 Jahren", "8 Jahre und älter"),
                listOf("Menos de 1 año", "Entre 1 y 3 años", "Entre 4 y 7 años", "8 años o más"))),

        QuestionChoix("sterilise",
            tr("Votre chien est :", "Your dog is:", "Ihr Hund ist:", "Tu perro es:"),
            trList(listOf("Un mâle stérilisé", "Une femelle stérilisée", "Un mâle entier", "Une femelle entière"),
                listOf("A neutered male", "A spayed female", "An intact male", "An intact female"),
                listOf("Ein kastrierter Rüde", "Eine kastrierte Hündin", "Ein unkastrierter Rüde", "Eine unkastrierte Hündin"),
                listOf("Un macho esterilizado", "Una hembra esterilizada", "Un macho sin esterilizar", "Una hembra sin esterilizar"))),

        QuestionChoix("senior_desorientation",
            tr("Votre chien semble-t-il parfois désorienté ou perdu dans des endroits qu'il connaît bien ?", "Does your dog sometimes seem disoriented or lost in places they know well?", "Wirkt Ihr Hund manchmal orientierungslos oder verloren, selbst an gut bekannten Orten?", "¿Tu perro parece a veces desorientado o perdido en lugares que conoce bien?"),
            trList(listOf("Non, jamais", "Parfois, occasionnellement", "Oui, régulièrement"),
                listOf("No, never", "Sometimes, occasionally", "Yes, regularly"),
                listOf("Nein, nie", "Manchmal, gelegentlich", "Ja, regelmäßig"),
                listOf("No, nunca", "A veces, ocasionalmente", "Sí, con regularidad"))),

        QuestionChoix("senior_vocalise_nocturne",
            tr("Depuis quelque temps, votre chien vocalise-t-il ou erre-t-il la nuit sans raison apparente (pas de faim, pas de demande d'attention identifiable) ?", "Has your dog recently been vocalizing or wandering at night for no apparent reason (not hungry, not obviously seeking attention)?", "Bellt, winselt oder wandert Ihr Hund seit einiger Zeit nachts ohne erkennbaren Grund umher (kein Hunger, kein erkennbarer Wunsch nach Aufmerksamkeit)?", "Desde hace un tiempo, ¿tu perro ladra, gime o deambula por la noche sin motivo aparente (no tiene hambre ni busca claramente atención)?"),
            trList(listOf("Non, jamais", "Parfois, occasionnellement", "Oui, régulièrement"),
                listOf("No, never", "Sometimes, occasionally", "Yes, regularly"),
                listOf("Nein, nie", "Manchmal, gelegentlich", "Ja, regelmäßig"),
                listOf("No, nunca", "A veces, ocasionalmente", "Sí, con regularidad"))),

        QuestionChoix("adaptation_changements",
            tr("Votre chien a-t-il du mal à s'adapter aux changements ?", "Does your dog struggle to adapt to changes?", "Fällt es Ihrem Hund schwer, sich an Veränderungen anzupassen?", "¿A tu perro le cuesta adaptarse a los cambios?"),
            trList(listOf("Non", "Un peu", "Oui"),
                listOf("No", "A little", "Yes"),
                listOf("Nein", "Ein wenig", "Ja"),
                listOf("No", "Un poco", "Sí")),
            axe = Axe.PEUR, scoreParOption = listOf(0, 1, 2)),

        QuestionChoix("comportement_exterieur",
            tr("En promenade ou à l'extérieur, face à une situation inhabituelle, votre chien est plutôt :", "On walks or outdoors, faced with an unusual situation, your dog tends to be:", "Bei Spaziergängen oder draußen ist Ihr Hund in einer ungewohnten Situation eher:", "En los paseos o al aire libre, ante una situación inusual, tu perro suele estar:"),
            trList(listOf("Calme et confiant", "Prudent, observe avant d'agir", "Craintif, cherche à fuir ou à éviter"),
                listOf("Calm and confident", "Cautious, observes before acting", "Fearful, tries to flee or avoid"),
                listOf("Ruhig und selbstsicher", "Vorsichtig, beobachtet vor dem Handeln", "Ängstlich, versucht zu fliehen oder auszuweichen"),
                listOf("Tranquilo y seguro de sí mismo", "Prudente, observa antes de actuar", "Miedoso, intenta huir o evitar la situación")),
            axe = Axe.PEUR, scoreParOption = listOf(0, 1, 2)),

        QuestionChoix("reaction_peur",
            tr("Quand votre chien a peur, il réagit plutôt comment ?", "When your dog is scared, how do they react?", "Wie reagiert Ihr Hund eher bei Angst?", "Cuando tu perro tiene miedo, ¿cómo suele reaccionar?"),
            trList(listOf("Il récupère vite", "Il se cache / fuit", "Il panique ou devient agressif"),
                listOf("They recover quickly", "They hide / flee", "They panic or become aggressive"),
                listOf("Erholt sich schnell", "Versteckt sich / flieht", "Gerät in Panik oder wird aggressiv"),
                listOf("Se recupera rápido", "Se esconde / huye", "Entra en pánico o se vuelve agresivo")),
            axe = Axe.PEUR, scoreParOption = listOf(0, 1, 4), signalAlerte = true),

        QuestionChoix("vecu_absence",
            tr("Comment votre chien vit-il vos absences ?", "How does your dog experience your absences?", "Wie erlebt Ihr Hund Ihre Abwesenheiten?", "¿Cómo vive tu perro tus ausencias?"),
            trList(listOf("Bien — il reste calme",
                "Moyennement — il peut vocaliser ou s'agiter un peu, puis se calme",
                "Difficilement — il vocalise ou s'agite de façon notable",
                "Très difficilement — il détruit, aboie fortement ou panique"),
                listOf("Well — they stay calm",
                    "So-so — they may vocalize or get a little restless, then settle",
                    "Badly — they vocalize or become noticeably agitated",
                    "Very badly — they destroy things, bark loudly or panic"),
                listOf("Gut – bleibt ruhig", "Mittelmäßig – kann bellen, winseln oder etwas unruhig werden, beruhigt sich dann aber", "Schwer – bellt, winselt oder wird deutlich unruhig", "Sehr schwer – zerstört, bellt laut oder gerät in Panik"),
                listOf("Bien: se queda tranquilo", "Regular: puede ladrar, gemir o inquietarse un poco y luego se calma", "Mal: ladra, gime o se agita de forma notable", "Muy mal: destruye cosas, ladra fuerte o entra en pánico")),
            axe = Axe.ATTACHEMENT, scoreParOption = listOf(0, 1, 2, 4), signalAlerte = true),

        QuestionChoix("suit_partout",
            tr("Votre chien vous suit-il partout dans la maison ?", "Does your dog follow you everywhere in the house?", "Folgt Ihnen Ihr Hund im Haus überallhin?", "¿Tu perro te sigue a todas partes en casa?"),
            trList(listOf("Non", "Parfois", "Il ne me quitte pratiquement pas"),
                listOf("No", "Sometimes", "They barely leave my side"),
                listOf("Nein", "Manchmal", "Weicht mir kaum von der Seite"),
                listOf("No", "A veces", "Casi no se separa de mí")),
            axe = Axe.ATTACHEMENT, scoreParOption = listOf(0, 1, 2)),

        QuestionChoix("autre_personne_apaise",
            tr("La présence d'une autre personne suffit-elle à l'apaiser ?", "Is the presence of another person enough to calm them?", "Reicht die Anwesenheit einer anderen Person aus, um Ihren Hund zu beruhigen?", "¿Basta la presencia de otra persona para tranquilizarlo?"),
            trList(listOf("Oui", "Il n'est vraiment apaisé qu'avec moi", "Je ne sais pas"),
                listOf("Yes", "They only truly calm down with me", "I don't know"),
                listOf("Ja", "Beruhigt sich wirklich nur bei mir", "Ich weiß es nicht"),
                listOf("Sí", "Solo se tranquiliza de verdad conmigo", "No lo sé")),
            axe = Axe.ATTACHEMENT, scoreParOption = listOf(0, 2, 0)),

        QuestionChoix("proprete_maison",
            tr("Votre chien est-il propre à la maison ?", "Is your dog house-trained?", "Ist Ihr Hund im Haus stubenrein?", "¿Tu perro hace sus necesidades fuera de casa?"),
            trList(listOf("Oui", "Non", "Parfois"),
                listOf("Yes", "No", "Sometimes"),
                listOf("Ja", "Nein", "Manchmal"),
                listOf("Sí", "No", "A veces")),
            axe = Axe.ATTACHEMENT, scoreParOption = listOf(0, 2, 1)),

        QuestionChoix("proprete_type",
            tr("Il s'agit plutôt de :", "Is it mainly:", "Es handelt sich eher um:", "Se trata más bien de:"),
            trList(listOf("Urine", "Selles", "Les deux"),
                listOf("Urine", "Stools", "Both"),
                listOf("Urin", "Kot", "Beides"),
                listOf("Orina", "Heces", "Ambas"))),

        QuestionChoix("marquage_habitude_post_sterilisation",
            tr("Ce marquage a-t-il débuté avant la stérilisation de votre chien ?", "Did this marking start before your dog was neutered/spayed?", "Hat diese Markierung vor der Kastration Ihres Hundes begonnen?", "¿Este marcaje empezó antes de que esterilizaran a tu perro?"),
            trList(listOf("Oui, et ça a continué depuis", "Non, c'est apparu après la stérilisation", "Je ne sais pas / je l'ai adopté déjà stérilisé"),
                listOf("Yes, and it has continued since", "No, it appeared after neutering/spaying", "I don't know / I adopted my dog already neutered/spayed"),
                listOf("Ja, und es hat seitdem angehalten", "Nein, es ist nach der Kastration aufgetreten", "Ich weiß es nicht / die Übernahme erfolgte bereits nach der Kastration"),
                listOf("Sí, y ha continuado desde entonces", "No, apareció después de la esterilización", "No lo sé / lo adopté ya esterilizado"))),

        QuestionChoix("regulation_excitation",
            tr("Après un moment excitant (jeu, sortie, visite), votre chien :", "After an exciting moment (play, outing, visit), your dog:", "Wie verhält sich Ihr Hund nach einem aufregenden Moment (Spiel, Ausflug, Besuch)?", "Después de un momento emocionante (juego, salida, visita), tu perro:"),
            trList(listOf("Reste contrôlé, se calme facilement",
                "Peut beaucoup s'exciter mais finit par se calmer",
                "A du mal à se calmer, les moments d'excitation deviennent difficiles à gérer"),
                listOf("Stays in control, calms down easily",
                    "Can get very excited but ends up calming down",
                    "Struggles to calm down, exciting moments become hard to manage"),
                listOf("Bleibt kontrolliert und beruhigt sich leicht", "Kann sich stark aufregen, beruhigt sich aber schließlich", "Kommt nur schwer zur Ruhe, aufregende Momente werden schwer zu bewältigen"),
                listOf("Mantiene el control, se calma con facilidad", "Puede excitarse mucho, pero acaba calmándose", "Le cuesta calmarse, los momentos de excitación se vuelven difíciles de manejar")),
            axe = Axe.IMPULSIVITE, scoreParOption = listOf(0, 1, 4), signalAlerte = true),

        QuestionChoix("vole_objets",
            tr("Votre chien vole-t-il de la nourriture ou des objets ?", "Does your dog steal food or objects?", "Stiehlt Ihr Hund Futter oder Gegenstände?", "¿Tu perro roba comida u objetos?"),
            trList(listOf("Non", "Parfois", "Souvent"),
                listOf("No", "Sometimes", "Often"),
                listOf("Nein", "Manchmal", "Oft"),
                listOf("No", "A veces", "A menudo")),
            axe = Axe.IMPULSIVITE, scoreParOption = listOf(0, 1, 2)),

        QuestionChoix("poursuite_mouvement",
            tr("Votre chien poursuit-il facilement ce qui bouge ?", "Is your dog quick to chase things that move?", "Jagt Ihr Hund schnell allem nach, was sich bewegt?", "¿Tu perro persigue con facilidad lo que se mueve?"),
            trList(listOf("Non", "Parfois", "Souvent"),
                listOf("No", "Sometimes", "Often"),
                listOf("Nein", "Manchmal", "Oft"),
                listOf("No", "A veces", "A menudo")),
            axe = Axe.IMPULSIVITE, scoreParOption = listOf(0, 1, 2)),

        QuestionChoix("reaction_inconnus",
            tr("Votre chien réagit-il difficilement aux personnes inconnues ?", "Does your dog react badly to strangers?", "Reagiert Ihr Hund problematisch auf fremde Menschen?", "¿Tu perro reacciona mal ante personas desconocidas?"),
            trList(listOf("Non", "Parfois", "Souvent"),
                listOf("No", "Sometimes", "Often"),
                listOf("Nein", "Manchmal", "Oft"),
                listOf("No", "A veces", "A menudo")),
            axe = Axe.REACTIVITE, scoreParOption = listOf(0, 1, 2)),

        QuestionChoix("reaction_chiens",
            tr("Votre chien réagit-il difficilement aux autres chiens ?", "Does your dog react badly to other dogs?", "Reagiert Ihr Hund problematisch auf andere Hunde?", "¿Tu perro reacciona mal ante otros perros?"),
            trList(listOf("Non", "Parfois", "Souvent"),
                listOf("No", "Sometimes", "Often"),
                listOf("Nein", "Manchmal", "Oft"),
                listOf("No", "A veces", "A menudo")),
            axe = Axe.REACTIVITE, scoreParOption = listOf(0, 1, 2)),

        QuestionChoix("a_deja_mordu",
            tr("Votre chien a-t-il déjà mordu ?", "Has your dog ever bitten?", "Hat Ihr Hund schon einmal gebissen?", "¿Tu perro ha mordido alguna vez?"),
            trList(listOf("Non", "Oui"),
                listOf("No", "Yes"),
                listOf("Nein", "Ja"),
                listOf("No", "Sí")),
            axe = Axe.REACTIVITE, scoreParOption = listOf(0, 4), poids = 2, signalCritique = true),

        QuestionChoix("derniere_morsure",
            tr("Quand a eu lieu la dernière morsure ?", "When did the last bite happen?", "Wann war der letzte Biss?", "¿Cuándo fue la última mordedura?"),
            trList(listOf("Il y a moins de 6 mois", "Il y a 6 mois à 2 ans", "Il y a plus de 2 ans"),
                listOf("Less than 6 months ago", "6 months to 2 years ago", "More than 2 years ago"),
                listOf("Vor weniger als 6 Monaten", "Vor 6 Monaten bis 2 Jahren", "Vor mehr als 2 Jahren"),
                listOf("Hace menos de 6 meses", "Hace entre 6 meses y 2 años", "Hace más de 2 años")),
            axe = Axe.REACTIVITE, scoreParOption = listOf(0, 0, 0)),

        QuestionChoix("frequence_morsure",
            tr("Combien de fois est-ce arrivé ?", "How many times has it happened?", "Wie oft ist das passiert?", "¿Cuántas veces ha ocurrido?"),
            trList(listOf("Une seule fois, dans un contexte particulier (surpris en dormant, douleur, enfant qui s'est jeté sur lui…)", "Quelques fois", "Régulièrement"),
                listOf("Only once, in a particular context (startled while sleeping, pain, a child jumping on them…)", "A few times", "Regularly"),
                listOf("Nur einmal, in einer besonderen Situation (im Schlaf überrascht, Schmerzen, ein Kind ist auf den Hund gesprungen …)", "Einige Male", "Regelmäßig"),
                listOf("Una sola vez, en un contexto particular (sorprendido mientras dormía, dolor, un niño que se le echó encima…)", "Algunas veces", "Con regularidad")),
            axe = Axe.REACTIVITE, scoreParOption = listOf(0, 0, 0)),

        QuestionChoix("cible_agression",
            tr("Envers qui cela s'est-il produit ?", "Who did your dog bite?", "Wen hat Ihr Hund gebissen?", "¿A quién mordió?"),
            trList(listOf("Une personne", "Un autre animal (chien, chat...)", "Les deux"),
                listOf("A person", "Another animal (dog, cat...)", "Both"),
                listOf("Einen Menschen", "Ein anderes Tier (Hund, Katze …)", "Beide"),
                listOf("Una persona", "Otro animal (perro, gato...)", "Ambos")),
            axe = Axe.REACTIVITE),

        QuestionChoix("defense_ressources",
            tr("Votre chien grogne-t-il ou devient-il tendu quand on s'approche de sa gamelle, de ses jouets ou de son couchage ?", "Does your dog growl or become tense when approached near their bowl, toys or bed?", "Knurrt Ihr Hund oder zeigt Ihr Hund Anspannung, wenn man sich dem Napf, dem Spielzeug oder dem Liegeplatz nähert?", "¿Tu perro gruñe o se pone tenso cuando alguien se acerca a su comedero, sus juguetes o su cama?"),
            trList(listOf("Non, jamais", "Parfois, dans certaines situations", "Oui, c'est fréquent"),
                listOf("No, never", "Sometimes, in certain situations", "Yes, it happens often"),
                listOf("Nein, nie", "Manchmal, in bestimmten Situationen", "Ja, das kommt häufig vor"),
                listOf("No, nunca", "A veces, en ciertas situaciones", "Sí, es frecuente")),
            axe = Axe.REACTIVITE, scoreParOption = listOf(0, 2, 4), signalAlerte = true),

        QuestionChoix("a_un_probleme",
            tr("Y a-t-il un comportement particulier qui vous préoccupe en ce moment ?", "Is there a particular behavior you are concerned about right now?", "Gibt es derzeit ein bestimmtes Verhalten, das Sie beschäftigt?", "¿Hay algún comportamiento concreto que te preocupe en este momento?"),
            trList(listOf("Oui, j'aimerais comprendre", "Non, tout va bien"),
                listOf("Yes, I'd like to understand", "No, everything is fine"),
                listOf("Ja, ich möchte es verstehen", "Nein, alles ist in Ordnung"),
                listOf("Sí, me gustaría entenderlo", "No, todo va bien"))),

        QuestionChoix("apparition",
            tr("Le comportement qui vous préoccupe est apparu :", "The behavior you are concerned about appeared:", "Das Verhalten, das Sie beschäftigt, ist aufgetreten:", "El comportamiento que te preocupa apareció:"),
            trList(listOf("Progressivement", "Du jour au lendemain, sans raison apparente", "Je ne sais pas vraiment"),
                listOf("Gradually", "Suddenly, for no apparent reason", "I'm not really sure"),
                listOf("Nach und nach", "Von einem Tag auf den anderen, ohne erkennbaren Grund", "Ich weiß es nicht genau"),
                listOf("Poco a poco", "De un día para otro, sin motivo aparente", "No lo sé muy bien"))),

        QuestionChoix("situation_principale",
            tr("Il apparaît principalement :", "It mainly occurs:", "Es tritt hauptsächlich auf:", "Aparece sobre todo:"),
            trList(listOf("Dans beaucoup de situations", "Surtout en votre absence", "Surtout à l'extérieur", "Surtout en votre présence"),
                listOf("In many situations", "Mainly in your absence", "Mainly outdoors", "Mainly in your presence"),
                listOf("In vielen Situationen", "Vor allem in Ihrer Abwesenheit", "Vor allem draußen", "Vor allem in Ihrer Anwesenheit"),
                listOf("En muchas situaciones", "Sobre todo cuando no estás", "Sobre todo fuera de casa", "Sobre todo cuando estás presente"))),

        QuestionChoix("duree_probleme",
            tr("Depuis combien de temps observez-vous ce comportement ?", "How long have you been observing this behavior?", "Seit wann beobachten Sie dieses Verhalten?", "¿Desde cuándo observas este comportamiento?"),
            trList(listOf("Moins d'1 semaine", "1 à 4 semaines", "Plusieurs mois", "Depuis toujours"),
                listOf("Less than 1 week", "1 to 4 weeks", "Several months", "Ever since I've had my dog"),
                listOf("Weniger als 1 Woche", "1 bis 4 Wochen", "Mehrere Monate", "Schon immer"),
                listOf("Menos de 1 semana", "De 1 a 4 semanas", "Varios meses", "Desde siempre"))),

        QuestionChoix("evolution_probleme",
            tr("Ce comportement :", "This behavior:", "Dieses Verhalten:", "Este comportamiento:"),
            trList(listOf("S'améliore", "Reste stable", "S'aggrave"),
                listOf("Is improving", "Is stable", "Is getting worse"),
                listOf("Wird besser", "Bleibt stabil", "Verschlimmert sich"),
                listOf("Está mejorando", "Se mantiene estable", "Está empeorando"))),

        QuestionChoix("frequence_probleme",
            tr("À quelle fréquence cela se produit-il ?", "How often does it occur?", "Wie oft kommt es vor?", "¿Con qué frecuencia ocurre?"),
            trList(listOf("Rarement", "Quelques fois par semaine", "Tous les jours", "Plusieurs fois par jour"),
                listOf("Rarely", "A few times a week", "Every day", "Several times a day"),
                listOf("Selten", "Einige Male pro Woche", "Jeden Tag", "Mehrmals täglich"),
                listOf("Rara vez", "Algunas veces por semana", "Todos los días", "Varias veces al día"))),

        QuestionChoix("intensite_probleme",
            tr("Quand cela arrive, c'est plutôt :", "When it happens, it is usually:", "Wenn es passiert, ist es eher:", "Cuando ocurre, suele ser:"),
            trList(listOf("Gérable facilement", "Gênant", "Difficile à gérer", "Perte de contrôle / dangereux"),
                listOf("Easily manageable", "Annoying", "Hard to manage", "Loss of control / dangerous"),
                listOf("Gut zu bewältigen", "Störend", "Schwer zu bewältigen", "Kontrollverlust / gefährlich"),
                listOf("Fácil de manejar", "Molesto", "Difícil de manejar", "Pérdida de control / peligroso"))),

        QuestionChoix("generalisation_probleme",
            tr("Le comportement arrive plutôt :", "The behavior mostly occurs:", "Das Verhalten tritt eher auf:", "El comportamiento ocurre más bien:"),
            trList(listOf("Dans une situation bien précise", "Dans plusieurs situations différentes", "Dans la plupart des situations"),
                listOf("In one specific situation", "In several different situations", "In most situations"),
                listOf("In einer ganz bestimmten Situation", "In mehreren verschiedenen Situationen", "In den meisten Situationen"),
                listOf("En una situación muy concreta", "En varias situaciones diferentes", "En la mayoría de las situaciones"))),

        QuestionChoix("changement_recent",
            tr("Y a-t-il eu récemment un changement important dans sa vie ?", "Has there been a major change in your dog's life recently?", "Gab es kürzlich eine wichtige Veränderung im Leben Ihres Hundes?", "¿Ha habido recientemente algún cambio importante en su vida?"),
            trList(listOf("Aucun changement", "Un changement léger", "Un changement important (déménagement, bébé, séparation...)"),
                listOf("No change", "A minor change", "A major change (move, baby, separation...)"),
                listOf("Keine Veränderung", "Eine kleine Veränderung", "Eine große Veränderung (Umzug, Baby, Trennung …)"),
                listOf("Ningún cambio", "Un cambio leve", "Un cambio importante (mudanza, bebé, separación...)"))),

        QuestionChoix("signe_physique",
            tr("Avez-vous remarqué un changement physique chez votre chien ces derniers temps ?", "Have you noticed a physical change in your dog recently?", "Haben Sie in letzter Zeit eine körperliche Veränderung bei Ihrem Hund bemerkt?", "¿Has notado algún cambio físico en tu perro últimamente?"),
            trList(listOf("Non, rien de particulier", "Oui, il semble plus fatigué qu'avant",
                "Oui, il semble avoir mal ou être gêné dans ses mouvements", "Oui, autre chose a changé physiquement"),
                listOf("No, nothing in particular", "Yes, they seem more tired than usual",
                    "Yes, they seem to be in pain or have difficulty moving", "Yes, something else has changed physically"),
                listOf("Nein, nichts Besonderes", "Ja, wirkt müder als sonst", "Ja, scheint Schmerzen zu haben oder in den Bewegungen eingeschränkt zu sein", "Ja, etwas anderes hat sich körperlich verändert"),
                listOf("No, nada en particular", "Sí, parece más cansado que antes", "Sí, parece tener dolor o le cuesta moverse", "Sí, ha cambiado otra cosa a nivel físico"))),

        QuestionChoix("lieu_residence",
            tr("Où habitez-vous ?", "Where do you live?", "Wo wohnen Sie?", "¿Dónde vives?"),
            trList(listOf("Dans l'Essonne (91)", "Ailleurs en France", "Dans un autre pays francophone (Belgique, Suisse, Luxembourg…)"),
                listOf("In Essonne (91)", "Elsewhere in France", "In another French-speaking country (Belgium, Switzerland, Luxembourg…)"),
                listOf("Im Département Essonne (91)", "Anderswo in Frankreich", "In einem anderen französischsprachigen Land (Belgien, Schweiz, Luxemburg …)"),
                listOf("En Essonne (91)", "En otra parte de Francia", "En otro país francófono (Bélgica, Suiza, Luxemburgo…)")))
    )
}