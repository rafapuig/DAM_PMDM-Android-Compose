package es.rafapuig.pmdm.side_effects.examples.temperature.effects.produce_state.callback

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.examples.temperature.core.sensors.CallbackTemperatureSensor
import es.rafapuig.pmdm.side_effects.examples.temperature.core.sensors.asFlow
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme

@Composable
private fun produceTemperatureState() = produceState(0f) {

    val sensor = CallbackTemperatureSensor()

    sensor.asFlow(2_000).collect {
        value = it
    }

}


@Composable
private fun Sensor(
    modifier: Modifier = Modifier
) {
    val temperature by produceTemperatureState()

    Text(
        modifier = modifier,
        text = "Temperatura: $temperature ºC",
        style = MaterialTheme.typography.headlineMedium
    )
}


@Composable
fun ProduceStateCallbackAsFlowTemperatureSensor(
    modifier: Modifier = Modifier
) {
    var enabled by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (enabled) {
            Sensor()
        } else {
            Text(
                text = "Activa el sensor",
                style = MaterialTheme.typography.headlineMedium
            )
        }
        Switch(
            checked = enabled,
            onCheckedChange = { enabled = it }
        )
    }
}


@Preview
@Composable
private fun TemperatureSensorPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("CallbackSensor AsFlow") },
                    subtitle = { Text("ProduceState - CallbackTemperatureSensor") },
                    titleHorizontalAlignment = Alignment.CenterHorizontally
                )
            }
        ) {
            ProduceStateCallbackAsFlowTemperatureSensor(
                modifier = Modifier.padding(it)
            )
        }
    }
}