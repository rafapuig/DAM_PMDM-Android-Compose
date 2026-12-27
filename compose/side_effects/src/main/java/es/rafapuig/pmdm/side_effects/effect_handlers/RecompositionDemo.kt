package es.rafapuig.pmdm.side_effects.effect_handlers

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme


private var recompositions = 0

@Preview
@Composable
fun RecompositionDemo(
    modifier: Modifier = Modifier
) {
    Log.i(TAG, "Componiendo RecompositionDemo...")

    var toggle by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = {
            /**
             * La lambda callback del evento onclick
             * NO pertenece a la función composable RecompositionDemo,
             * y, por tanto, NO se lee el valor del estado delegado en toggle
             * en el composable
             */
            toggle = !toggle }
        ) {
            Text("Toggle")
        }
        // LEEMOS EL ESTADO → provoca recomposición real
        //Text("Toggle state: $toggle")

        // LEEMOS EL ESTADO → provoca recomposición real
        //Log.i(TAG, "Toggle state: $toggle")

        Text("Recompositions: $recompositions")

    }
    Log.i(TAG, "Recompositions: $recompositions")

    SideEffect { recompositions++ }

    SideEffect {
        // LEEMOS EL ESTADO → pero fuera del composable, es la lambda del efecto
        // No produce recomposición
        Log.i(TAG, "Toggle state: $toggle")
        recompositions++
    }
}


@Preview
@Composable
private fun RecompositionDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold { innerPadding ->
            RecompositionDemo(modifier = Modifier.padding(innerPadding))
        }
    }
}
