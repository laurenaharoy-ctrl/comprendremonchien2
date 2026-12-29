package com.laurena.comprendremonchien

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.draw.rotate
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.sp
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import kotlinx.coroutines.delay
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.rotate

private val LightColors = lightColorScheme(
    primary = Color(0xFF8E4A2D), onPrimary = Color.White,
    background = Color(0xFFEEDFD5), surface = Color(0xFFFCF9F6),
    onSurface = Color(0xFF33231D), onBackground = Color(0xFF33231D),
    surfaceVariant = Color(0xFFF0E5DC), onSurfaceVariant = Color(0xFF75584C),
    outline = Color(0xFFE0D2C6), secondary = Color(0xFFB86A4A),
    tertiary = Color(0xFFD9A58F), error = Color(0xFF8E4A2D)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFD39A7F), onPrimary = Color(0xFF3C1F14),
    background = Color(0xFF191411), surface = Color(0xFF231B17),
    onSurface = Color(0xFFF6EEE8), onBackground = Color(0xFFF6EEE8),
    surfaceVariant = Color(0xFF342923), onSurfaceVariant = Color(0xFFD2B9AB),
    outline = Color(0xFF56433B), secondary = Color(0xFFB86A4A),
    tertiary = Color(0xFFD9A58F), error = Color(0xFFD39A7F)
)

object PremiumPalette {
    val Primary = Color(0xFF8E4A2D)
    val PrimarySoft = Color(0xFFB86A4A)
    val Accent = Color(0xFFD9A58F)
    val Paper = Color(0xFFF4EFE8)
    val PaperSoft = Color(0xFFFCF9F6)
    val PaperWarm = Color(0xFFF1E7DE)
    val Ink = Color(0xFF33231D)
    val InkSoft = Color(0xFF75584C)
    val InkMuted = Color(0xFFA2897C)
    val Border = Color(0xFFE0D2C6)
    val Warning = Color(0xFF8E4A2D)
    val PrioriteFaible = Color(0xFF9E8572)
    val PrioriteModere = Color(0xFFB8845A)
    val PrioriteElevee = Color(0xFF8E4A2D)
    val PrioriteUrgente = Color(0xFF6B2D1A)
    val PrioriteFaibleBg = Color(0xFFF4EDE6)
    val PrioriteModereBg = Color(0xFFF5E8DC)
    val PrioriteEleveeBg = Color(0xFFF2E0D6)
    val PrioriteUrgenteBg = Color(0xFFEDD8D0)
    val MorsureBg = Color(0xFF3D1209)
    val MorsureBorder = Color(0xFF8E2A10)
    val MorsuText = Color(0xFFFFF0EC)
}

enum class DictionnaireCategorie(val titre: String) {
    DANGEREUX(tr("Aliments dangereux", "Dangerous foods", "Gefährliche Lebensmittel", "Alimentos peligrosos")),
    AUTORISES(tr("Aliments autorisés", "Allowed foods", "Erlaubte Lebensmittel", "Alimentos permitidos")),
    INGESTION(tr("Que faire en cas d'ingestion", "What to do if your dog swallows something", "Was tun, wenn der Hund etwas verschluckt hat", "Qué hacer en caso de ingestión")),
    DIGESTION(tr("Digestion / herbe / vomissements / selles", "Digestion / grass / vomiting / stools", "Verdauung / Gras / Erbrechen / Kot", "Digestión / hierba / vómitos / heces"))
}

data class DictionnaireEntry(val categorie: DictionnaireCategorie, val titre: String, val resume: String, val contenu: String)
data class ComportementEntry(val id: String, val titre: String, val resume: String, val explication: String, val queFaire: String, val aEviter: String)

fun dictionnaireEntries(): List<DictionnaireEntry> = trList(
    listOf(
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "Quels aliments éviter absolument ?", "Certains aliments humains peuvent être franchement problématiques pour le chien.", "Par prudence, il faut éviter les aliments connus pour poser problème comme le chocolat, l'oignon, l'ail, le raisin (frais ou sec), l'alcool, les os cuits ainsi que les aliments très gras, très salés ou fortement assaisonnés. En cas d'ingestion suspecte, surtout si le chien semble mal ou présente des symptômes inhabituels, il ne faut pas attendre."),
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "Les restes de table sont-ils risqués ?", "Le petit bonus de table peut vite devenir un faux ami.", "Mieux vaut éviter les restes de table trop riches, trop salés, trop gras ou très transformés. Même si le chien les apprécie, ils peuvent déséquilibrer sa ration, favoriser des troubles digestifs, encourager la mendicité et rendre les repas moins stables au quotidien."),
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "Pourquoi faut-il éviter les os cuits ?", "Un os cuit peut devenir une petite catastrophe silencieuse.", "Les os cuits peuvent se casser en fragments plus coupants et poser des problèmes digestifs ou mécaniques. Pour rester prudent, il vaut mieux les éviter. En cas d'ingestion suivie de douleur, vomissements, gêne ou comportement inhabituel, il faut demander un avis vétérinaire."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "Peut-on donner des fruits ou légumes ?", "Parfois oui, mais pas en mode buffet libre.", "Certains fruits et légumes peuvent être proposés en petite quantité, selon leur nature et la tolérance du chien. L'idée générale est de rester prudent, d'éviter les aliments connus pour poser problème et de ne pas bouleverser la ration principale. En cas de doute sur un aliment précis, il vaut mieux vérifier avant de donner."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "Friandises : utile ou risqué ?", "Très utiles en éducation, moins drôles quand elles débordent du cadre.", "Les friandises peuvent être utiles si elles restent cohérentes avec la ration globale et si elles sont données en petite quantité. Le risque apparaît quand elles deviennent trop nombreuses, trop riches ou distribuées sans cadre."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "Comment changer ses croquettes ?", "Un changement trop rapide peut transformer l'estomac en tambour de machine à laver.", "Le changement d'aliment doit se faire progressivement sur plusieurs jours. On mélange d'abord une petite quantité du nouvel aliment avec l'ancien, puis on augmente peu à peu la part du nouveau."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "Que faire si mon chien a mangé quelque chose de douteux ?", "La meilleure réaction, c'est le calme et la rapidité, pas l'improvisation.", "Si votre chien a mangé un aliment suspect ou inhabituel, il faut d'abord éviter les remèdes maison improvisés. En cas de doute, surtout s'il s'agit d'un aliment connu pour être problématique ou si des symptômes apparaissent, il faut contacter rapidement un vétérinaire."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "Quels signes doivent alerter après ingestion ?", "Quand le corps tire l'alarme, il vaut mieux écouter tout de suite.", "Il faut être particulièrement attentif à des vomissements répétés, une diarrhée importante, un abattement, une agitation inhabituelle, des tremblements, une douleur, une gêne respiratoire ou tout changement brutal de comportement."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "Faut-il attendre pour voir si ça passe ?", "Parfois attendre rassure, parfois attendre complique.", "Quand l'aliment ingéré est potentiellement dangereux ou quand le chien présente déjà des symptômes, il vaut mieux ne pas temporiser. En cas d'hésitation, il est plus sûr de demander conseil."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Pourquoi mon chien mange de l'herbe ?", "Un comportement fréquent, souvent banal, mais à surveiller s'il devient répétitif.", "Manger de l'herbe peut avoir plusieurs explications. Certains chiens le font occasionnellement sans que cela soit inquiétant. Si cela devient très fréquent ou s'accompagne de vomissements ou d'abattement, mieux vaut demander un avis vétérinaire."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Mon chien vomit, est-ce toujours grave ?", "Un vomissement isolé n'a pas le même poids qu'une série en cascade.", "Un vomissement ponctuel peut parfois rester sans gravité apparente, mais des vomissements répétés, associés à de la douleur, de l'abattement, une diarrhée, un refus de boire ou un comportement inhabituel doivent pousser à demander un avis vétérinaire."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Comment comprendre des selles anormales ?", "Les selles racontent souvent une petite histoire digestive.", "Des selles plus molles, plus fréquentes, inhabituelles en couleur ou accompagnées d'inconfort peuvent refléter une difficulté digestive. Si cela dure ou s'accompagne d'autres symptômes, il faut faire le point avec un vétérinaire."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Mon chien mange trop vite", "Avaler ses repas comme une fusée mérite parfois un petit ajustement.", "Certains chiens mangent très vite par excitation ou habitude. Cela peut favoriser l'inconfort digestif. Fractionner la ration ou utiliser une gamelle adaptée peut aider."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Mon chien réclame tout le temps à manger", "La demande peut venir de l'habitude, de l'ennui ou d'une ration mal adaptée.", "Un chien qui réclame souvent ne manque pas forcément de nourriture. La demande peut être liée à l'habitude, à l'ennui, à des friandises trop fréquentes ou à des horaires irréguliers.")
    ),
    listOf(
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "Which foods must be avoided at all costs?", "Some human foods can be genuinely problematic for dogs.", "As a precaution, avoid foods known to cause problems such as chocolate, onion, garlic, grapes (fresh or dried), alcohol, cooked bones, as well as very fatty, very salty or heavily seasoned foods. If your dog may have eaten something harmful, especially if they seem unwell or show unusual symptoms, don't wait."),
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "Are table scraps risky?", "A little treat from the table can quickly backfire.", "It is better to avoid table scraps that are too rich, too salty, too fatty or highly processed. Even if the dog enjoys them, they can upset the balance of their diet, cause digestive problems, encourage begging and make mealtimes less regular day to day."),
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "Why should cooked bones be avoided?", "A cooked bone can become a silent little disaster.", "Cooked bones can break into sharper fragments and cause digestive or mechanical problems. To stay safe, it is better to avoid them. If ingestion is followed by pain, vomiting, discomfort or unusual behavior, seek veterinary advice."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "Can fruit or vegetables be given?", "Sometimes yes, but not as an open buffet.", "Some fruits and vegetables can be offered in small quantities, depending on their nature and the dog's tolerance. The general idea is to stay cautious, avoid foods known to cause problems and not upset the main diet. If in doubt about a specific food, it is better to check before offering it."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "Treats: useful or risky?", "Very useful in training, less so when they get out of hand.", "Treats can be useful if they remain consistent with the overall diet and are given in small quantities. The risk appears when there are too many of them, when they are too rich or when they are handed out without any structure."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "How do I switch to a new kibble?", "Too quick a change can turn the stomach into a washing machine drum.", "A food change should be made gradually over several days. Start by mixing a small amount of the new food with the old, then gradually increase the proportion of the new one."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "What should I do if my dog has eaten something questionable?", "The best reaction is calmness and speed, not improvisation.", "If your dog has eaten a suspicious or unusual food, first avoid improvised home remedies. If in doubt, especially if it is a food known to be problematic or if symptoms appear, contact a vet quickly."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "Which signs should raise concern after ingestion?", "When the body sounds the alarm, it is best to listen right away.", "Be particularly alert to repeated vomiting, significant diarrhea, lethargy, unusual agitation, trembling, pain, discomfort, breathing difficulties or any sudden change in behavior."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "Should you wait to see if it passes?", "Sometimes waiting is reassuring, sometimes waiting complicates things.", "When the ingested food is potentially dangerous or when the dog already shows symptoms, it is better not to wait. If in doubt, it is safer to seek advice."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Why does my dog eat grass?", "A frequent behavior, often harmless, but worth watching if it becomes repetitive.", "Eating grass can have several explanations. Some dogs do it occasionally without it being worrying. If it becomes very frequent or is accompanied by vomiting or lethargy, it is better to seek veterinary advice."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "My dog is vomiting — is it always serious?", "A single episode of vomiting is not the same as repeated bouts.", "An occasional bout of vomiting may be nothing serious, but repeated vomiting associated with pain, lethargy, diarrhea, refusal to drink or unusual behavior should prompt a vet consultation."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "What do abnormal stools mean?", "Stools often tell a small digestive story.", "Looser, more frequent stools, unusual in color or accompanied by discomfort may reflect a digestive difficulty. If this persists or is accompanied by other symptoms, a vet checkup is needed."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "My dog eats too fast", "Wolfing down meals like a rocket may call for a small adjustment.", "Some dogs eat very fast out of excitement or habit. This can cause digestive discomfort. Splitting the portion or using an appropriate bowl can help."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "My dog always begs for food", "The demand can come from habit, boredom or an unsuitable diet.", "A dog that often begs is not necessarily lacking food. The demand may be linked to habit, boredom, too many treats or irregular mealtimes.")
    ),
    listOf(
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "Welche Lebensmittel sollte man unbedingt meiden?", "Manche Lebensmittel für Menschen können für Hunde richtig problematisch sein.", "Aus Vorsicht sollten Lebensmittel gemieden werden, die bekanntermaßen Probleme verursachen, wie Schokolade, Zwiebeln, Knoblauch, Weintrauben (frisch oder getrocknet), Alkohol, gekochte Knochen sowie sehr fettige, sehr salzige oder stark gewürzte Speisen. Bei verdächtiger Aufnahme, vor allem wenn es dem Hund schlecht zu gehen scheint oder er ungewöhnliche Symptome zeigt, sollten Sie nicht abwarten."),
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "Sind Essensreste riskant?", "Der kleine Bonus vom Tisch kann schnell nach hinten losgehen.", "Man sollte Essensreste besser vermeiden, die zu reichhaltig, zu salzig, zu fettig oder stark verarbeitet sind. Auch wenn der Hund sie mag, können sie seine Ration aus dem Gleichgewicht bringen, Verdauungsprobleme begünstigen, das Betteln fördern und die Mahlzeiten im Alltag unregelmäßiger machen."),
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "Warum sollte man gekochte Knochen meiden?", "Ein gekochter Knochen kann zu einer stillen kleinen Katastrophe werden.", "Gekochte Knochen können in scharfkantige Splitter brechen und Verdauungs- oder mechanische Probleme verursachen. Zur Sicherheit sollte man sie besser meiden. Wenn nach dem Verschlucken Schmerzen, Erbrechen, Unwohlsein oder ungewöhnliches Verhalten auftreten, holen Sie tierärztlichen Rat ein."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "Darf man Obst oder Gemüse geben?", "Manchmal ja, aber nicht als offenes Buffet.", "Manche Obst- und Gemüsesorten können in kleinen Mengen angeboten werden, je nach Art und Verträglichkeit für den Hund. Grundsätzlich gilt: vorsichtig bleiben, bekanntermaßen problematische Lebensmittel meiden und die Hauptration nicht durcheinanderbringen. Bei Zweifeln an einem bestimmten Lebensmittel informieren Sie sich lieber, bevor Sie es geben."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "Leckerlis: nützlich oder riskant?", "Sehr nützlich in der Erziehung, weniger lustig, wenn sie aus dem Rahmen fallen.", "Leckerlis können nützlich sein, wenn sie zur gesamten Ration passen und in kleinen Mengen gegeben werden. Das Risiko entsteht, wenn es zu viele werden, sie zu reichhaltig sind oder ohne Rahmen verteilt werden."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "Wie stellt man das Trockenfutter um?", "Eine zu schnelle Umstellung kann den Magen in eine Waschmaschinentrommel verwandeln.", "Eine Futterumstellung sollte schrittweise über mehrere Tage erfolgen. Zuerst mischt man eine kleine Menge des neuen Futters unter das alte und erhöht dann nach und nach den Anteil des neuen."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "Was tun, wenn mein Hund etwas Fragwürdiges gefressen hat?", "Die beste Reaktion ist Ruhe und Schnelligkeit, keine Improvisation.", "Wenn Ihr Hund ein verdächtiges oder ungewöhnliches Lebensmittel gefressen hat, vermeiden Sie zunächst improvisierte Hausmittel. Im Zweifel, vor allem bei einem bekanntermaßen problematischen Lebensmittel oder wenn Symptome auftreten, wenden Sie sich rasch an einen Tierarzt."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "Welche Anzeichen sollten nach dem Verschlucken alarmieren?", "Wenn der Körper Alarm schlägt, hört man besser sofort hin.", "Achten Sie besonders auf wiederholtes Erbrechen, starken Durchfall, Mattigkeit, ungewöhnliche Unruhe, Zittern, Schmerzen, Atembeschwerden oder jede plötzliche Verhaltensänderung."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "Sollte man abwarten, ob es vorbeigeht?", "Manchmal beruhigt das Abwarten, manchmal macht es alles komplizierter.", "Wenn das Verschluckte potenziell gefährlich ist oder der Hund bereits Symptome zeigt, sollte man nicht zögern. Im Zweifel ist es sicherer, Rat einzuholen."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Warum frisst mein Hund Gras?", "Ein häufiges, oft harmloses Verhalten, das man aber beobachten sollte, wenn es sich wiederholt.", "Gras fressen kann mehrere Gründe haben. Manche Hunde tun es gelegentlich, ohne dass es besorgniserregend ist. Wenn es sehr häufig wird oder mit Erbrechen oder Mattigkeit einhergeht, holen Sie lieber tierärztlichen Rat ein."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Mein Hund erbricht sich – ist das immer ernst?", "Ein einzelnes Erbrechen wiegt nicht so schwer wie eine ganze Serie.", "Ein gelegentliches Erbrechen kann manchmal ohne erkennbare Schwere bleiben, doch wiederholtes Erbrechen in Verbindung mit Schmerzen, Mattigkeit, Durchfall, Trinkverweigerung oder ungewöhnlichem Verhalten sollte Anlass für einen Tierarztbesuch sein."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Wie ist auffälliger Kot zu verstehen?", "Der Kot erzählt oft eine kleine Verdauungsgeschichte.", "Weicherer, häufigerer oder ungewöhnlich gefärbter Kot, oder wenn der Hund sich unwohl fühlt, kann auf Verdauungsschwierigkeiten hinweisen. Wenn das anhält oder andere Symptome hinzukommen, sollten Sie mit einem Tierarzt darüber sprechen."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Mein Hund frisst zu schnell", "Die Mahlzeit wie eine Rakete zu verschlingen, erfordert manchmal eine kleine Anpassung.", "Manche Hunde fressen aus Aufregung oder Gewohnheit sehr schnell. Das kann Verdauungsbeschwerden begünstigen. Die Ration aufzuteilen oder einen geeigneten Napf zu verwenden kann helfen."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Mein Hund bettelt ständig um Futter", "Das Betteln kann aus Gewohnheit, Langeweile oder einer unpassenden Ration kommen.", "Ein Hund, der oft bettelt, hat nicht unbedingt zu wenig Futter. Das Betteln kann mit Gewohnheit, Langeweile, zu häufigen Leckerlis oder unregelmäßigen Fütterungszeiten zusammenhängen.")
    ),
    listOf(
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "¿Qué alimentos hay que evitar sí o sí?", "Algunos alimentos de las personas pueden ser realmente problemáticos para el perro.", "Por prudencia, hay que evitar los alimentos conocidos por causar problemas, como el chocolate, la cebolla, el ajo, las uvas (frescas o secas), el alcohol, los huesos cocidos y los alimentos muy grasos, muy salados o muy condimentados. Ante una ingestión sospechosa, sobre todo si el perro parece encontrarse mal o presenta síntomas inusuales, no hay que esperar."),
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "¿Las sobras de la mesa son un riesgo?", "Ese pequeño extra de la mesa puede volverse rápidamente un falso amigo.", "Es mejor evitar las sobras demasiado ricas, saladas, grasas o muy procesadas. Aunque al perro le gusten, pueden desequilibrar su ración, favorecer problemas digestivos, fomentar que pida comida y hacer que las comidas sean menos regulares en el día a día."),
        DictionnaireEntry(DictionnaireCategorie.DANGEREUX, "¿Por qué hay que evitar los huesos cocidos?", "Un hueso cocido puede convertirse en una pequeña catástrofe silenciosa.", "Los huesos cocidos pueden romperse en fragmentos más cortantes y causar problemas digestivos o mecánicos. Para ir sobre seguro, es mejor evitarlos. Si después de comer uno aparecen dolor, vómitos, molestias o un comportamiento inusual, hay que consultar a un veterinario."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "¿Se le pueden dar frutas o verduras?", "A veces sí, pero no en modo bufet libre.", "Algunas frutas y verduras pueden ofrecerse en pequeña cantidad, según su naturaleza y la tolerancia del perro. La idea general es ser prudente, evitar los alimentos conocidos por causar problemas y no alterar la ración principal. Si tienes dudas sobre un alimento concreto, es mejor informarte antes de dárselo."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "Premios: ¿útiles o arriesgados?", "Muy útiles en la educación, menos divertidos cuando se salen de control.", "Los premios pueden ser útiles si se ajustan a la ración global y se dan en pequeña cantidad. El riesgo aparece cuando son demasiados, demasiado ricos o se reparten sin ningún criterio."),
        DictionnaireEntry(DictionnaireCategorie.AUTORISES, "¿Cómo cambiar su alimento seco?", "Un cambio demasiado rápido puede convertir el estómago en el tambor de una lavadora.", "El cambio de alimento debe hacerse de forma progresiva durante varios días. Primero se mezcla una pequeña cantidad del nuevo alimento con el anterior y luego se aumenta poco a poco la proporción del nuevo."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "¿Qué hago si mi perro ha comido algo dudoso?", "La mejor reacción es la calma y la rapidez, no la improvisación.", "Si tu perro ha comido un alimento sospechoso o inusual, lo primero es evitar los remedios caseros improvisados. Ante la duda, sobre todo si se trata de un alimento conocido por ser problemático o si aparecen síntomas, contacta rápidamente a un veterinario."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "¿Qué señales deben alertarte después de una ingestión?", "Cuando el cuerpo da la alarma, conviene escucharlo de inmediato.", "Presta especial atención a los vómitos repetidos, diarrea importante, decaimiento, agitación inusual, temblores, dolor, dificultad para respirar o cualquier cambio repentino de comportamiento."),
        DictionnaireEntry(DictionnaireCategorie.INGESTION, "¿Hay que esperar a ver si se le pasa?", "A veces esperar tranquiliza, a veces esperar complica las cosas.", "Cuando el alimento ingerido es potencialmente peligroso o cuando el perro ya presenta síntomas, es mejor no esperar. Ante la duda, lo más seguro es pedir consejo."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "¿Por qué mi perro come hierba?", "Un comportamiento frecuente, a menudo sin importancia, pero que hay que vigilar si se vuelve repetitivo.", "Comer hierba puede tener varias explicaciones. Algunos perros lo hacen de vez en cuando sin que sea preocupante. Si se vuelve muy frecuente o va acompañado de vómitos o decaimiento, es mejor consultar a un veterinario."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Mi perro vomita, ¿siempre es grave?", "Un vómito aislado no tiene el mismo peso que una serie seguida.", "Un vómito puntual a veces no tiene una gravedad aparente, pero los vómitos repetidos, acompañados de dolor, decaimiento, diarrea, rechazo a beber o un comportamiento inusual, deben llevarte a consultar a un veterinario."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "¿Cómo interpretar unas heces anormales?", "Las heces suelen contar una pequeña historia digestiva.", "Unas heces más blandas, más frecuentes, de un color inusual o acompañadas de molestias pueden reflejar una dificultad digestiva. Si dura o va acompañado de otros síntomas, conviene consultar a un veterinario."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Mi perro come demasiado rápido", "Engullir la comida como un cohete a veces requiere un pequeño ajuste.", "Algunos perros comen muy rápido por excitación o por costumbre. Esto puede favorecer las molestias digestivas. Repartir la ración o usar un comedero adaptado puede ayudar."),
        DictionnaireEntry(DictionnaireCategorie.DIGESTION, "Mi perro pide comida todo el tiempo", "Pedir comida puede deberse a la costumbre, al aburrimiento o a una ración poco adecuada.", "Un perro que pide comida a menudo no necesariamente come poco. Puede deberse a la costumbre, al aburrimiento, a premios demasiado frecuentes o a horarios irregulares.")
    )
)

