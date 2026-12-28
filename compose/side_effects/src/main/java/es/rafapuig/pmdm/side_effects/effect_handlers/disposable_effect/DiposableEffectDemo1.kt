package es.rafapuig.pmdm.side_effects.effect_handlers.disposable_effect

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds


@Composable
fun Counter(
    scope: CoroutineScope
) {

    var counterState by remember { mutableIntStateOf(0) }

    Text(text = "$counterState", fontSize = 128.sp)

    DisposableEffect(Unit) {

        /**
         * Lanzamos una corrutina con un scope ligado al composable padre
         * (que es scope que hemos recibido como argumento)
         */
        val job = scope.launch {
            var counter = 0
            while (true) {
                delay(1.seconds)
                println("Tick desde :$this")
                counter++
                counterState = counter
            }
        }

        /** Se ejecuta cuando el composable va a salir de la composición */
        onDispose {
            println("DisposableEffectDemo onDispose")
            /** Si no cancelamos la corrutina se mantendría en ejecución */
            /** Porque el CoroutineScope es el del composable padre */
            job.cancel()
        }
    }
}


@Composable
fun DisposableEffectDemo(
    modifier: Modifier = Modifier
) {

    var toggle by remember { mutableStateOf(false) }

    /**
     * Creamos un scope de corrutinas ligado al ciclo de vida
     * en la composición de DisposableEffectDemo
     */
    val scope = rememberCoroutineScope()


    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            if (toggle) {
                /**
                 * Dependiendo del valor de toggle
                 * Counter entra o sale de la Composición
                 */
                Counter(scope)
            }
        }
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Button(onClick = { toggle = !toggle }) {
                Text(text = if (toggle) "Stop" else "Start")
            }
        }
    }
}

@Preview
@Composable
private fun DisposableEffectDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold { innerPadding ->
            DisposableEffectDemo(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
    
}