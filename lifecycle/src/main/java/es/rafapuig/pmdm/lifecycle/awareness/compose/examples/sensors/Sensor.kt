package es.rafapuig.pmdm.lifecycle.awareness.compose.examples.sensors

import android.hardware.Sensor
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import es.rafapuig.pmdm.compose.lifecycle.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch

@Composable
fun Sensor(
    type: Int,
    modifier: Modifier = Modifier,
) {
    var sensorData by remember { mutableStateOf(SensorData()) }

    SensorEffect(type) { data ->
        sensorData = data
    }


    var data by remember { mutableStateOf(SensorData()) }

    val scope = rememberCoroutineScope()

    SensorSharedFlowEffect(type) {
        val d by it.collectAsStateWithLifecycle(SensorData())
        Text("Dd: $d")

        LaunchedEffect(Unit) {
            it.collect {
                data = it
            }
        }

        scope.launch {
            it.collect {
                data = it
            }
        }
    }


    Column(
        modifier = modifier
    ) {
        Text("X: ${String.format("%.3f", sensorData.x)}")
        Text("Y: ${String.format("%.3f", sensorData.y)}")
        Text("Z: ${String.format("%.3f", sensorData.z)}")

        Text("X: ${String.format("%.3f", data.x)}")
        Text("Y: ${String.format("%.3f", data.y)}")
        Text("Z: ${String.format("%.3f", data.z)}")
    }

}

@Preview
@Composable
private fun SensorPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Surface {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Sensor(Sensor.TYPE_ACCELEROMETER)
            }
        }
    }
}