fun comportementEntries(): List<ComportementEntry> = trList(
    listOf(
        ComportementEntry("queue-remue", "Queue qui remue", "Pas toujours synonyme de joie, il faut lire tout le corps.", "Un chien qui remue la queue n'est pas automatiquement heureux. La queue indique surtout un état d'activation émotionnelle.", "Observer l'ensemble du corps avant d'interagir.", "Penser que la queue qui bouge autorise forcément le contact."),
        ComportementEntry("queue-basse", "Queue basse ou rentrée", "Signal fréquent d'inquiétude ou de malaise.", "Quand la queue descend très bas ou se replie sous le ventre, le chien peut être impressionné, stressé ou en retrait.", "Laisser de l'espace, adoucir l'approche et réduire la pression.", "Forcer le chien à avancer, saluer ou rester dans une situation qui le gêne."),
        ComportementEntry("baillement", "Bâillement hors fatigue", "Souvent un signal d'apaisement ou de tension légère.", "Le chien peut bâiller quand il n'est pas fatigué. C'est parfois une manière de réguler son émotion.", "Ralentir, faire une pause, simplifier l'exercice ou l'interaction.", "Réduire ce signal à de la simple fatigue."),
        ComportementEntry("leche-truffe", "Lèchement rapide de truffe", "Petit signal discret de tension ou d'apaisement.", "Ce coup de langue rapide apparaît souvent quand le chien essaie de se calmer ou d'apaiser l'échange.", "Se mettre légèrement de côté et laisser davantage d'initiative au chien.", "Continuer à insister physiquement ou verbalement."),
        ComportementEntry("tourne-tete", "Tourner la tête", "Le chien cherche souvent à éviter la pression.", "Tourner la tête est une façon polie de rendre l'échange moins direct.", "Adoucir sa posture et diminuer la pression sociale.", "Interpréter cela comme de l'ignorance ou un refus d'obéir."),
        ComportementEntry("oreilles-arriere", "Oreilles plaquées en arrière", "Signal à lire avec le reste du corps.", "Des oreilles en arrière peuvent accompagner la peur, l'inconfort ou une émotion intense.", "Lire la posture globale et donner du temps au chien.", "Analyser un seul signal sans tenir compte du contexte."),
        ComportementEntry("corps-fige", "Corps figé", "Signal important, souvent juste avant une réaction.", "Le corps figé est un arrêt du mouvement. Le chien suspend son comportement car il évalue la situation.", "Interrompre l'approche et augmenter la distance.", "Continuer à toucher ou à approcher un chien figé."),
        ComportementEntry("grognement", "Grognement", "Avertissement utile et précieux.", "Le grognement est une communication claire qui dit que le chien n'est pas à l'aise. Punir ce signal n'aide pas.", "Arrêter la source d'inconfort et analyser calmement la situation.", "Punir, défier ou provoquer le chien."),
        ComportementEntry("montre-dents", "Montrer les dents", "Le niveau d'alerte devient plus élevé.", "Quand le chien montre les dents, il exprime une limite très claire.", "Créer immédiatement de la distance sans gestes brusques.", "Chercher le rapport de force."),
        ComportementEntry("aplati-sol", "Se coucher ventre au sol", "Peut traduire peur, inhibition ou repli.", "Un chien qui s'aplatit essaie souvent de se faire discret dans une situation qu'il vit mal.", "Rendre la situation plus prévisible et plus calme.", "Tirer sur la laisse pour le faire avancer."),
        ComportementEntry("sur-le-dos", "Se mettre sur le dos", "Pas toujours une invitation aux caresses.", "Cette posture peut exprimer de la vulnérabilité ou une tentative d'apaisement.", "Observer avant de toucher, surtout si le chien paraît tendu.", "Caresser automatiquement le ventre."),
        ComportementEntry("patte-levee", "Patte avant levée", "Souvent associée à l'hésitation ou à l'analyse.", "Une patte levée peut montrer que le chien observe, hésite ou évalue la situation.", "Lui laisser du temps pour comprendre.", "Prendre ce signal uniquement pour une posture mignonne."),
        ComportementEntry("secouement", "Secouement du corps", "Façon fréquente d'évacuer une tension.", "Le chien peut se secouer après une rencontre ou une émotion forte.", "Laisser ce moment de relâchement exister.", "Réenchaîner immédiatement sur quelque chose de trop intense."),
        ComportementEntry("haletement", "Halètement sans effort", "Peut révéler stress, chaleur ou inconfort.", "Le halètement n'est pas toujours lié à l'exercice. Il peut accompagner une tension émotionnelle.", "Vérifier le contexte et surveiller si cela se répète.", "Attribuer automatiquement cela à de la simple excitation."),
        ComportementEntry("aboiement-alerte", "Aboiement d'alerte", "Le chien signale une présence ou un changement.", "Face à un bruit ou une arrivée inhabituelle, le chien peut aboyer pour prévenir.", "Rester calme puis rediriger vers un comportement plus posé.", "Crier en retour."),
        ComportementEntry("aboiement-frustration", "Aboiement de frustration", "Le chien gère mal l'attente ou la privation d'accès.", "Quand une porte reste fermée ou qu'une activité attendue tarde, certains chiens aboient par frustration.", "Travailler l'attente progressivement et valoriser le calme.", "Multiplier les ordres quand le chien déborde déjà."),
        ComportementEntry("approche-arc", "Approche en arc de cercle", "Code social poli chez le chien.", "Les chiens équilibrés évitent souvent l'approche frontale. Ils contournent légèrement et gèrent mieux la distance.", "Respecter les approches indirectes, surtout entre chiens.", "Forcer des rencontres frontales, laisse tendue."),
        ComportementEntry("renifle-sol", "Renifler le sol soudainement", "Peut aider le chien à faire baisser la pression.", "Renifler peut être un moyen de décompression dans une situation émotionnellement chargée.", "Laisser ce sas de décompression exister.", "Tirer immédiatement sur la laisse pour récupérer l'attention."),
        ComportementEntry("appel-au-jeu", "Posture d'invitation au jeu", "Avant-main basse, arrière-train relevé, gestes souples.", "La révérence de jeu sert à indiquer une intention ludique.", "Vérifier que l'autre partenaire répond avec plaisir.", "Confondre agitation brusque et vrai jeu partagé."),
        ComportementEntry("suit-humain", "Suit son humain partout", "Peut être banal ou signaler une dépendance.", "Certains chiens suivent par habitude sociale. D'autres montrent un attachement plus anxieux.", "Observer les réactions lors des absences courtes.", "Voir ce comportement uniquement comme une preuve d'amour."),
        ComportementEntry("destruction-absence", "Destructions en absence", "Souvent liées au stress, à l'ennui ou à la solitude.", "Un chien qui détruit quand il est seul n'agit pas par vengeance.", "Revoir la gestion de l'absence et enrichir l'environnement.", "Punir après coup."),
        ComportementEntry("hypervigilance", "Hypervigilance", "Le chien semble constamment sur le qui-vive.", "Un chien hypervigilant surveille beaucoup son environnement et réagit vite aux changements.", "Augmenter la prévisibilité, les temps calmes et la sécurité du quotidien.", "Le saturer de stimulations pour l'habituer trop vite."),
        ComportementEntry("coup-de-chaleur", "Coup de chaleur", "Une urgence vétérinaire qui demande une réaction rapide et les bons gestes.", "Le chien régule mal sa température par la peau et compte surtout sur le halètement. En cas de forte chaleur, d'effort ou de manque d'ombre et d'eau, sa température corporelle peut monter dangereusement en quelques minutes. Les races brachycéphales (bouledogues, carlins...), les chiens âgés, en surpoids ou à pelage épais sont particulièrement à risque. Les signes d'alerte incluent un halètement intense, une salivation excessive, des gencives rouge foncé ou bleutées, des vomissements, une désorientation ou un effondrement.", "Déplacez immédiatement le chien à l'ombre ou au frais, mouillez-le à l'eau tiède (jamais glacée) sur le corps et les pattes, proposez de l'eau à volonté sans forcer, et contactez un vétérinaire en urgence même si l'état semble s'améliorer.", "Utiliser de l'eau glacée ou des packs de glace directement sur la peau, forcer le chien à boire d'un coup, ou attendre de voir si ça passe avant d'appeler un vétérinaire.")
    ),
    listOf(
        ComportementEntry("queue-remue", "Wagging tail", "Not always a sign of joy — read the whole body.", "A wagging tail does not automatically mean the dog is happy. The tail mainly indicates a state of emotional activation.", "Observe the whole body before interacting.", "Assuming a wagging tail automatically allows contact."),
        ComportementEntry("queue-basse", "Low or tucked tail", "A frequent signal of worry or discomfort.", "When the tail drops very low or tucks under the belly, the dog may be intimidated, stressed or withdrawing.", "Give space, soften the approach and reduce pressure.", "Forcing the dog to advance, greet or stay in a situation that bothers them."),
        ComportementEntry("baillement", "Yawning when not tired", "Often a calming signal or a sign of mild tension.", "The dog may yawn when not tired. It is sometimes a way to regulate emotion.", "Slow down, take a break, simplify the exercise or interaction.", "Reducing this signal to simple fatigue."),
        ComportementEntry("leche-truffe", "Quick nose lick", "A subtle signal of tension or appeasement.", "This quick tongue flick often appears when the dog tries to calm themselves or ease the exchange.", "Turn slightly to the side and let the dog take more of the initiative.", "Continuing to push physically or verbally."),
        ComportementEntry("tourne-tete", "Turning the head away", "The dog is often trying to avoid pressure.", "Turning the head is a polite way to make the exchange less direct.", "Soften your posture and reduce social pressure.", "Interpreting this as ignoring you or refusing to obey."),
        ComportementEntry("oreilles-arriere", "Ears pinned back", "A signal to read with the rest of the body.", "Ears back can accompany fear, discomfort or intense emotion.", "Read the overall posture and give the dog time.", "Analyzing a single signal without considering context."),
        ComportementEntry("corps-fige", "Frozen body", "An important signal, often just before a reaction.", "Freezing is a sudden halt in movement. The dog suspends their behavior because they are assessing the situation.", "Interrupt the approach and increase distance.", "Continuing to touch or approach a frozen dog."),
        ComportementEntry("grognement", "Growling", "A useful and valuable warning.", "A growl is clear communication saying the dog is not comfortable. Punishing this signal does not help.", "Stop the source of discomfort and calmly assess the situation.", "Punishing, challenging or provoking the dog."),
        ComportementEntry("montre-dents", "Showing teeth", "The alert level is rising.", "When the dog shows their teeth, they are expressing a very clear boundary.", "Create distance immediately without sudden movements.", "Looking for a power struggle."),
        ComportementEntry("aplati-sol", "Flattening against the ground", "Can express fear, inhibition or withdrawal.", "A dog that flattens themselves is often trying to make themselves small in a situation they find hard to cope with.", "Make the situation more predictable and calm.", "Pulling on the leash to make them move forward."),
        ComportementEntry("sur-le-dos", "Rolling onto their back", "Not always an invitation to be petted.", "This posture can express vulnerability or an attempt at appeasement.", "Observe before touching, especially if the dog seems tense.", "Automatically rubbing their belly."),
        ComportementEntry("patte-levee", "Raised front paw", "Often associated with hesitation or analysis.", "A raised paw can show that the dog is observing, hesitating or assessing the situation.", "Give them time to understand.", "Seeing this signal as nothing more than a cute pose."),
        ComportementEntry("secouement", "Body shake", "A frequent way to release tension.", "The dog may shake after a meeting or a strong emotion.", "Let this moment of release happen.", "Moving straight on to something too intense."),
        ComportementEntry("haletement", "Panting at rest", "Can reveal stress, heat or discomfort.", "Panting is not always linked to exercise. It can accompany emotional tension.", "Check the context and watch whether it happens again.", "Automatically attributing this to simple excitement."),
        ComportementEntry("aboiement-alerte", "Alert barking", "The dog is signaling a presence or change.", "Faced with an unusual noise or arrival, the dog may bark to warn.", "Stay calm, then redirect the dog toward a calmer behavior.", "Shouting back."),
        ComportementEntry("aboiement-frustration", "Frustration barking", "The dog is struggling with waiting or restricted access.", "When a door stays closed or an expected activity is delayed, some dogs bark out of frustration.", "Work on waiting gradually and reward calm.", "Piling on commands when the dog is already overwhelmed."),
        ComportementEntry("approche-arc", "Approaching in an arc", "A polite social code for dogs.", "Balanced dogs often avoid frontal approaches. They curve slightly and manage distance better.", "Respect indirect approaches, especially between dogs.", "Forcing frontal meetings with a taut leash."),
        ComportementEntry("renifle-sol", "Suddenly sniffing the ground", "Can help the dog release pressure.", "Sniffing can be a way to decompress in an emotionally charged situation.", "Allow this moment of decompression.", "Immediately pulling on the leash to regain attention."),
        ComportementEntry("appel-au-jeu", "Play bow", "Front end low, rear end raised, loose movements.", "The play bow signals a playful intention.", "Check that the other dog is happy to join in.", "Confusing sudden agitation with real shared play."),
        ComportementEntry("suit-humain", "Follows their owner everywhere", "Can be normal or signal dependency.", "Some dogs follow out of social habit. Others show a more anxious attachment.", "Observe reactions during short absences.", "Seeing this behavior only as proof of love."),
        ComportementEntry("destruction-absence", "Destruction during absences", "Often linked to stress, boredom or loneliness.", "A dog that destroys things when left alone is not acting out of revenge.", "Rethink how absences are handled and enrich the environment.", "Punishing after the fact."),
        ComportementEntry("hypervigilance", "Hypervigilance", "The dog seems constantly on alert.", "A hypervigilant dog watches their environment a lot and reacts quickly to changes.", "Increase predictability, calm times and daily security.", "Overwhelming them with stimulation to get them used to things too quickly."),
        ComportementEntry("coup-de-chaleur", "Heatstroke", "A veterinary emergency requiring quick action and the right response.", "Dogs regulate their temperature poorly through the skin and rely mainly on panting. In hot weather, after exertion, or without shade and water, body temperature can rise dangerously within minutes. Brachycephalic breeds (bulldogs, pugs...), older dogs, overweight dogs or those with a thick coat are particularly at risk. Warning signs include intense panting, excessive drooling, dark red or bluish gums, vomiting, disorientation or collapse.", "Immediately move the dog to shade or a cool area, wet the body and paws with lukewarm water (never ice-cold), offer water freely without forcing, and contact a vet urgently even if the dog seems to improve.", "Using ice-cold water or ice packs directly on the skin, forcing the dog to drink all at once, or waiting to see if it passes before calling a vet.")
    ),
    listOf(
        ComportementEntry("queue-remue", "Wedelnder Schwanz", "Nicht immer ein Zeichen von Freude – man muss den ganzen Körper lesen.", "Ein Hund, der mit dem Schwanz wedelt, ist nicht automatisch glücklich. Der Schwanz zeigt vor allem einen Zustand emotionaler Aktivierung an.", "Den ganzen Körper beobachten, bevor man interagiert.", "Zu glauben, dass ein wedelnder Schwanz den Kontakt automatisch erlaubt."),
        ComportementEntry("queue-basse", "Tief getragener oder eingezogener Schwanz", "Häufiges Zeichen von Unruhe oder Unbehagen.", "Wenn der Schwanz sehr tief sinkt oder unter den Bauch geklemmt wird, kann der Hund eingeschüchtert oder gestresst sein oder sich zurückziehen.", "Raum lassen, die Annäherung sanfter gestalten und den Druck verringern.", "Den Hund zwingen, vorwärtszugehen, zu begrüßen oder in einer Situation zu bleiben, die ihm unangenehm ist."),
        ComportementEntry("baillement", "Gähnen ohne Müdigkeit", "Oft ein Beschwichtigungssignal oder Zeichen leichter Anspannung.", "Der Hund kann gähnen, ohne müde zu sein. Manchmal ist es eine Art, seine Emotionen zu regulieren.", "Langsamer werden, eine Pause machen, die Übung oder Interaktion vereinfachen.", "Dieses Signal auf bloße Müdigkeit zu reduzieren."),
        ComportementEntry("leche-truffe", "Schnelles Lecken über die Nase", "Kleines, unauffälliges Signal von Anspannung oder Beschwichtigung.", "Dieses kurze Züngeln tritt oft auf, wenn der Hund versucht, sich zu beruhigen oder die Begegnung zu entspannen.", "Sich leicht seitlich stellen und dem Hund mehr Initiative lassen.", "Körperlich oder mit Worten weiter drängen."),
        ComportementEntry("tourne-tete", "Den Kopf abwenden", "Der Hund versucht oft, Druck zu vermeiden.", "Den Kopf abzuwenden ist eine höfliche Art, die Begegnung weniger direkt zu machen.", "Die eigene Haltung entspannen und den sozialen Druck verringern.", "Das als Ignorieren oder Ungehorsam deuten."),
        ComportementEntry("oreilles-arriere", "Nach hinten angelegte Ohren", "Ein Signal, das zusammen mit der übrigen Körpersprache gelesen werden sollte.", "Nach hinten gelegte Ohren können Angst, Unbehagen oder eine starke Emotion begleiten.", "Die gesamte Körperhaltung lesen und dem Hund Zeit geben.", "Ein einzelnes Signal ohne Berücksichtigung des Kontexts deuten."),
        ComportementEntry("corps-fige", "Erstarrter Körper", "Wichtiges Signal, oft kurz vor einer Reaktion.", "Das Erstarren ist ein Innehalten der Bewegung. Der Hund unterbricht sein Verhalten, weil er die Situation einschätzt.", "Die Annäherung abbrechen und den Abstand vergrößern.", "Einen erstarrten Hund weiter berühren oder sich ihm weiter nähern."),
        ComportementEntry("grognement", "Knurren", "Eine nützliche und wertvolle Warnung.", "Knurren ist eine klare Mitteilung, dass sich der Hund nicht wohlfühlt. Dieses Signal zu bestrafen, hilft nicht.", "Die Ursache des Unbehagens beseitigen und die Situation in Ruhe analysieren.", "Den Hund bestrafen, herausfordern oder provozieren."),
        ComportementEntry("montre-dents", "Zähne zeigen", "Die Alarmstufe steigt.", "Wenn der Hund die Zähne zeigt, drückt er eine sehr deutliche Grenze aus.", "Sofort Abstand schaffen, ohne hastige Bewegungen.", "Einen Machtkampf suchen."),
        ComportementEntry("aplati-sol", "Sich flach auf den Boden legen", "Kann Angst, Hemmung oder Rückzug ausdrücken.", "Ein Hund, der sich flach macht, versucht oft, sich in einer Situation, die den Hund überfordert, unauffällig zu machen.", "Die Situation vorhersehbarer und ruhiger gestalten.", "An der Leine ziehen, damit er weitergeht."),
        ComportementEntry("sur-le-dos", "Sich auf den Rücken legen", "Nicht immer eine Einladung zum Streicheln.", "Diese Haltung kann Verletzlichkeit oder einen Beschwichtigungsversuch ausdrücken.", "Beobachten, bevor man den Hund berührt, vor allem wenn der Hund angespannt wirkt.", "Automatisch den Bauch streicheln."),
        ComportementEntry("patte-levee", "Angehobene Vorderpfote", "Oft verbunden mit Zögern oder Abwägen.", "Eine angehobene Pfote kann zeigen, dass der Hund beobachtet, zögert oder die Situation einschätzt.", "Ihm Zeit lassen, die Situation zu verstehen.", "Dieses Signal nur als niedliche Pose ansehen."),
        ComportementEntry("secouement", "Sich schütteln", "Häufige Art, Anspannung loszuwerden.", "Der Hund kann sich nach einer Begegnung oder einer starken Emotion schütteln.", "Diesen Moment der Entspannung zulassen.", "Sofort mit etwas zu Intensivem weitermachen."),
        ComportementEntry("haletement", "Hecheln ohne Anstrengung", "Kann Stress, Hitze oder Unbehagen verraten.", "Hecheln hängt nicht immer mit Bewegung zusammen. Es kann eine emotionale Anspannung begleiten.", "Den Kontext prüfen und beobachten, ob es sich wiederholt.", "Das automatisch bloßer Aufregung zuschreiben."),
        ComportementEntry("aboiement-alerte", "Warnbellen", "Der Hund meldet eine Anwesenheit oder eine Veränderung.", "Bei einem ungewohnten Geräusch oder Besuch kann der Hund bellen, um zu warnen.", "Ruhig bleiben und den Hund dann zu einem ruhigeren Verhalten umlenken.", "Zurückschreien."),
        ComportementEntry("aboiement-frustration", "Frustrationsbellen", "Der Hund kommt schlecht mit Warten oder verwehrtem Zugang zurecht.", "Wenn eine Tür geschlossen bleibt oder eine erwartete Aktivität auf sich warten lässt, bellen manche Hunde aus Frust.", "Das Warten schrittweise üben und Ruhe belohnen.", "Immer mehr Kommandos geben, wenn der Hund schon überdreht ist."),
        ComportementEntry("approche-arc", "Annäherung im Bogen", "Eine höfliche Umgangsform unter Hunden.", "Ausgeglichene Hunde vermeiden oft die frontale Annäherung. Sie gehen in einem leichten Bogen und halten besser Abstand.", "Indirekte Annäherungen respektieren, vor allem zwischen Hunden.", "Frontale Begegnungen mit straffer Leine erzwingen."),
        ComportementEntry("renifle-sol", "Plötzlich am Boden schnüffeln", "Kann dem Hund helfen, den Druck zu senken.", "Schnüffeln kann eine Art sein, in einer emotional aufgeladenen Situation Druck abzubauen.", "Diesen Moment des Druckabbaus zulassen.", "Sofort an der Leine ziehen, um die Aufmerksamkeit zurückzuholen."),
        ComportementEntry("appel-au-jeu", "Spielaufforderung", "Vorderkörper unten, Hinterteil hoch, lockere Bewegungen.", "Die Spielverbeugung zeigt eine spielerische Absicht an.", "Prüfen, ob der andere Hund mit Freude darauf eingeht.", "Plötzliche Aufregung mit echtem gemeinsamem Spiel verwechseln."),
        ComportementEntry("suit-humain", "Folgt seinem Menschen überallhin", "Kann normal sein oder auf eine Abhängigkeit hinweisen.", "Manche Hunde folgen aus sozialer Gewohnheit. Andere zeigen eine eher ängstliche Bindung.", "Die Reaktionen bei kurzen Abwesenheiten beobachten.", "Dieses Verhalten nur als Liebesbeweis sehen."),
        ComportementEntry("destruction-absence", "Zerstörung während der Abwesenheit", "Oft verbunden mit Stress, Langeweile oder Einsamkeit.", "Ein Hund, der zerstört, wenn er allein ist, handelt nicht aus Rache.", "Den Umgang mit Abwesenheiten überdenken und die Umgebung bereichern.", "Im Nachhinein bestrafen."),
        ComportementEntry("hypervigilance", "Hypervigilanz", "Der Hund scheint ständig auf der Hut zu sein.", "Ein hypervigilanter Hund überwacht seine Umgebung stark und reagiert schnell auf Veränderungen.", "Mehr Vorhersehbarkeit, Ruhezeiten und Sicherheit im Alltag schaffen.", "Den Hund mit Reizen überfluten, um eine zu schnelle Gewöhnung zu erzwingen."),
        ComportementEntry("coup-de-chaleur", "Hitzschlag", "Ein tierärztlicher Notfall, der schnelles Handeln und die richtigen Handgriffe erfordert.", "Hunde regulieren ihre Temperatur schlecht über die Haut und sind vor allem auf das Hecheln angewiesen. Bei großer Hitze, Anstrengung oder fehlendem Schatten und Wasser kann ihre Körpertemperatur innerhalb weniger Minuten gefährlich ansteigen. Kurzköpfige Rassen (Bulldoggen, Möpse …), ältere, übergewichtige oder dicht behaarte Hunde sind besonders gefährdet. Warnzeichen sind starkes Hecheln, übermäßiges Speicheln, dunkelrotes oder bläuliches Zahnfleisch, Erbrechen, Orientierungslosigkeit oder ein Zusammenbruch.", "Bringen Sie den Hund sofort in den Schatten oder an einen kühlen Ort, machen Sie Körper und Pfoten mit lauwarmem (niemals eiskaltem) Wasser nass, bieten Sie ihm Wasser nach Belieben an, ohne zu zwingen, und kontaktieren Sie umgehend einen Tierarzt, auch wenn es ihm besser zu gehen scheint.", "Eiskaltes Wasser oder Eisbeutel direkt auf der Haut verwenden, den Hund zwingen, auf einmal viel zu trinken, oder abwarten, ob es vorbeigeht, bevor man einen Tierarzt ruft.")
    ),
    listOf(
        ComportementEntry("queue-remue", "Cola que se mueve", "No siempre es sinónimo de alegría: hay que leer todo el cuerpo.", "Un perro que mueve la cola no está automáticamente feliz. La cola indica sobre todo un estado de activación emocional.", "Observar todo el cuerpo antes de interactuar.", "Pensar que una cola que se mueve siempre autoriza el contacto."),
        ComportementEntry("queue-basse", "Cola baja o entre las patas", "Una señal frecuente de inquietud o malestar.", "Cuando la cola baja mucho o se esconde bajo el vientre, el perro puede estar intimidado, estresado o retraído.", "Dejar espacio, suavizar el acercamiento y reducir la presión.", "Obligar al perro a avanzar, saludar o quedarse en una situación que le incomoda."),
        ComportementEntry("baillement", "Bostezo sin cansancio", "A menudo una señal de calma o de tensión leve.", "El perro puede bostezar sin estar cansado. A veces es una forma de regular su emoción.", "Ir más despacio, hacer una pausa, simplificar el ejercicio o la interacción.", "Reducir esta señal a simple cansancio."),
        ComportementEntry("leche-truffe", "Lamerse el hocico rápidamente", "Una pequeña señal discreta de tensión o de calma.", "Este rápido lametón suele aparecer cuando el perro intenta calmarse o calmar la interacción.", "Ponerse ligeramente de lado y dejar más iniciativa al perro.", "Seguir insistiendo física o verbalmente."),
        ComportementEntry("tourne-tete", "Girar la cabeza", "El perro suele intentar evitar la presión.", "Girar la cabeza es una forma educada de hacer el intercambio menos directo.", "Suavizar la postura y reducir la presión social.", "Interpretarlo como que te está ignorando o como una negativa a obedecer."),
        ComportementEntry("oreilles-arriere", "Orejas pegadas hacia atrás", "Una señal que hay que leer junto con el resto del cuerpo.", "Las orejas hacia atrás pueden acompañar el miedo, la incomodidad o una emoción intensa.", "Leer la postura global y dar tiempo al perro.", "Analizar una sola señal sin tener en cuenta el contexto."),
        ComportementEntry("corps-fige", "Cuerpo inmóvil", "Una señal importante, a menudo justo antes de una reacción.", "Quedarse inmóvil es detener el movimiento de golpe. El perro suspende su comportamiento porque está evaluando la situación.", "Interrumpir el acercamiento y aumentar la distancia.", "Seguir tocando o acercándose a un perro inmóvil."),
        ComportementEntry("grognement", "Gruñido", "Un aviso útil y valioso.", "El gruñido es una comunicación clara que dice que el perro no está cómodo. Castigar esta señal no ayuda.", "Detener la fuente de incomodidad y analizar la situación con calma.", "Castigar, desafiar o provocar al perro."),
        ComportementEntry("montre-dents", "Mostrar los dientes", "El nivel de alerta sube.", "Cuando el perro muestra los dientes, expresa un límite muy claro.", "Crear distancia de inmediato, sin gestos bruscos.", "Buscar un enfrentamiento de fuerza."),
        ComportementEntry("aplati-sol", "Tumbarse pegado al suelo", "Puede expresar miedo, inhibición o retraimiento.", "Un perro que se aplasta contra el suelo suele intentar pasar desapercibido en una situación que vive mal.", "Hacer la situación más predecible y tranquila.", "Tirar de la correa para hacerlo avanzar."),
        ComportementEntry("sur-le-dos", "Ponerse panza arriba", "No siempre es una invitación a las caricias.", "Esta postura puede expresar vulnerabilidad o un intento de calmar la situación.", "Observar antes de tocar, sobre todo si el perro parece tenso.", "Acariciarle la panza de forma automática."),
        ComportementEntry("patte-levee", "Pata delantera levantada", "A menudo asociada a la duda o al análisis.", "Una pata levantada puede mostrar que el perro observa, duda o evalúa la situación.", "Darle tiempo para entender.", "Tomar esta señal solo como una postura bonita."),
        ComportementEntry("secouement", "Sacudirse el cuerpo", "Una forma frecuente de liberar tensión.", "El perro puede sacudirse después de un encuentro o de una emoción fuerte.", "Dejar que ocurra este momento de relajación.", "Pasar enseguida a algo demasiado intenso."),
        ComportementEntry("haletement", "Jadeo sin esfuerzo", "Puede revelar estrés, calor o incomodidad.", "El jadeo no siempre está relacionado con el ejercicio. Puede acompañar una tensión emocional.", "Revisar el contexto y vigilar si se repite.", "Atribuirlo automáticamente a una simple excitación."),
        ComportementEntry("aboiement-alerte", "Ladrido de alerta", "El perro avisa de una presencia o de un cambio.", "Ante un ruido o una llegada inusual, el perro puede ladrar para avisar.", "Mantener la calma y luego redirigirlo hacia un comportamiento más tranquilo.", "Gritarle a su vez."),
        ComportementEntry("aboiement-frustration", "Ladrido de frustración", "Al perro le cuesta manejar la espera o que se le impida el acceso.", "Cuando una puerta sigue cerrada o una actividad esperada se retrasa, algunos perros ladran por frustración.", "Trabajar la espera de forma progresiva y premiar la calma.", "Multiplicar las órdenes cuando el perro ya está desbordado."),
        ComportementEntry("approche-arc", "Acercamiento en arco", "Un código social educado entre perros.", "Los perros equilibrados suelen evitar el acercamiento frontal. Rodean ligeramente y manejan mejor la distancia.", "Respetar los acercamientos indirectos, sobre todo entre perros.", "Forzar encuentros frontales con la correa tensa."),
        ComportementEntry("renifle-sol", "Olfatear el suelo de repente", "Puede ayudar al perro a bajar la presión.", "Olfatear puede ser una forma de descomprimir en una situación cargada emocionalmente.", "Dejar que exista este momento de descompresión.", "Tirar de inmediato de la correa para recuperar su atención."),
        ComportementEntry("appel-au-jeu", "Postura de invitación al juego", "Parte delantera baja, parte trasera levantada, movimientos sueltos.", "La reverencia de juego sirve para indicar una intención de jugar.", "Comprobar que el otro perro responde con ganas.", "Confundir una agitación brusca con un verdadero juego compartido."),
        ComportementEntry("suit-humain", "Sigue a su humano a todas partes", "Puede ser normal o indicar una dependencia.", "Algunos perros siguen a su humano por costumbre social. Otros muestran un apego más ansioso.", "Observar sus reacciones durante ausencias cortas.", "Ver este comportamiento solo como una prueba de amor."),
        ComportementEntry("destruction-absence", "Destrozos en tu ausencia", "A menudo relacionados con el estrés, el aburrimiento o la soledad.", "Un perro que destroza cosas cuando está solo no actúa por venganza.", "Revisar cómo se manejan las ausencias y enriquecer el entorno.", "Castigar después de los hechos."),
        ComportementEntry("hypervigilance", "Hipervigilancia", "El perro parece estar siempre alerta.", "Un perro hipervigilante vigila mucho su entorno y reacciona rápido a los cambios.", "Aumentar la previsibilidad, los momentos de calma y la seguridad en el día a día.", "Saturarlo de estímulos para que se acostumbre demasiado rápido."),
        ComportementEntry("coup-de-chaleur", "Golpe de calor", "Una urgencia veterinaria que exige reaccionar rápido y con los gestos adecuados.", "El perro regula mal su temperatura a través de la piel y depende sobre todo del jadeo. Con mucho calor, después de un esfuerzo o sin sombra ni agua, su temperatura corporal puede subir peligrosamente en pocos minutos. Las razas braquicéfalas (bulldogs, pugs...), los perros mayores, con sobrepeso o de pelo espeso tienen un riesgo especial. Las señales de alerta incluyen un jadeo intenso, salivación excesiva, encías rojo oscuro o azuladas, vómitos, desorientación o colapso.", "Lleva de inmediato al perro a la sombra o a un lugar fresco, mójale el cuerpo y las patas con agua tibia (nunca helada), ofrécele agua a voluntad sin obligarlo y llama de urgencia a un veterinario aunque parezca mejorar.", "Usar agua helada o bolsas de hielo directamente sobre la piel, obligar al perro a beber de golpe o esperar a ver si se le pasa antes de llamar al veterinario.")
    )
)

