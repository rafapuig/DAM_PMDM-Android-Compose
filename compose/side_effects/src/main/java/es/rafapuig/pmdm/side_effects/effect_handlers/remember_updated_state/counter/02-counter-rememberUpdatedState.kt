package es.rafapuig.pmdm.side_effects.effect_handlers.remember_updated_state.counter

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.seconds


@Preview
@Composable
fun Counter(
    step: Int = 0
) {
    var counter by remember { mutableIntStateOf(0) }

    val stepState by rememberUpdatedState(newValue = step)

    Text(
        text = "$counter",
        fontSize = 128.sp
    )

    /**
     * Este efecto (el código de la lambda)
     * está utilizando un valor internamente: step
     *
     * Cuando se lanza la corrutina
     * se lee el valor de step
     * step es un parámetro de entrada de la función composable
     *
     * El código de este efecto no se vuelve a lanzar porque
     * la key asociada es Unit y no cambia nunca,
     * por eso el código de la corrutina no lee el valor
     * que puede tener `step` en cada recomposición
     */
    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            var internalCounter = 0
            while (isActive) {
                delay(1.seconds)
                /**
                 * En esta instrucción el valor de step
                 * se cachea al valor que tiene cuando se inicia
                 * la corrutina del LaunchedEffect
                 * Es decir, cuando se recompone el composable Counter
                 * con un nuevo valor del parámetro step
                 * este nuevo valor no se usa en la ejecución del bloque
                 * de la corrutina
                 */
                //internalCounter += step
                /**
                 * Pero si se usa el valor del estado generado
                 * por el effect rememberUpdatedState
                 * si se usa el valor actualizado en el bloque de la corrutina
                 * sin que sea necesario reiniciar la propia corrutina
                 */
                internalCounter += stepState
                counter = internalCounter
            }
        }
    }
}

@Preview
@Composable
private fun RememberUpdateStateDemo1Preview() {
    PMDMComposeTheme(darkTheme = true) {
        CounterCaller { step ->
            Counter(step)
        }
    }
}
