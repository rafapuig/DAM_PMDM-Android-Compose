package es.rafapuig.pmdm.lifecycle.awareness.compose.examples.sensors

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.LifecycleResumeEffect
import es.rafapuig.pmdm.compose.lifecycle.TAG

@Composable
fun SensorEffect(
    sensorType: Int,
    onSensorChanged: (SensorData) -> Unit = {}
) {
    val context = LocalContext.current

    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    //val scope = rememberCoroutineScope()


    LifecycleResumeEffect(sensorManager) {

        val sensor = sensorManager.getDefaultSensor(sensorType)

        val listener = object : SensorEventListener {

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit

            override fun onSensorChanged(event: SensorEvent) {
                /**
                 * Actualizar la UI
                 */
                with(event) {
                    onSensorChanged(
                        SensorData(
                            values[0],
                            values[1],
                            values[2]
                        )
                    )
                }
            }
        }

        Log.i(TAG, "SensorEffect en ${lifecycle.currentState}")

        sensorManager.registerListener(listener, sensor, SensorManager.SENSOR_DELAY_NORMAL)

        onPauseOrDispose {
            Log.i(TAG, "SensorEffect en ${lifecycle.currentState}")
            sensorManager.unregisterListener(listener)
        }
    }

}