fun getComportementEntryById(id: String): ComportementEntry? = comportementEntries().firstOrNull { it.id == id }

@Composable
fun ComprendreMonChienTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        typography = MaterialTheme.typography.copy(
            headlineLarge = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
            headlineMedium = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
            headlineSmall = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            titleLarge = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            titleMedium = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
            bodyLarge = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
        ),
        content = content
    )
}

@Composable
fun AppBackground(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    val brush = if (isSystemInDarkTheme())
        Brush.verticalGradient(listOf(Color(0xFF241B17), Color(0xFF1D1613), Color(0xFF171210)))
    else
        Brush.verticalGradient(listOf(Color(0xFFEEDFD5), Color(0xFFEAD9CD), Color(0xFFE6D3C6)))
    Box(modifier = modifier.fillMaxSize().background(brush)) {
        Box(modifier = Modifier.fillMaxSize().graphicsLayer(alpha = 0.08f).background(Brush.radialGradient(colors = listOf(Color.White, Color.Transparent))))
        content()
    }
}

@Composable
fun EditorialContainer(modifier: Modifier = Modifier, maxWidth: Int = 760, content: @Composable ColumnScope.() -> Unit) {
    Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
        Column(modifier = Modifier.fillMaxWidth().widthIn(max = maxWidth.dp), content = content)
    }
}

