package es.rafapuig.pmdm.side_effects.effect_handlers.launched_effect

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

/**
 * Ejemplo minimalista de `LaunchedEffect`:
 *
 * - Lanza una corrutina al entrar en la composición para poder llamar a funciones `suspend`
 *   (como `delay`).
 * - Al usar `Unit` como clave, se ejecuta UNA sola vez (no se repite en cada recomposición).
 * - Si el composable sale de la composición antes de terminar, la corrutina se cancela sola.
 */
@Composable
fun LaunchedEffectSimpleDemo(
    modifier: Modifier = Modifier,
) {
    var message by remember { mutableStateOf("Cargando...") }

    LaunchedEffect(Unit) {
        delay(2.seconds)
        message = "¡Hola desde LaunchedEffect!"
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.headlineMedium,
        )
    }
}

@Preview
@Composable
private fun LaunchedEffectSimpleDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold { innerPadding ->
            LaunchedEffectSimpleDemo(
                modifier = Modifier.padding(innerPadding),
            )
        }
    }
}
