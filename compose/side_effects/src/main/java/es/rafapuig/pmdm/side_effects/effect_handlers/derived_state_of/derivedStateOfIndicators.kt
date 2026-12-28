package es.rafapuig.pmdm.side_effects.effect_handlers.derived_state_of

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.unit.sp
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.effect_handlers.derived_state_of.components.Indicator
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme

@Composable
fun CounterText(counterProvider: () -> Int) {
    Log.i(TAG, "Componiendo CounterText")
    Text(text = "${counterProvider()}", fontSize = 128.sp)
}

@Composable
fun PositiveIndicatorWithoutDerived(
    counterProvider: () -> Int,
    modifier: Modifier = Modifier
) {
    /**
     * Lee counterProvider() directamente en composición:
     * se recompone en CADA cambio del contador (1, 2, 3, 4...)
     */
    val isPositive = counterProvider() >= 0
    Log.i(TAG, "Componiendo Indicator SIN derivedStateOf (isPositive = $isPositive)")
    Indicator(
        active = isPositive,
        modifier = modifier
    )
}

@Composable
fun PositiveIndicatorWithDerived(
    counterProvider: () -> Int,
    modifier: Modifier = Modifier
) {
    /**
     * Solo se suscribe al Boolean resultante de derivedStateOf:
     * NO se recompone al pasar de 1 → 2 → 3 → 4
     * SOLO se recompone cuando cruza el 0 (true ↔ false)
     */
    val isPositive by remember(counterProvider) {
        derivedStateOf {
            Log.i(TAG, "Calculando derivedStateOf...")
            counterProvider() >= 0
        }
    }
    Log.i(TAG, "Componiendo Indicator CON derivedStateOf (isPositive = $isPositive)")
    Indicator(
        active = isPositive,
        modifier = modifier
    )
}


@Composable
fun DerivedStateDemo() {

    Log.i(TAG, "Componiendo DerivedStateDemo")

    Scaffold { innerPadding ->

        var counter by remember { mutableIntStateOf(0) }

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement
                .spacedBy(16.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Row(
                modifier = Modifier.fillMaxWidth(.8f),
                horizontalArrangement = Arrangement
                    .spacedBy(16.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PositiveIndicatorWithoutDerived(
                    counterProvider = { counter },
                    modifier = Modifier.weight(1f)
                )
                PositiveIndicatorWithDerived(
                    counterProvider = { counter },
                    modifier = Modifier.weight(1f)
                )
            }

            CounterText(counterProvider = { counter })

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement
                    .spacedBy(16.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { counter -= 1 }
                ) {
                    Text("Decrementar")
                }
                Button(
                    onClick = { counter += 1 }
                ) {
                    Text("Incrementar")
                }
            }

            Button(
                onClick = { counter = 0 }
            ) {
                Text("Reiniciar")
            }

        }
    }
}


@Preview
@Composable
private fun DerivedStateDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        DerivedStateDemo()
    }
}