@Composable
fun PremiumCard(modifier: Modifier = Modifier, contentPadding: PaddingValues = PaddingValues(22.dp), centered: Boolean = false, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = modifier.fillMaxWidth(), shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = if (isSystemInDarkTheme()) Color(0xFF231B17) else PremiumPalette.PaperSoft),
        border = BorderStroke(1.dp, if (isSystemInDarkTheme()) Color(0xFF56433B) else PremiumPalette.Border),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(contentPadding), horizontalAlignment = if (centered) Alignment.CenterHorizontally else Alignment.Start) { content() }
    }
}

@Composable
fun AccentChip(text: String) {
    Box(modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(if (isSystemInDarkTheme()) Color(0xFF342923) else Color(0xFFF0E5DC)).padding(horizontal = 12.dp, vertical = 7.dp)) {
        Text(text, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun SectionChip(text: String) {
    Box(modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(if (isSystemInDarkTheme()) Color(0xFF3D2920) else Color(0xFFEDD8CC)).padding(horizontal = 14.dp, vertical = 8.dp)) {
        Text(text, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, color = marronTexte())
    }
}

@Composable
fun EditorialKicker(text: String, centered: Boolean = false) {
    Text(text.uppercase(), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = if (centered) TextAlign.Center else TextAlign.Start, modifier = Modifier.fillMaxWidth())
}

@Composable
fun PrimaryGlowButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true, leading: (@Composable () -> Unit)? = null) {
    Button(onClick = onClick, enabled = enabled, modifier = modifier.fillMaxWidth().heightIn(min = 58.dp), shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(containerColor = PremiumPalette.Primary, contentColor = Color.White, disabledContainerColor = Color(0xFFCFB3A5), disabledContentColor = Color.White.copy(alpha = 0.8f))
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            leading?.invoke()
            if (leading != null) Spacer(modifier = Modifier.width(8.dp))
            Text(text, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun SecondaryPremiumButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, leading: (@Composable () -> Unit)? = null) {
    Button(onClick = onClick, modifier = modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(containerColor = if (isSystemInDarkTheme()) Color(0xFF342923) else Color(0xFFF0E5DC), contentColor = MaterialTheme.colorScheme.onSurface)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            leading?.invoke()
            if (leading != null) Spacer(modifier = Modifier.width(8.dp))
            Text(text)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PremiumTopBar(title: String, onBack: (() -> Unit)?) {
    CenterAlignedTopAppBar(
        title = { Text(title, color = MaterialTheme.colorScheme.onBackground, style = MaterialTheme.typography.titleLarge) },
        navigationIcon = { if (onBack != null) IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = strContentDescRetour(), tint = MaterialTheme.colorScheme.onBackground) } },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
    )
}

@Composable
fun ChargementMinimal() {
    AppBackground { Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = PremiumPalette.Primary) } }
}

@Composable
fun ChargementAnalyseScreen(modifier: Modifier = Modifier, onTermine: () -> Unit) {
    val messages = strChargementMessages()
    var messageIndex by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) { repeat(messages.size) { messageIndex = it; delay(700) }; delay(400); onTermine() }
    val infiniteTransition = rememberInfiniteTransition(label = "dots")
    val dot1Alpha by infiniteTransition.animateFloat(0.3f, 1f, infiniteRepeatable(tween(600, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "d1")
    val dot2Alpha by infiniteTransition.animateFloat(0.3f, 1f, infiniteRepeatable(tween(600, delayMillis = 200, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "d2")
    val dot3Alpha by infiniteTransition.animateFloat(0.3f, 1f, infiniteRepeatable(tween(600, delayMillis = 400, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "d3")
    AppBackground {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(28.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(modifier = Modifier.size(14.dp).alpha(dot1Alpha).background(PremiumPalette.Primary, CircleShape))
                    Box(modifier = Modifier.size(14.dp).alpha(dot2Alpha).background(PremiumPalette.PrimarySoft, CircleShape))
                    Box(modifier = Modifier.size(14.dp).alpha(dot3Alpha).background(PremiumPalette.Accent, CircleShape))
                }
                Text(messages[messageIndex], style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center)
            }
        }
    }
}

@Composable
fun AccueilScreen(modifier: Modifier = Modifier, hasSavedProgress: Boolean, onCommencer: () -> Unit, onReprendre: () -> Unit, onDictionnaire: () -> Unit, onAlimentation: () -> Unit) {
    val isDark = isSystemInDarkTheme()
    val couleurPatte = if (isDark) PremiumPalette.PrimarySoft.copy(alpha = 0.09f) else PremiumPalette.Primary.copy(alpha = 0.07f)
    Box(modifier = modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val t = 20.dp.toPx()
            // une trace en haut à gauche, qui sort de l'écran
            traceDePattes(Offset(size.width * 0.04f, size.height * 0.30f), Offset(size.width * 0.30f, -t), 4, t, couleurPatte)
            // une trace en bas à droite, qui entre dans l'écran
            traceDePattes(Offset(size.width + t, size.height * 0.80f), Offset(size.width * 0.62f, size.height * 1.02f), 4, t, couleurPatte)
        }
        EditorialContainer(modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars).padding(horizontal = 20.dp, vertical = 8.dp)) {
            Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(strAppName(), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, color = marronTexte(), textAlign = TextAlign.Center)
                Text(tr("Mieux le comprendre pour mieux l'accompagner", "Understand them better to support them better", "Ihren Hund besser verstehen und besser begleiten", "Comprender mejor a tu perro para acompañarle mejor"),
                    style = styleDoux().copy(fontSize = 19.sp, lineHeight = 26.sp), color = marronTexte(), textAlign = TextAlign.Center)
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Box(modifier = Modifier.size(width = 320.dp, height = 240.dp).background(Brush.radialGradient(listOf(Color.White.copy(alpha = if (isDark) 0.06f else 0.6f), Color.Transparent))))
                    Image(painter = painterResource(id = R.drawable.logo_accueil_rogne), contentDescription = strContentDescLogo(), modifier = Modifier.widthIn(max = 300.dp).fillMaxWidth(0.82f), contentScale = ContentScale.Fit)
                }
                Text(tr("Créée par Lauréna Haroy\ncomportementaliste animalier", "Created by Lauréna Haroy\nanimal behaviorist", "Entwickelt von Lauréna Haroy\nVerhaltensberaterin für Tiere", "Creada por Lauréna Haroy\nespecialista en comportamiento animal"),
                    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(6.dp))
                PrimaryGlowButton(text = strBtnDemarrerBilan(), onClick = onCommencer, leading = { Icon(Icons.Rounded.Pets, contentDescription = null, tint = Color.White) })
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    TuileAccueil(strBtnDictionnaire(), Icons.Rounded.MenuBook, onDictionnaire, Modifier.weight(1f))
                    TuileAccueil(strBtnAlimentation(), Icons.Rounded.Star, onAlimentation, Modifier.weight(1f))
                }
                if (hasSavedProgress) SecondaryPremiumButton(text = strBtnReprendre(), onClick = onReprendre, leading = { Icon(Icons.Rounded.AutoStories, contentDescription = null) })
            }
        }
    }
}

