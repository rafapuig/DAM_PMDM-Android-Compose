package es.rafapuig.pmdm.side_effects.examples.temperature.effects.launched_effect.callback

import android.util.Log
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.RememberObserver
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.examples.temperature.core.sensors.CallbackTemperatureSensor
import es.rafapuig.pmdm.side_effects.examples.temperature.core.sensors.TemperatureListener
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme


@Composable
private fun Sensor(
    modifier: Modifier = Modifier
) {
    var temperature by remember {
        mutableFloatStateOf(0f)
    }

    val disposable = remember {
        object : RememberObserver {

            private var dispose: () -> Unit = {}

            fun onDispose(block: () -> Unit = {}) {
                dispose = block
            }

            override fun onRemembered() {
                Log.i(TAG, "Recordando...")
            }

            override fun onForgotten() {
                Log.i(TAG, "Olvidando...")
                dispose()
            }

            override fun onAbandoned() = dispose()
        }
    }

    LaunchedEffect(Unit) {

        with(disposable) {

            val sensor = CallbackTemperatureSensor()

            val listener = TemperatureListener { temperatureCelsius ->
                temperature = temperatureCelsius
            }

            sensor.registerListener(listener, 2000)

            onDispose {
                sensor.unregisterListener(listener)
            }
        }
    }

    Text(
        modifier = modifier,
        text = "Temperatura: $temperature ºC",
        style = MaterialTheme.typography.headlineMedium
    )
}


@Composable
fun LaunchedEffectCallbackTemperatureSensorOK(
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
                    title = { Text("Launched Effect (OK)") },
                    subtitle = { Text("LaunchedEffect - CallbackTemperatureSensor") },
                    titleHorizontalAlignment = Alignment.CenterHorizontally
                )
            }
        ) {
            LaunchedEffectCallbackTemperatureSensorOK(
                modifier = Modifier.padding(it)
            )
        }
    }
}