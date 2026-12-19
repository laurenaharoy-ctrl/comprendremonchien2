package com.laurena.comprendremonchien

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Feedback
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.core.content.FileProvider
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.json.JSONObject

private val Context.dataStore by preferencesDataStore(name = "comprendre_mon_chien_state")

sealed interface AppScreen {
    data object Accueil : AppScreen
    data object Onboarding : AppScreen
    data object Questionnaire : AppScreen
    data object Chargement : AppScreen
    data object Resultat : AppScreen
    data object Dictionnaire : AppScreen
    data class DictionnaireDetail(val ficheId: String) : AppScreen
    data object Alimentation : AppScreen
    data object Feedback : AppScreen
    data object Historique : AppScreen
    data class HistoriqueAnimal(val cle: String) : AppScreen
    data class HistoriqueDetail(val bilanId: String) : AppScreen
    data class Comparaison(val idAvant: String, val idApres: String) : AppScreen
    data object Parametres : AppScreen
}

fun AppScreen.toStorageValue(): String = when (this) {
    AppScreen.Accueil -> "accueil"
    AppScreen.Onboarding -> "accueil"
    AppScreen.Questionnaire -> "questionnaire"
    AppScreen.Chargement -> "questionnaire"
    AppScreen.Resultat -> "resultat"
    AppScreen.Dictionnaire -> "dictionnaire"
    is AppScreen.DictionnaireDetail -> "dictionnaire_detail:${this.ficheId}"
    AppScreen.Alimentation -> "alimentation"
    AppScreen.Feedback -> "accueil"
    AppScreen.Historique -> "historique"
    is AppScreen.HistoriqueAnimal -> "historique"
    is AppScreen.HistoriqueDetail -> "historique"
    is AppScreen.Comparaison -> "historique"
    AppScreen.Parametres -> "accueil"
}

/**
 * Libellé traduit de l'écran, pour présélectionner la puce « Écran concerné » du
 * signalement. Indices dans strEcransFeedback() : 0 Accueil, 1 Introduction,
 * 2 Questionnaire, 3 Résultat, 4 Dictionnaire, 5 Alimentation, 6 Historique,
 * 7 Général / Autre (écrans sans puce dédiée : paramètres, signalement lui-même).
 * Ne pas utiliser toStorageValue() ici : c'est un identifiant interne non traduit.
 */
fun AppScreen.libelleEcranFeedback(): String {
    val ecrans = strEcransFeedback()
    val index = when (this) {
        AppScreen.Accueil -> 0
        AppScreen.Onboarding -> 1
        AppScreen.Questionnaire, AppScreen.Chargement -> 2
        AppScreen.Resultat -> 3
        AppScreen.Dictionnaire, is AppScreen.DictionnaireDetail -> 4
        AppScreen.Alimentation -> 5
        AppScreen.Historique, is AppScreen.HistoriqueAnimal,
        is AppScreen.HistoriqueDetail, is AppScreen.Comparaison -> 6
        AppScreen.Feedback, AppScreen.Parametres -> 7
    }
    return ecrans.getOrElse(index) { ecrans.last() }
}

fun screenFromStorage(value: String): AppScreen = when {
    value == "questionnaire" -> AppScreen.Questionnaire
    value == "resultat" -> AppScreen.Resultat
    value == "dictionnaire" -> AppScreen.Dictionnaire
    value.startsWith("dictionnaire_detail:") -> {
        val ficheId = value.removePrefix("dictionnaire_detail:")
        if (ficheId.isBlank()) AppScreen.Dictionnaire else AppScreen.DictionnaireDetail(ficheId)
    }
    value == "alimentation" -> AppScreen.Alimentation
    value == "historique" -> AppScreen.Historique
    else -> AppScreen.Accueil
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            ComprendreMonChienTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ComprendreMonChienApp()
                }
            }
        }
    }
}