@Composable
fun TuileAccueil(texte: String, icone: ImageVector, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val isDark = isSystemInDarkTheme()
    Card(modifier = modifier.clickable(onClick = onClick), shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF231B17) else PremiumPalette.PaperSoft),
        border = BorderStroke(1.dp, if (isDark) Color(0xFF56433B) else PremiumPalette.Border)) {
        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp, horizontal = 8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icone, contentDescription = null, tint = PremiumPalette.PrimarySoft, modifier = Modifier.size(26.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(texte, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, color = marronTexte(), textAlign = TextAlign.Center)
        }
    }
}

/** Trace de pattes discrète, de [depart] vers [arrivee], pas alternés gauche / droite. */
fun androidx.compose.ui.graphics.drawscope.DrawScope.traceDePattes(depart: Offset, arrivee: Offset, nombre: Int, taille: Float, couleur: Color) {
    val dx = arrivee.x - depart.x; val dy = arrivee.y - depart.y
    val longueur = kotlin.math.sqrt(dx * dx + dy * dy)
    val ux = dx / longueur; val uy = dy / longueur
    val angle = Math.toDegrees(kotlin.math.atan2(uy.toDouble(), ux.toDouble())).toFloat() + 90f
    for (i in 0 until nombre) {
        val f = (i + 0.5f) / nombre
        val cote = if (i % 2 == 0) -0.45f else 0.45f
        val c = Offset(depart.x + dx * f - uy * cote * taille, depart.y + dy * f + ux * cote * taille)
        rotate(angle, pivot = c) {
            drawOval(couleur, topLeft = Offset(c.x - 0.5f * taille, c.y - 0.15f * taille), size = Size(taille, 0.82f * taille))
            for ((ox, oy) in listOf(-0.56f to -0.42f, -0.2f to -0.78f, 0.2f to -0.78f, 0.56f to -0.42f)) {
                drawOval(couleur, topLeft = Offset(c.x + ox * taille - 0.15f * taille, c.y + oy * taille - 0.2f * taille), size = Size(0.3f * taille, 0.4f * taille))
            }
        }
    }
}

@Composable
fun IntroductionScreen(modifier: Modifier = Modifier, onCommencer: () -> Unit) {
    EditorialContainer(modifier = modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars).padding(horizontal = 20.dp, vertical = 8.dp)) {
        Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.height(8.dp))
            PremiumCard(centered = true) {
                EditorialKicker(strIntroKicker(), centered = true); Spacer(modifier = Modifier.height(12.dp))
                Text(strIntroDuree(), style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
            }
            PremiumCard {
                EditorialKicker(strIntroExplorerKicker()); Spacer(modifier = Modifier.height(14.dp))
                Bullet(strIntroExplorer1()); Spacer(modifier = Modifier.height(8.dp))
                Bullet(strIntroExplorer2()); Spacer(modifier = Modifier.height(8.dp))
                Bullet(strIntroExplorer3()); Spacer(modifier = Modifier.height(8.dp))
                Bullet(strIntroExplorer4())
            }
            Spacer(modifier = Modifier.height(4.dp))
            PrimaryGlowButton(text = strBtnCommencer(), onClick = onCommencer, leading = { Icon(Icons.Rounded.Pets, contentDescription = null, tint = Color.White) })
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}


