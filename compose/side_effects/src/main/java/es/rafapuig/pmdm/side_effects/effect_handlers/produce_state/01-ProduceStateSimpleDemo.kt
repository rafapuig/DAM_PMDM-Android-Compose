package es.rafapuig.pmdm.side_effects.effect_handlers.produce_state

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

/**
 * Ejemplo minimalista de `produceState`:
 *
 * Convierte un cronómetro (corrutina ligada a la composición) en un `State<Int>`
 * de solo lectura que empieza en `initialValue = 0` y se actualiza cada segundo.
 *
 * Equivale a escribir:
 * ```kotlin
 * var seconds by remember { mutableIntStateOf(0) }
 * LaunchedEffect(Unit) {
 *     while (true) {
 *         delay(1.seconds)
 *         seconds++
 *     }
 * }
 * ```
 */
@Composable
fun ProduceStateSimpleDemo(
    modifier: Modifier = Modifier,
) {
    val seconds by produceState(initialValue = 0) {
        while (true) {
            delay(1.seconds)
            value++
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "Segundos: $seconds",
            style = MaterialTheme.typography.headlineLarge,
        )
    }
}

@Preview
@Composable
private fun ProduceStateSimpleDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold { innerPadding ->
            ProduceStateSimpleDemo(
                modifier = Modifier.padding(innerPadding),
            )
        }
    }
}
