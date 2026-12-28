package es.rafapuig.pmdm.side_effects.effect_handlers.remember_updated_state.counter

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
import androidx.compose.ui.unit.dp

@Composable
fun CounterCaller(
    counter : @Composable (Int) -> Unit
) {
    Scaffold { innerPadding ->

        var counterStep by remember { mutableIntStateOf(1) }

        val isDecrementEnabled by remember { derivedStateOf { counterStep > 0 } }

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement
                .spacedBy(16.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            counter(counterStep)
            //Counter(step = counterStep)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement
                    .spacedBy(16.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    enabled = isDecrementEnabled,
                    onClick = { counterStep -= 1 }
                ) {
                    Text("Frenar")
                }
                Button(
                    onClick = { counterStep += 1 }
                ) {
                    Text("Acelerar")
                }
            }

            Text(
                text = "Paso de incremento: $counterStep"
            )
        }
    }
}