@Composable
fun QuestionnaireScreen(
    modifier: Modifier = Modifier, question: Question, progress: Float,
    numero: Int, total: Int, nomChien: String = "", valeurTexte: String,
    choixSelectionne: Int?, onValeurChangee: (String) -> Unit,
    onChoixSelectionne: (Int) -> Unit, onSuivant: () -> Unit
) {
    val titreSection = strTitreSection(question.id)
    val boutonActif = when (question) { is QuestionTexte -> valeurTexte.isNotBlank(); is QuestionChoix -> choixSelectionne != null }
    val scrollStateQuestion = rememberScrollState()
    LaunchedEffect(question.id) { scrollStateQuestion.scrollTo(0) }

    EditorialContainer(modifier = modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars).padding(horizontal = 20.dp, vertical = 10.dp)) {
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
            PremiumCard(centered = true) {
                SectionChip(titreSection)
                Spacer(modifier = Modifier.height(10.dp))
                Text("$numero ${tr("sur", "of", "von", "de")} $total", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                Spacer(modifier = Modifier.height(12.dp))
                val animatedProgress by animateFloatAsState(progress.coerceIn(0f, 1f), label = "progress")
                Box(modifier = Modifier.fillMaxWidth().height(10.dp).background(if (isSystemInDarkTheme()) Color(0xFF342923) else Color(0xFFE9DED5), RoundedCornerShape(999.dp))) {
                    Box(modifier = Modifier.fillMaxWidth(animatedProgress).height(10.dp).background(Brush.horizontalGradient(listOf(PremiumPalette.Primary, PremiumPalette.PrimarySoft)), RoundedCornerShape(999.dp)))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Column(modifier = Modifier.weight(1f).verticalScroll(scrollStateQuestion), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                when (question) {
                    is QuestionTexte -> {
                        PremiumCard {
                            Text(question.titre, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onSurface)
                            Spacer(modifier = Modifier.height(18.dp))
                            OutlinedTextField(
                                value = valeurTexte, onValueChange = onValeurChangee,
                                label = { Text(strQuestionReponseLabel()) },
                                placeholder = { Text(strQuestionReponsePlaceholder()) },
                                singleLine = true, keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp),
                                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PremiumPalette.Primary, unfocusedBorderColor = MaterialTheme.colorScheme.outline, focusedTextColor = MaterialTheme.colorScheme.onSurface, unfocusedTextColor = MaterialTheme.colorScheme.onSurface, cursorColor = PremiumPalette.Primary, focusedContainerColor = MaterialTheme.colorScheme.surface, unfocusedContainerColor = MaterialTheme.colorScheme.surface)
                            )
                        }
                    }
                    is QuestionChoix -> {
                        PremiumCard {
                            Text(question.titre, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onSurface)
                            val aide = QuestionnaireEngine.aideQuestion(question.id)
                            if (aide != null) { Spacer(modifier = Modifier.height(8.dp)); Text(aide, style = MaterialTheme.typography.bodySmall, color = PremiumPalette.PrimarySoft, fontWeight = FontWeight.Medium) }
                            Spacer(modifier = Modifier.height(18.dp))
                            question.options.forEachIndexed { index, option ->
                                ChoiceRow(text = option, selected = choixSelectionne == index, onClick = { onChoixSelectionne(index) })
                                if (index != question.options.lastIndex) Spacer(modifier = Modifier.height(10.dp))
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Column {
                PrimaryGlowButton(text = strBtnContinuer(), onClick = onSuivant, enabled = boutonActif)
                if (!boutonActif) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(when (question) { is QuestionTexte -> strQuestionHintTexte(); is QuestionChoix -> strQuestionHintChoix() }, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}

@Composable
fun ChoiceRow(text: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().selectable(selected = selected, onClick = onClick, role = Role.RadioButton)
            .background(if (selected) PremiumPalette.Accent.copy(alpha = 0.20f) else if (isSystemInDarkTheme()) Color(0xFF231B17) else Color(0xFFFCF9F6), RoundedCornerShape(20.dp))
            .border(1.dp, if (selected) PremiumPalette.Primary else MaterialTheme.colorScheme.outline, RoundedCornerShape(20.dp))
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(22.dp).background(if (selected) PremiumPalette.Primary else Color.Transparent, CircleShape).border(2.dp, if (selected) PremiumPalette.Primary else MaterialTheme.colorScheme.outline, CircleShape))
        Spacer(modifier = Modifier.width(12.dp))
        Text(text, modifier = Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurface)
    }
}

val LoraItalique = FontFamily(Font(R.font.lora_italic, FontWeight.Normal, FontStyle.Italic))
val Beige = Color(0xFFF5EBE0)

@Composable
fun LettreMiCheminScreen(modifier: Modifier = Modifier, nomChien: String, onContinuer: () -> Unit, onPause: () -> Unit) {
    val nom = nomChienAffiche(nomChien)
    val fond = if (isSystemInDarkTheme()) Color(0xFF5A2E1A) else PremiumPalette.Primary
    val lettre = MaterialTheme.typography.titleMedium.copy(fontFamily = LoraItalique, fontStyle = FontStyle.Italic, fontWeight = FontWeight.Normal, fontSize = 17.sp, lineHeight = 25.sp)
    Box(modifier = modifier.fillMaxSize().background(fond)) {
        Column(
            modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars).verticalScroll(rememberScrollState()).padding(horizontal = 28.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Rounded.Pets, contentDescription = null, tint = Beige.copy(alpha = 0.8f), modifier = Modifier.size(26.dp))
            Spacer(modifier = Modifier.height(10.dp))
            Text(tr("Vous êtes à mi-chemin !", "You're halfway there!", "Sie haben die Hälfte geschafft!", "¡Vas por la mitad!"), style = lettre.copy(fontSize = 23.sp, lineHeight = 30.sp), color = Beige, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                tr(
                    "Je sais, le questionnaire est un peu long. Mais cette appli n'est pas un simple test : elle est conçue pour vous aider réellement à comprendre $nom et à repérer une éventuelle difficulté de comportement. Pour cela, j'ai besoin de vous poser un certain nombre de questions.",
                    "I know, the questionnaire is a bit long. But this app isn't just a simple quiz: it's designed to genuinely help you understand $nom and spot any possible behavior problem. To do that, I need to ask you a certain number of questions.",
                    "Ich weiß, der Fragebogen ist etwas lang. Aber diese App ist kein einfacher Test: Sie soll Ihnen wirklich helfen, und $nom steht dabei im Mittelpunkt – auch, um ein mögliches Verhaltensproblem zu erkennen. Dafür muss ich Ihnen eine Reihe von Fragen stellen.",
                    "Lo sé, el cuestionario es un poco largo. Pero esta aplicación no es un simple test: está pensada para ayudarte de verdad a comprender a $nom y a detectar una posible dificultad de comportamiento. Para ello, necesito hacerte cierto número de preguntas."
                ),
                style = lettre, color = Beige, textAlign = TextAlign.Start, modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(tr("Courage, vous avez déjà fait la moitié du chemin !", "Keep going, you're already halfway through!", "Nur Mut, die Hälfte haben Sie schon geschafft!", "¡Ánimo, ya has hecho la mitad del camino!"), style = lettre, color = Beige, textAlign = TextAlign.Start, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            Text("Lauréna", style = lettre.copy(fontSize = 24.sp), color = Beige, textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = onContinuer, modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Beige, contentColor = fond)
            ) { Text(tr("Continuer le questionnaire", "Continue the questionnaire", "Fragebogen fortsetzen", "Continuar el cuestionario"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold) }
            Spacer(modifier = Modifier.height(4.dp))
            TextButton(onClick = onPause) {
                Text(tr("Faire une pause", "Take a break", "Eine Pause machen", "Hacer una pausa"), color = Beige, textDecoration = TextDecoration.Underline)
            }
            Text(tr("Vos réponses sont enregistrées, vous pourrez reprendre plus tard.", "Your answers are saved, you can pick up where you left off later.", "Ihre Antworten sind gespeichert, Sie können später weitermachen.", "Tus respuestas están guardadas, podrás continuar más tarde."), style = MaterialTheme.typography.bodySmall, color = Beige.copy(alpha = 0.75f), textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun EncartMarron(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = if (isSystemInDarkTheme()) Color(0xFF6B3820) else PremiumPalette.Primary)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 24.dp), horizontalAlignment = Alignment.CenterHorizontally, content = content)
    }
}

@Composable
fun KickerBeige(text: String) {
    Text(text.uppercase(), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = Beige.copy(alpha = 0.8f), textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
}

@Composable
fun KickerDoux(text: String) {
    Text(text.uppercase(), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, color = marronTexte(), textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
}

/** Marron des textes : plus clair en mode sombre pour rester lisible */
@Composable
fun marronTexte(): Color = if (isSystemInDarkTheme()) Color(0xFFE8B08E) else PremiumPalette.Primary

@Composable
fun EncartDoux(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp))
            .background(if (isSystemInDarkTheme()) Color(0xFF3A2B23) else PremiumPalette.PaperWarm)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally, content = content
    )
}

@Composable
fun TitreEncart(text: String, icon: ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
        Icon(icon, contentDescription = null, tint = PremiumPalette.PrimarySoft, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text(text, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, color = marronTexte())
    }
}

@Composable
fun styleDoux() = MaterialTheme.typography.titleMedium.copy(fontFamily = LoraItalique, fontStyle = FontStyle.Italic, fontWeight = FontWeight.Normal, lineHeight = 26.sp)

@Composable
fun SectionDeroulante(titre: String, ouvertParDefaut: Boolean = false, content: @Composable ColumnScope.() -> Unit) {
    var ouvert by rememberSaveable(titre) { mutableStateOf(ouvertParDefaut) }
    val rotation by animateFloatAsState(if (ouvert) 180f else 0f, label = "chevron_$titre")
    PremiumCard(contentPadding = PaddingValues(0.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().clickable { ouvert = !ouvert }.padding(horizontal = 22.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(titre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = marronTexte(), modifier = Modifier.weight(1f))
            Icon(Icons.Rounded.KeyboardArrowDown, contentDescription = null, tint = PremiumPalette.Primary, modifier = Modifier.size(26.dp).rotate(rotation))
        }
        AnimatedVisibility(visible = ouvert, enter = expandVertically() + fadeIn(), exit = shrinkVertically() + fadeOut()) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(start = 22.dp, end = 22.dp, bottom = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                androidx.compose.material3.HorizontalDivider(color = PremiumPalette.Border, thickness = 0.5.dp)
                Spacer(modifier = Modifier.height(16.dp))
                content()
            }
        }
    }
}

@Composable
fun ResultatScreen(
    modifier: Modifier = Modifier, nomChien: String, analyse: ResultatAnalyse,
    onShare: () -> Unit, onCopy: () -> Unit, onExportPdf: () -> Unit,
    onRecommencer: () -> Unit, onOpenFiche: (String) -> Unit = {}, onOpenAlimentation: () -> Unit = {},
    onOpenHistorique: () -> Unit = {}
) {
    val context = LocalContext.current
    val nom = nomChienAffiche(nomChien)
    // Profil calme : scores bas et situation stable -> on évite les textes contradictoires ou superflus
    val profilCalme = maxOf(analyse.peur, analyse.attachement, analyse.impulsivite, analyse.reactivite) <= 30 && analyse.niveauSituation == NiveauSituation.STABLE
    val explicationGenerique = analyse.explicationPrincipale.startsWith(tr("Les éléments recueillis ne mettent pas", "The information collected does not", "Die gesammelten Angaben zeigen derzeit keine", "La información recopilada no muestra"))
    EditorialContainer(modifier = modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 10.dp), maxWidth = 780) {
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            // --- Toujours visible en haut
            PremiumCard(centered = true) {
                EditorialKicker(strResultatKicker(), centered = true); Spacer(modifier = Modifier.height(10.dp))
                Text(strResultatTitreBilan(nom), style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center); Spacer(modifier = Modifier.height(8.dp))
                AccentChip(analyse.profil.profilType)
            }
            EncartMarron {
                Text(analyse.hypothesePrincipale, style = styleDoux(), textAlign = TextAlign.Center, color = Beige)
                Spacer(modifier = Modifier.height(14.dp))
                Box(modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(couleurFondPriorite(analyse.prioriteAction)).padding(horizontal = 14.dp, vertical = 8.dp)) {
                    Text(strResultatPriorite(strPrioriteAction(analyse.prioriteAction)), color = couleurPriorite(analyse.prioriteAction), fontWeight = FontWeight.SemiBold)
                }
            }
            PremiumCard(centered = true) { EditorialKicker(strResultatCoupOeil(), centered = true); Spacer(modifier = Modifier.height(14.dp)); QuatreAxesGrid(analyse = analyse) }

            // --- Onglets à dérouler
            if (!analyse.raceCategorie.isNullOrBlank() || !analyse.racePrecise.isNullOrBlank()) {
                SectionDeroulante(strResultatProfilRace()) { RaceCard(raceCategorie = analyse.raceCategorie, racePrecise = analyse.racePrecise, bare = true) }
            }
            SectionDeroulante(strResultatRessent(nom)) {
                Text(phraseHumaineCoherente(analyse, nom), style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center)
                if (!profilCalme) {
                    Spacer(modifier = Modifier.height(14.dp))
                    EncartDoux {
                        Text(strResumeEmotionnel(analyse.problemePrincipal), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center, color = marronTexte()); Spacer(modifier = Modifier.height(8.dp))
                        Text(strIntentionChien(analyse.problemePrincipal), textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface); Spacer(modifier = Modifier.height(6.dp))
                        Text(strBesoinPrincipal(analyse.problemePrincipal), textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            SectionDeroulante(strResultatSePasse()) {
                if (profilCalme) {
                    // Situation stable : un seul texte, sans « Faut-il s'inquiéter ? » ni raison générique
                    Text(analyse.explicationPrincipale, textAlign = TextAlign.Center)
                    if (explicationGenerique) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(tr("$nom semble évoluer dans un équilibre global satisfaisant.", "$nom seems to be in a good overall balance.", "$nom scheint sich in einem insgesamt guten Gleichgewicht zu befinden.", "$nom parece encontrarse en un buen equilibrio general."), textAlign = TextAlign.Center)
                    }
                } else {
                    // Chaque partie dans son propre encart, pour aérer
                    EncartDoux {
                        KickerDoux(strResultatNiveauSituation()); Spacer(modifier = Modifier.height(10.dp))
                        AccentChip(strNiveauSituation(analyse.niveauSituation)); Spacer(modifier = Modifier.height(12.dp))
                        Text(analyse.messageSituation, textAlign = TextAlign.Center)
                        if (analyse.niveauSituation != NiveauSituation.STABLE) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(analyse.raisonSituation, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    EncartDoux {
                        KickerDoux(strResultatInquieter()); Spacer(modifier = Modifier.height(10.dp))
                        Text(strTexteVigilance(analyse.vigilance, nomChien), textAlign = TextAlign.Center)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    EncartDoux {
                        KickerDoux(strResultatSePasse()); Spacer(modifier = Modifier.height(10.dp))
                        Text(analyse.explicationPrincipale, textAlign = TextAlign.Center)
                    }
                    if (analyse.originesPossibles.isNotBlank()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        EncartDoux {
                            KickerDoux(strResultatPourquoi()); Spacer(modifier = Modifier.height(10.dp))
                            Text(analyse.originesPossibles, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }
            }
            SectionDeroulante(strResultat3Jours()) {
                if (profilCalme) {
                    Text(tr("Rien de particulier ne ressort de ce bilan : il n'y a pas de travail spécifique à mettre en place.", "Nothing in particular stands out in this assessment: there is nothing specific you need to work on.", "In dieser Einschätzung fällt nichts Besonderes auf: Es ist keine gezielte Arbeit nötig.", "Nada en particular destaca en esta evaluación: no hay nada específico en lo que trabajar."), style = styleDoux(), textAlign = TextAlign.Center, color = marronTexte())
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(tr("Continuez simplement à prendre soin de son quotidien :", "Simply keep taking care of everyday life:", "Achten Sie einfach weiterhin auf einen guten Alltag:", "Simplemente sigue cuidando su día a día:"), textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(10.dp))
                    listOf(
                        tr("Garder des repères stables : horaires, sorties, temps de repos.", "Keep a stable routine: regular times, walks, rest.", "Feste Gewohnheiten beibehalten: Zeiten, Spaziergänge, Ruhephasen.", "Mantener rutinas estables: horarios, paseos, tiempos de descanso."),
                        tr("Lui offrir chaque jour des activités adaptées : promenades variées, flair, jeux.", "Offer suitable activities every day: varied walks, sniffing, games.", "Täglich passende Beschäftigung bieten: abwechslungsreiche Spaziergänge, Schnüffelspiele und andere Spiele.", "Ofrecerle cada día actividades adaptadas: paseos variados y juegos de olfato."),
                        tr("Préserver des moments de calme et de complicité.", "Protect moments of calm and closeness.", "Momente der Ruhe und Verbundenheit pflegen.", "Preservar momentos de calma y complicidad.")
                    ).forEach { Bullet(it, centered = true); Spacer(modifier = Modifier.height(8.dp)) }
                    Spacer(modifier = Modifier.height(8.dp))
                    EncartDoux {
                        TitreEncart(strResultatAObserver(), Icons.Rounded.Visibility); Spacer(modifier = Modifier.height(8.dp))
                        Text(tr("Tout changement inhabituel de comportement, d'appétit ou de sommeil. Dans ce cas, n'hésitez pas à refaire le bilan.", "Any unusual change in behavior, appetite or sleep. If that happens, feel free to take the assessment again.", "Jede ungewöhnliche Veränderung im Verhalten, beim Appetit oder beim Schlaf. In diesem Fall führen Sie die Einschätzung gern erneut durch.", "Cualquier cambio inusual de comportamiento, apetito o sueño. En ese caso, no dudes en repetir la evaluación."), textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface)
                    }
                } else {
                    AccentChip(strResultatPointAppui()); Spacer(modifier = Modifier.height(12.dp))
                    Text(analyse.conseilPrincipal, style = styleDoux(), textAlign = TextAlign.Center, color = marronTexte()); Spacer(modifier = Modifier.height(8.dp))
                    Text(strResultatChangement(), style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(20.dp))
                    EncartDoux {
                        TitreEncart(strResultatAFaire(), Icons.Rounded.CheckCircle); Spacer(modifier = Modifier.height(8.dp))
                        analyse.planAction.aFaire.forEach { Bullet(it, centered = true); Spacer(modifier = Modifier.height(6.dp)) }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    EncartDoux {
                        TitreEncart(strResultatAEviter(), Icons.Rounded.Block); Spacer(modifier = Modifier.height(8.dp))
                        analyse.planAction.aEviter.forEach { Bullet(it, centered = true); Spacer(modifier = Modifier.height(6.dp)) }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    EncartDoux {
                        TitreEncart(strResultatAObserver(), Icons.Rounded.Visibility); Spacer(modifier = Modifier.height(8.dp))
                        analyse.planAction.aObserver.forEach { Bullet(it, centered = true); Spacer(modifier = Modifier.height(6.dp)) }
                    }
                }
            }
            if (analyse.conseilsPratiques.isNotEmpty()) {
                SectionDeroulante(strResultatConseilsComplementaires()) { analyse.conseilsPratiques.forEach { Bullet(it, centered = true); Spacer(modifier = Modifier.height(8.dp)) } }
            }
            SectionDeroulante(strResultatAllerPlusLoin(nom)) {
                FichesRecommandeesCard(analyse = analyse, nomChien = nom, onOpenFiche = onOpenFiche, onOpenAlimentation = onOpenAlimentation, bare = true)
                Spacer(modifier = Modifier.height(18.dp))
                EditorialKicker(strResultatLeLivre(), centered = true); Spacer(modifier = Modifier.height(10.dp))
                Text(strResultatAllerPlusLoinLivre(), textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant); Spacer(modifier = Modifier.height(14.dp))
                PrimaryGlowButton(
                    text = strBtnVoirLivres(),
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(tr("https://comprendre-mon-chien.carrd.co", "https://understanding-my-dog.carrd.co", "https://meinen-hund-verstehen.carrd.co", "https://comprender-a-mi-perro.carrd.co")))
                        context.startActivity(intent)
                    },
                    leading = { Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = Color.White) }
                )
            }

            // --- Toujours visible en bas
            if (analyse.messageAide != null || analyse.aDejaMordu) {
                PremiumCard(centered = true) {
                    EditorialKicker(strResultatQuandAide(), centered = true); Spacer(modifier = Modifier.height(10.dp))
                    if (analyse.aDejaMordu) Text(strResultatMorsurePro(), textAlign = TextAlign.Center, color = PremiumPalette.PrioriteModere, fontWeight = FontWeight.SemiBold)
                    else analyse.messageAide?.let { Text(it, textAlign = TextAlign.Center, color = PremiumPalette.PrioriteUrgente, fontWeight = FontWeight.SemiBold) }
                }
            }
            EncartMarron { Text(strPhraseFin(nom), style = styleDoux(), textAlign = TextAlign.Center, color = Beige) }
            ConsultationCard(analyse.lieuResidence)
            ActionButtonsGrid(onShare = onShare, onCopy = onCopy, onExportPdf = onExportPdf, onRecommencer = onRecommencer)
            Spacer(modifier = Modifier.height(8.dp))
            androidx.compose.material3.HorizontalDivider(color = PremiumPalette.Border, thickness = 0.5.dp, modifier = Modifier.padding(horizontal = 40.dp))
            Spacer(modifier = Modifier.height(16.dp))
            TextButton(onClick = onRecommencer, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(modifier = Modifier.width(6.dp))
                Text(strBtnRecommencer(), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            TextButton(onClick = onOpenHistorique, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Rounded.History, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(modifier = Modifier.width(6.dp))
                Text(tr("Historique des bilans", "Assessment history", "Verlauf der Einschätzungen", "Historial de evaluaciones"), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun ConsultationCard(lieuResidence: Int? = null) {
    if (!showConsultation()) return
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val isDark = isSystemInDarkTheme()
    val backgroundBrush = if (isDark)
        Brush.verticalGradient(listOf(Color(0xFF2E2018), Color(0xFF231B14)))
    else
        Brush.verticalGradient(listOf(Color(0xFFF5EBE0), Color(0xFFEEE0D2)))
    Card(
        modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.dp, if (isDark) Color(0xFF5A4035) else Color(0xFFD4B8A8))
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().background(backgroundBrush).padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Une consultation avec moi ?", style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center, color = marronTexte())
            Spacer(modifier = Modifier.height(10.dp))
            val lieu = if (lieuResidence == 0) "en visio ou à domicile en Essonne" else "en visioconférence"
            Text("Une heure ensemble, $lieu, pour comprendre votre chien et construire un plan adapté.", textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface)
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                if (lieuResidence == 0) "Visio\u00A0: 50\u00A0€\nÀ\u00A0domicile\u00A0: 70\u00A0€" else "Visio\u00A0: 50\u00A0€ / 1\u00A0h",
                style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(12.dp))
            PrimaryGlowButton(
                text = strConsultationBouton(lieuResidence),
                onClick = { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse(TELEPHONE_URI))) },
                leading = { Icon(Icons.Rounded.Phone, contentDescription = null) }
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                "Ne remplace pas une consultation vétérinaire : en cas de changement brutal, de douleur ou de symptôme physique, consultez d'abord votre vétérinaire.",
                style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                LienDiscret("CGV") { uriHandler.openUri(CGV_URL) }
                Text("  •  ", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                LienDiscret("Mon site") { uriHandler.openUri(WEBSITE_URL) }
                Text("  •  ", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                LienDiscret("Facebook") { uriHandler.openUri("https://www.facebook.com/comprendremonanimal") }
            }
        }
    }
}

@Composable
fun LienDiscret(texte: String, onClick: () -> Unit) {
    Text(
        texte, color = marronTexte(), style = MaterialTheme.typography.bodySmall, textDecoration = TextDecoration.Underline,
        modifier = Modifier.clip(RoundedCornerShape(6.dp)).clickable(onClick = onClick).padding(horizontal = 4.dp, vertical = 6.dp)
    )
}

@Composable
fun OriginesPossiblesCard(origines: String) {
    val backgroundBrush = if (isSystemInDarkTheme())
        Brush.verticalGradient(listOf(Color(0xFF2E2018), Color(0xFF231B14)))
    else
        Brush.verticalGradient(listOf(Color(0xFFF5EBE0), Color(0xFFEEE0D2)))
    Card(
        modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.dp, if (isSystemInDarkTheme()) Color(0xFF5A4035) else Color(0xFFD4B8A8))
    ) {
        Column(modifier = Modifier.fillMaxWidth().background(backgroundBrush).padding(horizontal = 24.dp, vertical = 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            AccentChip(strResultatComprendreAgir())
            Spacer(modifier = Modifier.height(14.dp))
            EditorialKicker(strResultatPourquoi(), centered = true)
            Spacer(modifier = Modifier.height(12.dp))
            Text(origines, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
fun AlerteMorsureCard(nomChien: String) {
    val isDark = isSystemInDarkTheme()
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF3D1209) else Color(0xFFFFF0EC)), border = BorderStroke(2.dp, PremiumPalette.MorsureBorder)) {
        Column(modifier = Modifier.padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Icon(Icons.Rounded.Warning, contentDescription = null, tint = PremiumPalette.PrioriteUrgente, modifier = Modifier.size(22.dp))
                Text(strMorsureTitre(), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.ExtraBold, color = PremiumPalette.PrioriteUrgente, textAlign = TextAlign.Center)
                Icon(Icons.Rounded.Warning, contentDescription = null, tint = PremiumPalette.PrioriteUrgente, modifier = Modifier.size(22.dp))
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(strMorsuTexte(nomChien), style = MaterialTheme.typography.titleMedium, color = PremiumPalette.PrioriteUrgente, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            Text(strMorsuConseil(), color = if (isDark) Color(0xFFFFCFC5) else Color(0xFF5C1A0A), textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun QuatreAxesGrid(analyse: ResultatAnalyse) {
    val axes = listOf(
        Triple(strLibelleAxe(Axe.PEUR), analyse.niveauPeur, analyse.peur),
        Triple(strLibelleAxe(Axe.ATTACHEMENT), analyse.niveauAttachement, analyse.attachement),
        Triple(strLibelleAxe(Axe.IMPULSIVITE), analyse.niveauImpulsivite, analyse.impulsivite),
        Triple(strLibelleAxe(Axe.REACTIVITE), analyse.niveauReactivite, analyse.reactivite)
    )
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        axes.chunked(2).forEach { row ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { (label, niveau, score) ->
                    val animated by animateFloatAsState((score / 100f).coerceIn(0f, 1f), label = "axe_$label")
                    Column(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(16.dp))
                            .background(if (isSystemInDarkTheme()) Color(0xFF231B17) else PremiumPalette.PaperSoft)
                            .border(1.dp, PremiumPalette.Border, RoundedCornerShape(16.dp))
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                        Text(strNiveauAxe(niveau), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = marronTexte(), textAlign = TextAlign.Center)
                        Box(modifier = Modifier.fillMaxWidth().height(5.dp).clip(RoundedCornerShape(999.dp)).background(PremiumPalette.PrimarySoft.copy(alpha = 0.2f))) {
                            Box(modifier = Modifier.fillMaxWidth(animated).height(5.dp).clip(RoundedCornerShape(999.dp)).background(PremiumPalette.PrimarySoft))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FichesRecommandeesCard(analyse: ResultatAnalyse, nomChien: String, onOpenFiche: (String) -> Unit, onOpenAlimentation: () -> Unit, bare: Boolean = false) {
    val fichesBehavior = recommanderFichesComportement(analyse)
    val fichesAlim = recommanderFichesAlimentation(analyse)
    if (fichesBehavior.isEmpty() && fichesAlim.isEmpty()) return
    val corps: @Composable ColumnScope.() -> Unit = {
        if (fichesBehavior.isNotEmpty()) {
            Text(strResultatFichesComportementales(), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, color = PremiumPalette.PrimarySoft); Spacer(modifier = Modifier.height(8.dp))
            fichesBehavior.forEach { (ficheId, titre) ->
                Row(modifier = Modifier.fillMaxWidth().clickable { onOpenFiche(ficheId) }.clip(RoundedCornerShape(12.dp)).background(if (isSystemInDarkTheme()) Color(0xFF2A1F1A) else Color(0xFFF4EDE6)).padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(titre, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.weight(1f))
                    Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = PremiumPalette.PrimarySoft, modifier = Modifier.size(18.dp))
                }
                Spacer(modifier = Modifier.height(6.dp))
            }
        }
        if (fichesAlim.isNotEmpty()) {
            if (fichesBehavior.isNotEmpty()) Spacer(modifier = Modifier.height(8.dp))
            Text(strResultatReperes(), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, color = PremiumPalette.PrimarySoft); Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth().clickable { onOpenAlimentation() }.clip(RoundedCornerShape(12.dp)).background(if (isSystemInDarkTheme()) Color(0xFF2A1F1A) else Color(0xFFF4EDE6)).padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Column(modifier = Modifier.weight(1f)) { fichesAlim.forEach { titre -> Text(titre, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface); if (titre != fichesAlim.last()) Spacer(modifier = Modifier.height(4.dp)) } }
                Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = PremiumPalette.PrimarySoft, modifier = Modifier.size(18.dp))
            }
        }
    }
    if (bare) Column(modifier = Modifier.fillMaxWidth()) { corps() }
    else PremiumCard(centered = false) { EditorialKicker(strResultatAllerPlusLoin(nomChien)); Spacer(modifier = Modifier.height(14.dp)); corps() }
}

fun recommanderFichesComportement(analyse: ResultatAnalyse): List<Pair<String, String>> {
    val maxAxe = maxOf(analyse.peur, analyse.attachement, analyse.impulsivite, analyse.reactivite)
    if (maxAxe < 30) return emptyList()
    val entries = comportementEntries()
    return when (analyse.problemePrincipal) {
        Axe.PEUR -> listOf("corps-fige", "oreilles-arriere", "queue-basse")
        Axe.ATTACHEMENT -> listOf("suit-humain", "destruction-absence", "aboiement-frustration")
        Axe.IMPULSIVITE -> listOf("haletement", "appel-au-jeu", "secouement")
        Axe.REACTIVITE -> listOf("grognement", "corps-fige", "aboiement-alerte")
    }.mapNotNull { id -> entries.firstOrNull { it.id == id }?.let { id to it.titre } }
}

fun recommanderFichesAlimentation(analyse: ResultatAnalyse): List<String> {
    val entries = dictionnaireEntries()
    return if (analyse.contexte.physique >= 2)
        entries.filter { it.categorie == DictionnaireCategorie.INGESTION }.take(2).map { it.titre }
    else
        entries.filter { it.categorie == DictionnaireCategorie.AUTORISES }.take(2).map { it.titre }
}

@Composable
fun ActionButtonsGrid(onShare: () -> Unit, onCopy: () -> Unit, onExportPdf: () -> Unit, onRecommencer: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ActionButton(text = strBtnPartager(), icon = Icons.Rounded.Share, primary = true, modifier = Modifier.weight(1f), onClick = onShare)
            ActionButton(text = strBtnExportPdf(), icon = Icons.Rounded.PictureAsPdf, primary = true, modifier = Modifier.weight(1f), onClick = onExportPdf)
        }
        ActionButton(text = tr("Copier le résumé", "Copy summary", "Zusammenfassung kopieren", "Copiar el resumen"), icon = Icons.Rounded.ContentCopy, primary = false, modifier = Modifier.fillMaxWidth(), onClick = onCopy)
    }
}

@Composable
fun ActionButton(text: String, icon: ImageVector, primary: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = modifier.height(52.dp), shape = RoundedCornerShape(18.dp),
        colors = if (primary) ButtonDefaults.buttonColors(containerColor = PremiumPalette.Primary, contentColor = Color.White)
        else ButtonDefaults.buttonColors(containerColor = if (isSystemInDarkTheme()) Color(0xFF342923) else Color(0xFFF0E5DC), contentColor = MaterialTheme.colorScheme.onSurface)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
            Text(text, style = MaterialTheme.typography.labelLarge)
        }
    }
}

fun couleurPriorite(p: PrioriteAction) = when (p) { PrioriteAction.FAIBLE -> PremiumPalette.PrioriteFaible; PrioriteAction.MODEREE -> PremiumPalette.PrioriteModere; PrioriteAction.ELEVEE -> PremiumPalette.PrioriteElevee; PrioriteAction.URGENTE -> PremiumPalette.PrioriteUrgente }
fun couleurFondPriorite(p: PrioriteAction) = when (p) { PrioriteAction.FAIBLE -> PremiumPalette.PrioriteFaibleBg; PrioriteAction.MODEREE -> PremiumPalette.PrioriteModereBg; PrioriteAction.ELEVEE -> PremiumPalette.PrioriteEleveeBg; PrioriteAction.URGENTE -> PremiumPalette.PrioriteUrgenteBg }

@Composable
fun RaceCard(raceCategorie: String?, racePrecise: String?, bare: Boolean = false) {
    val categorieId = when (raceCategorie) { "Chiens de berger & troupeau" -> "bergers"; "Retrievers & Spaniels" -> "retrievers"; "Terriers" -> "terriers"; "Molosses & Dogues" -> "molosses"; "Chiens nordiques & primitifs" -> "nordiques"; "Lévriers & Races de course" -> "levriers"; "Races naines & compagnie" -> "nains"; "Chiens de chasse & pisteurs" -> "chasse"; else -> "croise" }
    val categorie = categoriesRaces.firstOrNull { it.id == categorieId }
    val nuance = if (!racePrecise.isNullOrBlank()) getNuanceAnalyse(racePrecise) ?: categorie?.nuanceAnalyse else categorie?.nuanceAnalyse
    val predispositions = if (!racePrecise.isNullOrBlank()) getPredispositions(racePrecise).ifEmpty { categorie?.predispositions ?: emptyList() } else categorie?.predispositions ?: emptyList()
    val categorieAffichee = categorie?.nom ?: raceCategorie
    val nomAffiche = when { !racePrecise.isNullOrBlank() -> racePrecise; !raceCategorie.isNullOrBlank() -> categorieAffichee ?: return; else -> return }
    val corps: @Composable ColumnScope.() -> Unit = {
        Text(nomAffiche, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = marronTexte(), textAlign = TextAlign.Center)
        if (!raceCategorie.isNullOrBlank() && !racePrecise.isNullOrBlank()) { Spacer(modifier = Modifier.height(4.dp)); Text(categorieAffichee ?: raceCategorie, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center) }
        if (predispositions.isNotEmpty()) {
            val garderMajuscules = appLang() == AppLang.DE
            val items = predispositions.map { if (garderMajuscules) it else it.replaceFirstChar { c -> c.lowercase() } }
            val liste = if (items.size == 1) items[0] else items.dropLast(1).joinToString(", ") + tr(" et ", " and ", " und ", " y ") + items.last()
            Spacer(modifier = Modifier.height(14.dp))
            Text(strResultatPredispositions() + tr(" : ", ": ", ": ", ": ") + liste + ".", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        }
        if (!nuance.isNullOrBlank()) { Spacer(modifier = Modifier.height(14.dp)); Box(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(if (isSystemInDarkTheme()) Color(0xFF2A1F1A) else Color(0xFFF4EDE6)).padding(14.dp)) { Text(nuance, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center) } }
        val fiche = ficheRacePourNom(racePrecise)
        if (fiche != null) {
            val uriHandler = LocalUriHandler.current
            Spacer(modifier = Modifier.height(14.dp))
            EncartDoux {
                Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(titreFicheComportement(), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = marronTexte(), textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(fiche.comportement, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(titreFicheSante(), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = marronTexte(), textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(fiche.sante, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(titreFicheEsperance() + tr(" : ", ": ", ": ", ": ") + fiche.esperanceVie, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(12.dp))
                    SecondaryPremiumButton(text = boutonFicheComplete(), onClick = { uriHandler.openUri(fiche.url) })
                }
            }
        }
    }
    if (bare) Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) { corps() }
    else PremiumCard(centered = true) { EditorialKicker(strResultatProfilRace(), centered = true); Spacer(modifier = Modifier.height(10.dp)); corps() }
}

@Composable
fun HighlightAdviceCard(title: String, advice: String) {
    val backgroundBrush = if (isSystemInDarkTheme()) Brush.verticalGradient(listOf(Color(0xFF3A2A23), Color(0xFF2A1F1A))) else Brush.verticalGradient(listOf(Color(0xFFF3E4DA), Color(0xFFECD8CB)))
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(30.dp), colors = CardDefaults.cardColors(containerColor = Color.Transparent), border = BorderStroke(1.dp, if (isSystemInDarkTheme()) Color(0xFF6A4D41) else Color(0xFFD8B9A7))) {
        Column(modifier = Modifier.fillMaxWidth().background(backgroundBrush).padding(horizontal = 24.dp, vertical = 26.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            AccentChip(strResultatPointAppui()); Spacer(modifier = Modifier.height(14.dp))
            Text(title, style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center); Spacer(modifier = Modifier.height(14.dp))
            Text(advice, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center); Spacer(modifier = Modifier.height(14.dp))
            Text(strResultatChangement(), style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun SubsectionTitle(text: String) { Text(text, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center) }

@Composable
fun ScoreLine(label: String, value: Int, centered: Boolean = false) {
    val animated by animateFloatAsState((value / 100f).coerceIn(0f, 1f), label = "score")
    Column(horizontalAlignment = if (centered) Alignment.CenterHorizontally else Alignment.Start) {
        if (centered) { Text(label, color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center); Spacer(modifier = Modifier.height(8.dp)); AccentChip(strNiveauAxe(QuestionnaireEngine.calculerNiveauAxe(value))) }
        else { Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text(label, modifier = Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurface); Spacer(modifier = Modifier.width(8.dp)); AccentChip(strNiveauAxe(QuestionnaireEngine.calculerNiveauAxe(value))) } }
        Spacer(modifier = Modifier.height(10.dp))
        Box(modifier = Modifier.fillMaxWidth().height(10.dp).background(if (isSystemInDarkTheme()) Color(0xFF342923) else Color(0xFFE9DED5), RoundedCornerShape(999.dp))) {
            Box(modifier = Modifier.fillMaxWidth(animated).height(10.dp).background(Brush.horizontalGradient(listOf(PremiumPalette.Primary, PremiumPalette.PrimarySoft)), RoundedCornerShape(999.dp)))
        }
    }
}

@Composable
fun BulletDoux(text: String) {
    Row(verticalAlignment = Alignment.Top) { Box(modifier = Modifier.padding(top = 10.dp).size(7.dp).background(PremiumPalette.PrimarySoft, CircleShape)); Spacer(modifier = Modifier.width(10.dp)); Text(text, modifier = Modifier.weight(1f), style = styleDoux().copy(fontSize = 17.sp, lineHeight = 24.sp), color = marronTexte()) }
}

@Composable
fun Bullet(text: String, centered: Boolean = false) {
    if (centered) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.Top) { Box(modifier = Modifier.padding(top = 8.dp).size(7.dp).background(PremiumPalette.PrimarySoft, CircleShape)); Spacer(modifier = Modifier.width(10.dp)); Text(text, modifier = Modifier.widthIn(max = 560.dp), color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center) }
    } else {
        Row(verticalAlignment = Alignment.Top) { Box(modifier = Modifier.padding(top = 8.dp).size(7.dp).background(PremiumPalette.PrimarySoft, CircleShape)); Spacer(modifier = Modifier.width(10.dp)); Text(text, modifier = Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurface) }
    }
}

@Composable
fun DictionnaireInfoScreen(modifier: Modifier = Modifier, onOpenFiche: (String) -> Unit) {
    val fiches = remember { comportementEntries() }
    var recherche by remember { mutableStateOf("") }
    val fichesFiltrees = remember(recherche) { if (recherche.isBlank()) fiches else fiches.filter { it.titre.contains(recherche, ignoreCase = true) || it.resume.contains(recherche, ignoreCase = true) } }
    EditorialContainer(modifier = modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 10.dp), maxWidth = 780) {
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            EncartMarron {
                KickerBeige(strDicoTitre()); Spacer(modifier = Modifier.height(10.dp))
                Text(strDicoSousTitre(), style = styleDoux().copy(fontSize = 21.sp, lineHeight = 29.sp), color = Beige, textAlign = TextAlign.Center); Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(value = recherche, onValueChange = { recherche = it }, placeholder = { Text(strDicoRecherchePlaceholder()) }, singleLine = true, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Beige, unfocusedBorderColor = Beige.copy(alpha = 0.5f), focusedTextColor = MaterialTheme.colorScheme.onSurface, unfocusedTextColor = MaterialTheme.colorScheme.onSurface, cursorColor = PremiumPalette.Primary, focusedContainerColor = MaterialTheme.colorScheme.surface, unfocusedContainerColor = MaterialTheme.colorScheme.surface))
            }
            if (fichesFiltrees.isEmpty()) PremiumCard(centered = true) { Text(strDicoAucunResultat(recherche), textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant) }
            else fichesFiltrees.forEach { fiche -> ComportementListItem(entry = fiche, onClick = { onOpenFiche(fiche.id) }) }
            EncartDoux { KickerDoux(strDicoImportant()); Spacer(modifier = Modifier.height(8.dp)); Text(strDicoDisclaimer(), style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant) }
        }
    }
}

@Composable
fun DictionnaireDetailScreen(modifier: Modifier = Modifier, ficheId: String) {
    val fiche = remember(ficheId) { getComportementEntryById(ficheId) }
    EditorialContainer(modifier = modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 10.dp), maxWidth = 780) {
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            if (fiche == null) PremiumCard(centered = true) { Text(strDicoFicheIntrouvable(), style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center) }
            else {
                EncartMarron {
                    KickerBeige(strDicoFicheKicker()); Spacer(modifier = Modifier.height(10.dp))
                    Text(fiche.titre, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold, color = Beige, textAlign = TextAlign.Center); Spacer(modifier = Modifier.height(12.dp))
                    Text(fiche.resume, style = styleDoux(), color = Beige, textAlign = TextAlign.Center)
                }
                PremiumCard { EditorialKicker(strDicoExplication()); Spacer(modifier = Modifier.height(12.dp)); Text(fiche.explication, style = MaterialTheme.typography.bodyLarge) }
                PremiumCard {
                    TitreEncart(strDicoQueFaire(), Icons.Rounded.CheckCircle); Spacer(modifier = Modifier.height(10.dp)); Bullet(fiche.queFaire)
                    Spacer(modifier = Modifier.height(20.dp))
                    TitreEncart(strDicoAEviter(), Icons.Rounded.Block); Spacer(modifier = Modifier.height(10.dp)); Bullet(fiche.aEviter)
                }
                EncartDoux { KickerDoux(strDicoRappelKicker()); Spacer(modifier = Modifier.height(8.dp)); Text(strDicoRappel(), style = styleDoux().copy(fontSize = 16.sp, lineHeight = 23.sp), textAlign = TextAlign.Center, color = marronTexte()) }
            }
        }
    }
}

@Composable
fun ComportementListItem(entry: ComportementEntry, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = if (isSystemInDarkTheme()) Color(0xFF231B17) else PremiumPalette.PaperSoft), border = BorderStroke(1.dp, if (isSystemInDarkTheme()) Color(0xFF56433B) else PremiumPalette.Border)) {
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) { Text(entry.titre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = marronTexte()); Spacer(modifier = Modifier.height(8.dp)); Text(entry.resume, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) }
            Spacer(modifier = Modifier.width(12.dp)); Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = PremiumPalette.PrimarySoft)
        }
    }
}

@Composable
fun DictionnaireScreen(modifier: Modifier = Modifier) {
    val entries = remember { dictionnaireEntries() }
    val selectedCategoryState = remember { mutableStateOf<DictionnaireCategorie?>(null) }
    val selectedEntryState = remember { mutableStateOf<DictionnaireEntry?>(null) }
    val categories = remember { listOf(DictionnaireCategorie.DANGEREUX, DictionnaireCategorie.AUTORISES, DictionnaireCategorie.INGESTION, DictionnaireCategorie.DIGESTION) }
    EditorialContainer(modifier = modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 10.dp), maxWidth = 780) {
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            when {
                selectedEntryState.value != null -> {
                    val entry = selectedEntryState.value!!
                    PremiumCard { AccentChip(entry.categorie.titre); Spacer(modifier = Modifier.height(14.dp)); Text(entry.titre, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold, color = marronTexte()); Spacer(modifier = Modifier.height(12.dp)); Text(entry.contenu, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant); Spacer(modifier = Modifier.height(18.dp)); SecondaryPremiumButton(strBtnRetourCategorie(), onClick = { selectedEntryState.value = null }, leading = { Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null) }) }
                    EncartDoux { KickerDoux(tr("Rappel", "Reminder", "Zur Erinnerung", "Recordatorio")); Spacer(modifier = Modifier.height(8.dp)); Text(strAlimRappel(), style = styleDoux().copy(fontSize = 16.sp, lineHeight = 23.sp), textAlign = TextAlign.Center, color = marronTexte()) }
                }
                selectedCategoryState.value != null -> {
                    val categorie = selectedCategoryState.value!!
                    val items = entries.filter { it.categorie == categorie }
                    EncartMarron { KickerBeige(strAlimTitre()); Spacer(modifier = Modifier.height(10.dp)); Text(categorie.titre, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.SemiBold, color = Beige, textAlign = TextAlign.Center) }
                    items.forEach { entry -> DictionnaireListItem(entry = entry, onClick = { selectedEntryState.value = entry }) }
                    SecondaryPremiumButton(strBtnRetourRubriques(), onClick = { selectedCategoryState.value = null }, leading = { Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null) })
                }
                else -> {
                    EncartMarron { KickerBeige(strAlimTitre()); Spacer(modifier = Modifier.height(10.dp)); Text(strAlimSousTitre(), style = styleDoux(), color = Beige, textAlign = TextAlign.Center) }
                    PremiumCard { TitreEncart(strAlimARetenirKicker(), Icons.Rounded.Star); Spacer(modifier = Modifier.height(12.dp)); BulletDoux(strAlimRetenir1()); Spacer(modifier = Modifier.height(10.dp)); BulletDoux(strAlimRetenir2()); Spacer(modifier = Modifier.height(10.dp)); BulletDoux(strAlimRetenir3()) }
                    categories.forEach { categorie -> DictionnaireCategoryButton(categorie = categorie, onClick = { selectedCategoryState.value = categorie }) }
                    EncartDoux { KickerDoux(strAlimImportant()); Spacer(modifier = Modifier.height(8.dp)); Text(strAlimDisclaimer(), style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                }
            }
        }
    }
}

@Composable
fun DictionnaireCategoryButton(categorie: DictionnaireCategorie, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick), shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = if (isSystemInDarkTheme()) Color(0xFF231B17) else PremiumPalette.PaperSoft), border = BorderStroke(1.dp, if (isSystemInDarkTheme()) Color(0xFF56433B) else PremiumPalette.Border)) {
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(categorie.titre, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold, color = marronTexte()); Spacer(modifier = Modifier.height(6.dp))
                Text(when (categorie) {
                    DictionnaireCategorie.DANGEREUX -> strAlimCatDangereuxDesc()
                    DictionnaireCategorie.AUTORISES -> strAlimCatAutorisesDesc()
                    DictionnaireCategorie.INGESTION -> strAlimCatIngestionDesc()
                    DictionnaireCategorie.DIGESTION -> strAlimCatDigestionDesc()
                }, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(modifier = Modifier.width(12.dp)); Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = PremiumPalette.PrimarySoft)
        }
    }
}

@Composable
fun DictionnaireListItem(entry: DictionnaireEntry, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = if (isSystemInDarkTheme()) Color(0xFF231B17) else PremiumPalette.PaperSoft), border = BorderStroke(1.dp, if (isSystemInDarkTheme()) Color(0xFF56433B) else PremiumPalette.Border)) {
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) { Text(entry.titre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = marronTexte()); Spacer(modifier = Modifier.height(8.dp)); Text(entry.resume, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) }
            Spacer(modifier = Modifier.width(12.dp)); Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = PremiumPalette.PrimarySoft)
        }
    }
}

@Composable
fun ParametresScreen(modifier: Modifier = Modifier, onRevoirOnboarding: () -> Unit) {
    val context = LocalContext.current
    val version = remember { try { context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "1.0" } catch (e: Exception) { "1.0" } }
    EditorialContainer(modifier = modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 10.dp)) {
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            PremiumCard(centered = true) { EditorialKicker(strParamsKicker(), centered = true); Spacer(modifier = Modifier.height(10.dp)); Text(strParamsAppTitre(), style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center); Spacer(modifier = Modifier.height(6.dp)); AccentChip(strParamsVersion(version)) }
            PremiumCard { EditorialKicker(strParamsTutorielKicker()); Spacer(modifier = Modifier.height(12.dp)); Text(strParamsTutorielTexte(), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant); Spacer(modifier = Modifier.height(14.dp)); SecondaryPremiumButton(strBtnRevoirIntroduction(), onClick = onRevoirOnboarding, leading = { Icon(Icons.Rounded.AutoStories, contentDescription = null) }) }
            PremiumCard {
                EditorialKicker(strParamsConfidentialiteKicker()); Spacer(modifier = Modifier.height(12.dp))
                Text(strParamsConfidentialiteTexte(), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant); Spacer(modifier = Modifier.height(14.dp))
                SecondaryPremiumButton(strBtnPolitiqueConfidentialite(), onClick = { val intent = Intent(Intent.ACTION_VIEW, Uri.parse(when (appLang()) { AppLang.EN -> "https://laurenaharoy-ctrl.github.io/comprendremonchien2/confidentialite-en.html"; AppLang.DE -> "https://laurenaharoy-ctrl.github.io/comprendremonchien2/confidentialite-de.html"; AppLang.ES -> "https://laurenaharoy-ctrl.github.io/comprendremonchien2/confidentialite-es.html"; AppLang.FR -> "https://laurenaharoy-ctrl.github.io/comprendremonchien2/confidentialite.html" })); context.startActivity(intent) }, leading = { Icon(Icons.Rounded.MenuBook, contentDescription = null) })
            }
            PremiumCard(centered = true) { EditorialKicker(strParamsAProposKicker(), centered = true); Spacer(modifier = Modifier.height(10.dp)); Text(strParamsAProposTexte(), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center) }
        }
    }
}