@Composable
fun ComprendreMonChienApp() {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val questions = remember { questionsApplication() }

    var indexQuestion by remember { mutableStateOf(0) }
    var montrerLettre by remember { mutableStateOf(false) }
    // Demande d'avis Google Play, proposée après l'affichage d'un nouveau bilan
    var proposerAvis by remember { mutableStateOf(false) }
    var lettreVue by remember { mutableStateOf(false) }
    var screen by remember { mutableStateOf<AppScreen>(AppScreen.Accueil) }
    // Page d'information affichée avant de lancer un nouveau questionnaire
    var afficherInfo by remember { mutableStateOf(false) }
    LaunchedEffect(screen) { if (screen != AppScreen.Accueil) afficherInfo = false }
    var hasSavedProgress by remember { mutableStateOf(false) }
    var isLoaded by remember { mutableStateOf(false) }
    var screenAvantFeedback by remember { mutableStateOf<AppScreen>(AppScreen.Accueil) }

    val reponsesTexte = remember { mutableStateMapOf<String, String>() }
    val reponsesChoix = remember { mutableStateMapOf<String, Int>() }

    val bilans by HistoriqueManager.getBilans(context).collectAsState(initial = emptyList())

    // Historique classé par animal : s'il y a plusieurs animaux, on passe par la liste des animaux
    val nbAnimaux = bilans.map { it.cleAnimal() }.distinct().size
    fun ecranHistoriquePour(cle: String?): AppScreen =
        if (cle != null && nbAnimaux > 1) AppScreen.HistoriqueAnimal(cle) else AppScreen.Historique
    fun retourDepuisBilan(bilanId: String): AppScreen =
        ecranHistoriquePour(bilans.firstOrNull { it.id == bilanId }?.cleAnimal())

    fun saveState() {
        scope.launch {
            context.dataStore.edit { prefs ->
                prefs[stringPreferencesKey("screen")] = screen.toStorageValue()
                prefs[intPreferencesKey("index")] = indexQuestion
                prefs[stringPreferencesKey("reponsesTexte")] =
                    JSONObject(reponsesTexte.toMap()).toString()
                prefs[stringPreferencesKey("reponsesChoix")] =
                    JSONObject(reponsesChoix.toMap()).toString()
            }
            hasSavedProgress = reponsesTexte.isNotEmpty() || reponsesChoix.isNotEmpty()
        }
    }

    fun clearSavedState() {
        scope.launch {
            context.dataStore.edit { prefs -> prefs.clear() }
            hasSavedProgress = false
        }
    }

    LaunchedEffect(Unit) {
        val prefs = context.dataStore.data.first()
        val onboardingFait = prefs[stringPreferencesKey("onboarding_done")] == "true"
        val savedScreen = prefs[stringPreferencesKey("screen")] ?: "accueil"
        val savedIndex = prefs[intPreferencesKey("index")] ?: 0
        val texteJson = prefs[stringPreferencesKey("reponsesTexte")]
        val choixJson = prefs[stringPreferencesKey("reponsesChoix")]

        if (!texteJson.isNullOrBlank()) {
            val texteObj = JSONObject(texteJson)
            for (key in texteObj.keys()) reponsesTexte[key] = texteObj.getString(key)
        }
        if (!choixJson.isNullOrBlank()) {
            val choixObj = JSONObject(choixJson)
            for (key in choixObj.keys()) reponsesChoix[key] = choixObj.getInt(key)
        }

        hasSavedProgress = reponsesTexte.isNotEmpty() || reponsesChoix.isNotEmpty()

        screen = when {
            !onboardingFait -> AppScreen.Onboarding
            hasSavedProgress -> screenFromStorage(savedScreen)
            else -> AppScreen.Accueil
        }
        if (hasSavedProgress && onboardingFait) indexQuestion = savedIndex

        isLoaded = true
    }

    fun marquerOnboardingFait() {
        scope.launch {
            context.dataStore.edit { prefs ->
                prefs[stringPreferencesKey("onboarding_done")] = "true"
            }
        }
    }

    fun reinitialiserOnboarding() {
        scope.launch {
            context.dataStore.edit { prefs ->
                prefs.remove(stringPreferencesKey("onboarding_done"))
            }
        }
    }

    val questionsVisibles = remember(reponsesChoix.toMap()) {
        questions.filter { questionDoitEtreAffichee(it, reponsesChoix) }
    }

    LaunchedEffect(questionsVisibles.size, isLoaded) {
        if (!isLoaded) return@LaunchedEffect
        if (questionsVisibles.isEmpty()) indexQuestion = 0
        else if (indexQuestion > questionsVisibles.lastIndex) indexQuestion = questionsVisibles.lastIndex
    }

    fun envoyerFeedbackEmail(categorie: String, ecran: String, message: String, version: String) {
        val sujet = "[${strAppName()}] $categorie — $ecran"
        val corps = tr(
            """
Catégorie : $categorie
Écran concerné : $ecran
Version appli : $version

Message :
$message

---
Envoyé depuis l'application ${strAppName()}
        """.trimIndent(),
            """
Category: $categorie
Affected screen: $ecran
App version: $version

Message:
$message

---
Sent from the ${strAppName()} app
        """.trimIndent(),
            """
Kategorie: $categorie
Betroffener Bildschirm: $ecran
App-Version: $version

Nachricht:
$message

---
Gesendet aus der App ${strAppName()}
        """.trimIndent(),
            """
Categoría: $categorie
Pantalla afectada: $ecran
Versión de la aplicación: $version

Mensaje:
$message

---
Enviado desde la aplicación ${strAppName()}
        """.trimIndent()
        )

        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            putExtra(Intent.EXTRA_EMAIL, arrayOf("laurenaharoy@yahoo.fr"))
            putExtra(Intent.EXTRA_SUBJECT, sujet)
            putExtra(Intent.EXTRA_TEXT, corps)
        }
        try {
            context.startActivity(Intent.createChooser(intent, strSignalementChooser()))
        } catch (e: Exception) {
            scope.launch {
                snackbarHostState.showSnackbar(strFeedbackAucuneAppliEmail())
            }
        }
    }

    BackHandler(enabled = screen != AppScreen.Accueil && screen != AppScreen.Onboarding) {
        when (screen) {
            AppScreen.Questionnaire -> {
                if (montrerLettre) montrerLettre = false
                else if (indexQuestion > 0) { indexQuestion--; saveState() }
                else { screen = AppScreen.Accueil; saveState() }
            }
            AppScreen.Chargement -> { screen = AppScreen.Questionnaire; saveState() }
            AppScreen.Resultat -> { screen = AppScreen.Questionnaire; saveState() }
            AppScreen.Dictionnaire -> { screen = AppScreen.Accueil; saveState() }
            is AppScreen.DictionnaireDetail -> { screen = AppScreen.Dictionnaire; saveState() }
            AppScreen.Alimentation -> { screen = AppScreen.Accueil; saveState() }
            AppScreen.Feedback -> { screen = screenAvantFeedback }
            AppScreen.Historique -> { screen = AppScreen.Accueil; saveState() }
            is AppScreen.HistoriqueAnimal -> { screen = AppScreen.Historique }
            is AppScreen.HistoriqueDetail -> { screen = retourDepuisBilan((screen as AppScreen.HistoriqueDetail).bilanId) }
            is AppScreen.Comparaison -> { screen = retourDepuisBilan((screen as AppScreen.Comparaison).idApres) }
            AppScreen.Parametres -> { screen = AppScreen.Accueil }
            AppScreen.Accueil, AppScreen.Onboarding -> Unit
        }
    }

    AppBackground {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                val titreEcran = when (screen) {
                    AppScreen.Accueil -> ""
                    AppScreen.Onboarding -> ""
                    AppScreen.Questionnaire -> ""
                    AppScreen.Chargement -> strScreenAnalyse()
                    AppScreen.Resultat -> strScreenResultat()
                    AppScreen.Dictionnaire -> ""
                    is AppScreen.DictionnaireDetail -> ""
                    AppScreen.Alimentation -> ""
                    AppScreen.Feedback -> strScreenSignalement()
                    AppScreen.Historique -> strScreenHistorique()
                    is AppScreen.HistoriqueAnimal -> strScreenHistorique()
                    is AppScreen.HistoriqueDetail -> strScreenDetailBilan()
                    is AppScreen.Comparaison -> tr("Comparaison", "Comparison", "Vergleich", "Comparación")
                    AppScreen.Parametres -> ""
                }

                val onBack: (() -> Unit)? = if (screen != AppScreen.Accueil && screen != AppScreen.Chargement) {
                    {
                        when (screen) {
                            AppScreen.Questionnaire -> {
                                if (montrerLettre) montrerLettre = false
                                else if (indexQuestion > 0) indexQuestion--
                                else screen = AppScreen.Accueil
                                saveState()
                            }
                            AppScreen.Resultat -> { screen = AppScreen.Questionnaire; saveState() }
                            AppScreen.Dictionnaire -> { screen = AppScreen.Accueil; saveState() }
                            is AppScreen.DictionnaireDetail -> { screen = AppScreen.Dictionnaire; saveState() }
                            AppScreen.Alimentation -> { screen = AppScreen.Accueil; saveState() }
                            AppScreen.Feedback -> screen = screenAvantFeedback
                            AppScreen.Historique -> { screen = AppScreen.Accueil; saveState() }
                            is AppScreen.HistoriqueAnimal -> screen = AppScreen.Historique
                            is AppScreen.HistoriqueDetail -> screen = retourDepuisBilan((screen as AppScreen.HistoriqueDetail).bilanId)
                            is AppScreen.Comparaison -> screen = retourDepuisBilan((screen as AppScreen.Comparaison).idApres)
                            AppScreen.Parametres -> screen = AppScreen.Accueil
                            else -> Unit
                        }
                    }
                } else null

                val actions: @Composable () -> Unit = {
                    when (screen) {
                        AppScreen.Accueil -> {
                            if (bilans.isNotEmpty()) {
                                IconButton(onClick = {
                                    screen = AppScreen.Historique
                                    saveState()
                                }) {
                                    Icon(
                                        Icons.Rounded.History,
                                        contentDescription = strContentDescHistorique(),
                                        tint = androidx.compose.material3.MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                            IconButton(onClick = { screen = AppScreen.Parametres }) {
                                Icon(
                                    Icons.Rounded.Settings,
                                    contentDescription = strContentDescParametres(),
                                    tint = androidx.compose.material3.MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                        AppScreen.Chargement, AppScreen.Feedback, AppScreen.Onboarding, AppScreen.Parametres -> Unit
                        else -> {
                            IconButton(onClick = {
                                screenAvantFeedback = screen
                                screen = AppScreen.Feedback
                            }) {
                                Icon(
                                    Icons.Rounded.Feedback,
                                    contentDescription = strContentDescSignalement(),
                                    tint = androidx.compose.material3.MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    }
                }

                // Pas de barre du haut pendant l'introduction : elle recouvrait le bouton « Passer »
                if (screen != AppScreen.Onboarding) PremiumTopBarWithActions(
                    title = titreEcran,
                    onBack = onBack,
                    actions = actions
                )
            }
        ) { padding ->

            if (!isLoaded) {
                ChargementMinimal()
                return@Scaffold
            }

            when (screen) {
                AppScreen.Onboarding -> {
                    OnboardingScreen(
                        onTermine = {
                            marquerOnboardingFait()
                            screen = AppScreen.Accueil
                        }
                    )
                }

                AppScreen.Accueil -> {
                    if (afficherInfo) {
                        BackHandler { afficherInfo = false }
                        InfoAvantQuestionnaireScreen(
                            modifier = Modifier.padding(padding),
                            onCommencer = {
                                afficherInfo = false
                                reponsesTexte.clear()
                                reponsesChoix.clear()
                                indexQuestion = 0; lettreVue = false
                                screen = AppScreen.Questionnaire
                                clearSavedState()
                                saveState()
                            }
                        )
                        return@Scaffold
                    }
                    AccueilScreen(
                        modifier = Modifier.padding(padding),
                        hasSavedProgress = hasSavedProgress,
                        onCommencer = { afficherInfo = true },
                        onReprendre = {
                            // Reprendre à la première question sans réponse (et non depuis le début)
                            val premiereSansReponse = questionsVisibles.indexOfFirst { q ->
                                when (q) {
                                    is QuestionTexte -> reponsesTexte[q.id].isNullOrBlank()
                                    is QuestionChoix -> reponsesChoix[q.id] == null
                                }
                            }
                            indexQuestion = if (premiereSansReponse >= 0) premiereSansReponse else questionsVisibles.lastIndex.coerceAtLeast(0)
                            screen = AppScreen.Questionnaire; saveState()
                        },
                        onDictionnaire = { screen = AppScreen.Dictionnaire; saveState() },
                        onAlimentation = { screen = AppScreen.Alimentation; saveState() }
                    )
                }

                AppScreen.Questionnaire -> {
                    if (montrerLettre) {
                        LettreMiCheminScreen(
                            modifier = Modifier.padding(padding),
                            nomChien = reponsesTexte["nom_chien"].orEmpty(),
                            onContinuer = { montrerLettre = false },
                            onPause = { montrerLettre = false; screen = AppScreen.Accueil; saveState() }
                        )
                    } else if (questionsVisibles.isNotEmpty()) {
                        val question = questionsVisibles[indexQuestion]
                        QuestionnaireScreen(
                            modifier = Modifier.padding(padding),
                            question = question,
                            progress = (indexQuestion + 1f) / questionsVisibles.size,
                            numero = indexQuestion + 1,
                            total = questionsVisibles.size,
                            valeurTexte = reponsesTexte[question.id].orEmpty(),
                            choixSelectionne = reponsesChoix[question.id],
                            nomChien = reponsesTexte["nom_chien"].orEmpty(),
                            onValeurChangee = { reponsesTexte[question.id] = it; saveState() },
                            onChoixSelectionne = { reponsesChoix[question.id] = it; effacerReponsesMasquees(questions, reponsesChoix); saveState() },
                            onSuivant = {
                                if (indexQuestion < questionsVisibles.lastIndex) {
                                    indexQuestion++
                                    // Lettre d'encouragement à mi-parcours (une fois par session)
                                    if (!lettreVue && questionsVisibles.size >= 10 && indexQuestion == questionsVisibles.size / 2) {
                                        lettreVue = true
                                        montrerLettre = true
                                    }
                                }
                                else screen = AppScreen.Chargement
                                saveState()
                            }
                        )
                    }
                }

                AppScreen.Chargement -> {
                    ChargementAnalyseScreen(
                        modifier = Modifier.padding(padding),
                        onTermine = {
                            // Le bilan est sauvegardé une seule fois, à la fin du questionnaire
                            // (et non à chaque affichage de l'écran de résultat, ce qui créait des doublons)
                            val analyseFinale = QuestionnaireEngine.calculerResultat(questions, reponsesTexte, reponsesChoix)
                            val nomFinal = reponsesTexte["nom_chien"].orEmpty()
                            scope.launch { HistoriqueManager.sauvegarderBilan(context, nomFinal, analyseFinale) }
                            proposerAvis = true
                            screen = AppScreen.Resultat
                            saveState()
                        }
                    )
                }

                AppScreen.Resultat -> {
                    // Laisse le temps de lire le bilan avant de proposer de noter l'appli
                    LaunchedEffect(proposerAvis) {
                        if (proposerAvis) {
                            delay(20_000)
                            proposerAvis = false
                            AvisPlayStore.demanderSiPossible(context)
                        }
                    }

                    val analyse = QuestionnaireEngine.calculerResultat(
                        questions, reponsesTexte, reponsesChoix
                    )

                    val textePartage = construireTextePartageBilan(
                        reponsesTexte["nom_chien"].orEmpty(), analyse
                    )

                    ResultatScreen(
                        modifier = Modifier.padding(padding),
                        nomChien = reponsesTexte["nom_chien"].orEmpty(),
                        analyse = analyse,
                        onShare = {
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, textePartage)
                            }
                            context.startActivity(Intent.createChooser(intent, strPartageChooser()))
                        },
                        onCopy = {
                            clipboard.setText(AnnotatedString(textePartage))
                            scope.launch { snackbarHostState.showSnackbar(strResultatCopie()) }
                        },
                        onExportPdf = {
                            val file = PdfExporter.exporterBilanPdf(
                                context = context,
                                nomChien = reponsesTexte["nom_chien"].orEmpty(),
                                analyse = analyse
                            )
                            val uri = FileProvider.getUriForFile(
                                context, "${context.packageName}.fileprovider", file
                            )
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "application/pdf"
                                putExtra(Intent.EXTRA_STREAM, uri)
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            }
                            context.startActivity(Intent.createChooser(intent, strPartagePdfChooser()))
                        },
                        onRecommencer = {
                            reponsesTexte.clear()
                            reponsesChoix.clear()
                            indexQuestion = 0; lettreVue = false
                            screen = AppScreen.Accueil
                            clearSavedState()
                        },
                        onOpenFiche = { ficheId ->
                            screen = AppScreen.DictionnaireDetail(ficheId)
                            saveState()
                        },
                        onOpenAlimentation = {
                            screen = AppScreen.Alimentation
                            saveState()
                        },
                        onOpenHistorique = {
                            // Ouvre directement les bilans du chien qui vient d'être évalué
                            screen = ecranHistoriquePour(cleAnimalPourNom(reponsesTexte["nom_chien"].orEmpty()))
                            saveState()
                        }
                    )
                }

                AppScreen.Dictionnaire -> {
                    DictionnaireInfoScreen(
                        modifier = Modifier.padding(padding),
                        onOpenFiche = { ficheId ->
                            screen = AppScreen.DictionnaireDetail(ficheId)
                            saveState()
                        }
                    )
                }

                is AppScreen.DictionnaireDetail -> {
                    val ficheId = (screen as AppScreen.DictionnaireDetail).ficheId
                    DictionnaireDetailScreen(modifier = Modifier.padding(padding), ficheId = ficheId)
                }

                AppScreen.Alimentation -> {
                    DictionnaireScreen(modifier = Modifier.padding(padding))
                }

                AppScreen.Feedback -> {
                    FeedbackScreen(
                        modifier = Modifier.padding(padding),
                        ecranActuel = screenAvantFeedback.libelleEcranFeedback(),
                        onEnvoyer = { categorie, ecran, message ->
                            val version = try {
                                context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "?"
                            } catch (e: Exception) { "?" }
                            envoyerFeedbackEmail(categorie, ecran, message, version)
                        },
                        onRetour = { screen = screenAvantFeedback }
                    )
                }

                AppScreen.Historique -> {
                    if (nbAnimaux > 1) {
                        AnimauxHistoriqueScreen(
                            modifier = Modifier.padding(padding),
                            bilans = bilans,
                            onOuvrirAnimal = { cle -> screen = AppScreen.HistoriqueAnimal(cle) },
                            onSupprimerTout = {
                                scope.launch { HistoriqueManager.supprimerTout(context) }
                            }
                        )
                    } else {
                        // Un seul animal : on affiche directement ses bilans
                        HistoriqueComparableScreen(
                            modifier = Modifier.padding(padding),
                            bilans = bilans,
                            nomAnimal = bilans.firstOrNull()?.nomAfficheHistorique(),
                            onOuvrirBilan = { bilanId -> screen = AppScreen.HistoriqueDetail(bilanId) },
                            onSupprimerBilan = { bilanId ->
                                scope.launch { HistoriqueManager.supprimerBilan(context, bilanId) }
                            },
                            onSupprimerTout = {
                                scope.launch { HistoriqueManager.supprimerTout(context) }
                            },
                            onBasculerReference = { bilanId ->
                                scope.launch { HistoriqueManager.definirReference(context, bilanId) }
                            },
                            onComparer = { idAvant, idApres ->
                                screen = AppScreen.Comparaison(idAvant, idApres)
                            }
                        )
                    }
                }

                is AppScreen.HistoriqueAnimal -> {
                    val cle = (screen as AppScreen.HistoriqueAnimal).cle
                    val bilansAnimal = bilans.filter { it.cleAnimal() == cle }
                    if (bilansAnimal.isEmpty()) {
                        LaunchedEffect(cle) { screen = AppScreen.Historique }
                    } else {
                        HistoriqueComparableScreen(
                            modifier = Modifier.padding(padding),
                            bilans = bilansAnimal,
                            nomAnimal = bilansAnimal.first().nomAfficheHistorique(),
                            onOuvrirBilan = { bilanId -> screen = AppScreen.HistoriqueDetail(bilanId) },
                            onSupprimerBilan = { bilanId ->
                                scope.launch { HistoriqueManager.supprimerBilan(context, bilanId) }
                            },
                            onSupprimerTout = {
                                scope.launch {
                                    HistoriqueManager.supprimerBilansAnimal(context, cle)
                                    screen = AppScreen.Historique
                                }
                            },
                            onBasculerReference = { bilanId ->
                                scope.launch { HistoriqueManager.definirReference(context, bilanId) }
                            },
                            onComparer = { idAvant, idApres ->
                                screen = AppScreen.Comparaison(idAvant, idApres)
                            }
                        )
                    }
                }

                is AppScreen.Comparaison -> {
                    val comparaison = screen as AppScreen.Comparaison
                    val avant = bilans.firstOrNull { it.id == comparaison.idAvant }
                    val apres = bilans.firstOrNull { it.id == comparaison.idApres }
                    if (avant != null && apres != null) {
                        ComparaisonBilansScreen(
                            modifier = Modifier.padding(padding),
                            avant = avant,
                            apres = apres,
                            onPartagerPdf = {
                                val file = ComparaisonPdfExporter.exporterComparaisonPdf(context, avant, apres)
                                val uri = FileProvider.getUriForFile(
                                    context, "${context.packageName}.fileprovider", file
                                )
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "application/pdf"
                                    putExtra(Intent.EXTRA_STREAM, uri)
                                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                }
                                context.startActivity(Intent.createChooser(intent, tr("Partager le PDF", "Share PDF", "PDF teilen", "Compartir el PDF")))
                            }
                        )
                    }
                }

                is AppScreen.HistoriqueDetail -> {
                    val bilanId = (screen as AppScreen.HistoriqueDetail).bilanId
                    val bilan = bilans.firstOrNull { it.id == bilanId }
                    if (bilan != null) {
                        HistoriqueDetailScreen(
                            modifier = Modifier.padding(padding),
                            bilan = bilan,
                            onSupprimer = {
                                val retour = retourDepuisBilan(bilanId)
                                scope.launch {
                                    HistoriqueManager.supprimerBilan(context, bilanId)
                                    screen = retour
                                }
                            }
                        )
                    }
                }

                AppScreen.Parametres -> {
                    ParametresScreen(
                        modifier = Modifier.padding(padding),
                        onRevoirOnboarding = {
                            reinitialiserOnboarding()
                            screen = AppScreen.Onboarding
                        }
                    )
                }
            }
        }
    }
}

/** Efface les réponses des questions qui ne doivent plus s'afficher
 *  (ex. « Envers qui ? » quand on repasse « A-t-il mordu ? » à Non),
 *  pour qu'elles ne comptent plus dans le bilan. */
fun effacerReponsesMasquees(questions: List<Question>, reponsesChoix: MutableMap<String, Int>) {
    while (true) {
        val masquees = questions
            .filter { reponsesChoix.containsKey(it.id) && !questionDoitEtreAffichee(it, reponsesChoix) }
            .map { it.id }
        if (masquees.isEmpty()) return
        masquees.forEach { reponsesChoix.remove(it) }
    }
}

fun questionDoitEtreAffichee(question: Question, reponsesChoix: Map<String, Int>): Boolean =
    QuestionnaireEngine.doitAfficherQuestion(question.id, reponsesChoix)

fun construireTextePartageBilan(nomChien: String, analyse: ResultatAnalyse): String {
    val nom = nomChienAffiche(nomChien)
    return buildString {
        appendLine(strPartageTitre(nom))
        appendLine()
        appendLine(strPartageHypothese())
        appendLine(analyse.hypothesePrincipale)
        appendLine()
        appendLine(strPartagePriorite())
        appendLine(strPrioriteAction(analyse.prioriteAction))
        appendLine()
        appendLine(analyse.syntheseAvancee)
        appendLine()
        appendLine(strPartageScores())
        appendLine(strPartageSensibilite(strNiveauAxe(analyse.niveauPeur)))
        appendLine(strPartageAttachement(strNiveauAxe(analyse.niveauAttachement)))
        appendLine(strPartageImpulsivite(strNiveauAxe(analyse.niveauImpulsivite)))
        appendLine(strPartageReactivite(strNiveauAxe(analyse.niveauReactivite)))
        appendLine()
        append(strPartageIndicatif())
    }.trim()
}