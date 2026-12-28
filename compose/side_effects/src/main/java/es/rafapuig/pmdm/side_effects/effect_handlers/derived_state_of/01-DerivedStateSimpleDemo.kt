package es.rafapuig.pmdm.side_effects.effect_handlers.derived_state_of

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme

/**
 * https://developer.android.com/develop/ui/compose/side-effects#derivedstateof
 */

/**
 * Ejemplo minimalista de `derivedStateOf`:
 *
 * El dato `count` cambia en cada clic (0, 1, 2, 3, 4, 5, 6...),
 * pero la condición `goalReached` solo cambia cuando cruza 5 (`false` → `true`).
 *
 * En Logcat (filtrando por TAG):
 * - Clics 1, 2, 3 y 4: se evalúa `count >= 5`, pero `GoalBanner` NO se recompone.
 * - Clic 5: `goalReached` pasa a `true` → `GoalBanner` SÍ se recompone y muestra el mensaje.
 * - Clics 6, 7, 8...: sigue siendo `true` → `GoalBanner` NO se vuelve a recomponer.
 */
@Composable
fun DerivedStateSimpleDemo(
    modifier: Modifier = Modifier,
) {
    var count by remember { mutableIntStateOf(0) }

    Log.i(TAG, "Componiendo DerivedStateSimpleDemo")

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SimpleCounterText { count }

        Button(onClick = { count++ }) {
            Text(text = "Sumar")
        }

        GoalBanner { count }
    }
}

@Composable
private fun SimpleCounterText(
    countProvider: () -> Int,
) {
    Text(text = "Clics: ${countProvider()}")
}

@Composable
private fun GoalBanner(
    countProvider: () -> Int
) {
    val goalReached by remember(countProvider) {
        derivedStateOf {
            Log.i(TAG, "Evaluando count >= 5...")
            countProvider() >= 5
        }
    }

    Log.i(TAG, "Componiendo GoalBanner (goalReached = $goalReached, hash = ${countProvider.hashCode()})")

    if (goalReached) {
        Text(text = "¡Objetivo alcanzado!")
    }
}

@Preview
@Composable
private fun DerivedStateSimpleDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold { innerPadding ->
            DerivedStateSimpleDemo(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