// ─── Page d'information avant le questionnaire ───────────────
@Composable
fun InfoAvantQuestionnaireScreen(modifier: Modifier = Modifier, onCommencer: () -> Unit) {
    val context = LocalContext.current
    val isDark = isSystemInDarkTheme()
    EditorialContainer(modifier = modifier.fillMaxSize().windowInsetsPadding(WindowInsets.navigationBars).padding(horizontal = 20.dp, vertical = 8.dp)) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(tr("Avant de commencer", "Before you start", "Bevor Sie beginnen", "Antes de empezar"),
                style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold, color = marronTexte(), textAlign = TextAlign.Center)

            // Encadré bien visible
            Box(
                modifier = Modifier.fillMaxWidth()
                    .background(PremiumPalette.Primary, RoundedCornerShape(18.dp))
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(tr("100 % gratuit\nSans publicité · Sans inscription", "100% free\nNo ads · No sign-up", "100 % kostenlos\nKeine Werbung · Keine Anmeldung", "100 % gratis\nSin publicidad · Sin registro"),
                    style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White, textAlign = TextAlign.Center)
            }

            Text(tr(
                "Comportementaliste animalier depuis 2007, j'ai créé cette application pour aider les propriétaires qui rencontrent des difficultés avec leur chien, et pour éviter que ces difficultés finissent en abandon.",
                "As an animal behaviorist since 2007, I created this app to help owners who are having difficulties with their dog, and to keep those difficulties from ending in abandonment.",
                "Als Verhaltensberaterin für Tiere seit 2007 habe ich diese App entwickelt, um Haltern zu helfen, die Schwierigkeiten mit ihrem Hund haben, und um zu verhindern, dass diese Schwierigkeiten mit einer Abgabe oder Aussetzung enden.",
                "Especialista en comportamiento animal desde 2007, creé esta aplicación para ayudar a los propietarios que tienen dificultades con su perro y para evitar que esas dificultades terminen en abandono."),
                style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Start, modifier = Modifier.fillMaxWidth())

            Text(tr(
                "C'est pour cette raison qu'elle est entièrement gratuite et ne contient aucune publicité.",
                "That is why it is completely free and contains no ads.",
                "Deshalb ist sie völlig kostenlos und enthält keinerlei Werbung.",
                "Por eso es totalmente gratuita y no contiene publicidad."),
                style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold, color = marronTexte(), textAlign = TextAlign.Start, modifier = Modifier.fillMaxWidth())

            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = if (isDark) Color(0xFF231B17) else PremiumPalette.PaperSoft),
                border = BorderStroke(1.dp, if (isDark) Color(0xFF56433B) else PremiumPalette.Border)) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(tr("Aucune adresse e-mail demandée", "No email address required", "Keine E-Mail-Adresse erforderlich", "No se pide ningún correo electrónico"),
                        style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = marronTexte())
                    Text(tr(
                        "Vos réponses restent sur votre téléphone. À la fin, vous pouvez enregistrer votre bilan en PDF, ou l'envoyer par e-mail à vous-même ou à qui vous voulez (votre vétérinaire, un proche…). L'application n'enregistre jamais aucune adresse, et vous ne recevrez jamais de publicité.",
                        "Your answers stay on your phone. At the end, you can save your PDF report, or email it to yourself or to anyone you like (your vet, a relative…). The app never stores any address, and you will never receive any advertising.",
                        "Ihre Antworten bleiben auf Ihrem Telefon. Am Ende können Sie Ihre Einschätzung als PDF speichern oder per E-Mail an sich selbst oder an wen Sie möchten senden (Ihren Tierarzt, einen Angehörigen…). Die App speichert niemals eine Adresse, und Sie erhalten niemals Werbung.",
                        "Tus respuestas se quedan en tu teléfono. Al final, puedes guardar tu evaluación en PDF o enviártela por correo electrónico o enviarla a quien quieras (tu veterinario, un familiar…). La aplicación nunca guarda ninguna dirección y nunca recibirás publicidad."),
                        style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            Text(tr("Le questionnaire prend environ 3 minutes.", "The questionnaire takes about 3 minutes.", "Der Fragebogen dauert etwa 3 Minuten.", "El cuestionario dura unos 3 minutos."),
                style = styleDoux(), color = marronTexte(), textAlign = TextAlign.Center)

            PrimaryGlowButton(text = tr("Commencer le questionnaire", "Start the questionnaire", "Fragebogen starten", "Empezar el cuestionario"),
                onClick = onCommencer, leading = { Icon(Icons.Rounded.Pets, contentDescription = null, tint = Color.White) })

            // Lien vers l'autre application
            Text(
                text = tr("Vous avez aussi un chat ? Découvrez l'application Comprendre mon chat",
                    "Do you also have a cat? Discover the Understanding My Cat app",
                    "Haben Sie auch eine Katze? Entdecken Sie die App Meine Katze verstehen",
                    "¿También tienes un gato? Descubre la aplicación Comprender a mi gato"),
                style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = PremiumPalette.PrimarySoft,
                textAlign = TextAlign.Center, textDecoration = TextDecoration.Underline,
                modifier = Modifier.fillMaxWidth().clickable {
                    try {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=com.laurena.comprendremonchat&utm_source=appli_chien")))
                    } catch (e: Exception) { }
                }.padding(vertical = 8.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
