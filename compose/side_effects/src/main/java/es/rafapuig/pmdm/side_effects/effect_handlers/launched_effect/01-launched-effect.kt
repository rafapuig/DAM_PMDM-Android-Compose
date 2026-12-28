package es.rafapuig.pmdm.side_effects.effect_handlers.launched_effect

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun ComposableWithLaunchedEffect() {

    var red by remember { mutableFloatStateOf(0f) }

    // Lee el estado delegado en red, se recompone cuando cambia
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(red = red, 0f, 0f))
    )

    /**
     * Para realizar un trabajo durante la vida de un composable
     * y poder llamar a funciones de suspensión.
     *
     * Cuando un LaunchedEffect entra en la Composición (el árbol de la UI),
     * lanza una corrutina que ejecuta el bloque de código pasado como argumento.
     * La corrutina se cancela si el LaunchedEffect sale de la composición.
     *
     * Si el LaunchedEffect se recompone con un valor diferente de la key,
     * entonces también se cancela y se lanza una nueva corrutina.
     *
     * (si ponemos Unit la clave nunca cambia y, por tanto,
     * solo se ejecuta una vez durante el ciclo de vida del composable
     * donde el llamado)
     */
    LaunchedEffect(Unit) {

        Log.d(TAG, "Iniciando la corrutina del bloque LaunchedEffect")

        /** El bloque de LaunchedEffect es un corrutina */
        withContext(Dispatchers.Default) {
            var increment = 0.025f
            while (isActive) {

                delay(100.milliseconds)

                if (red > 1f) increment *= -1f
                if (red < 0f) increment *= -1f

                red += increment // Cambio en estado provoca recomposición

                Log.d(TAG, "Intensidad de rojo: $red")
            }
        }
    }

}

@Preview
@Composable
private fun ComposableWithLaunchedEffectPreview() {
    PMDMComposeTheme(darkTheme = true) {
        ComposableWithLaunchedEffect()
    }
}