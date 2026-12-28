package es.rafapuig.pmdm.side_effects.effect_handlers.produce_state

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.util.Log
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme


@Composable
fun LuxSensor() {

    val context = LocalContext.current

    val luxValue by produceState(0) {

        val sensorManager = context.applicationContext
            .getSystemService(Context.SENSOR_SERVICE) as SensorManager

        val sensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        val listener = object : SensorEventListener {

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit

            override fun onSensorChanged(event: SensorEvent?) {
                Log.i(TAG, "onSensorChanged...")
                event?.let {
                    value = it.values[0].toInt()
                }
            }
        }

        sensorManager.registerListener(
            listener, sensor,
            SensorManager.SENSOR_DELAY_NORMAL
        )

        /**
         * Se ejecuta cuando el composable abandona la composición
         */

        awaitDispose {
            Log.i(TAG, "Ejecutando awaitDispose...")
            /**
             * Si no desregistramos aquí el listener
             * se seguirán produciendo llamadas a onSensorChanged
             */
            sensorManager.unregisterListener(listener)
        }
    }

    Text(text = "$luxValue", fontSize = 128.sp)
}


@Composable
fun ProduceStateLuxSensorDemo(
    modifier: Modifier = Modifier
) {

    var toggle by remember { mutableStateOf(false) }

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
                LuxSensor()
            }
        }
        Box(
            modifier = Modifier
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Button(onClick = { toggle = !toggle }) {
                Text(text = if (toggle) "Stop" else "Start")
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun ProduceStateLuxSensorDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold { innerPadding ->
            ProduceStateLuxSensorDemo(Modifier.padding(innerPadding))
        }
    }
}