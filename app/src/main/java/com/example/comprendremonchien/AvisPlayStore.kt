package com.example.comprendremonchien

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import com.google.android.play.core.review.ReviewManagerFactory

/**
 * Demande d'avis Google Play (fenêtre officielle « In-App Review »).
 * - Proposée après l'affichage d'un bilan, au plus une fois tous les 60 jours.
 * - C'est Google qui décide d'afficher ou non la fenêtre : rien ne se passe
 *   si l'utilisateur a déjà noté l'appli ou si le quota de Google est atteint.
 * - La fenêtre n'apparaît que si l'appli a été installée depuis le Play Store
 *   (pas quand elle est lancée depuis Android Studio).
 */
object AvisPlayStore {
    private const val PREFS = "avis_play_store"
    private const val CLE_DERNIERE_DEMANDE = "derniere_demande"
    private const val INTERVALLE_MS = 60L * 24 * 60 * 60 * 1000 // 60 jours

    fun demanderSiPossible(context: Context) {
        val activity = context.trouverActivity() ?: return
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val maintenant = System.currentTimeMillis()
        val derniere = prefs.getLong(CLE_DERNIERE_DEMANDE, 0L)
        if (maintenant - derniere < INTERVALLE_MS) return

        val manager = ReviewManagerFactory.create(activity)
        manager.requestReviewFlow().addOnCompleteListener { demande ->
            if (demande.isSuccessful && !activity.isFinishing) {
                prefs.edit().putLong(CLE_DERNIERE_DEMANDE, maintenant).apply()
                manager.launchReviewFlow(activity, demande.result)
            }
        }
    }

    private fun Context.trouverActivity(): Activity? {
        var c: Context? = this
        while (c is ContextWrapper) {
            if (c is Activity) return c
            c = c.baseContext
        }
        return null
    }
}
