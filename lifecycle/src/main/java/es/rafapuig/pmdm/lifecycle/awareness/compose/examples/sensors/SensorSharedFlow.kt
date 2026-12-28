package es.rafapuig.pmdm.lifecycle.awareness.compose.examples.sensors

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.RememberObserver
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import es.rafapuig.pmdm.compose.lifecycle.TAG
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

@Composable
fun SensorSharedFlowEffect(
    sensorType: Int,
    onProvideFlow: @Composable (SharedFlow<SensorData>) -> Unit
) {
    val flow = MutableSharedFlow<SensorData>()

    Log.w(TAG, "Componiendo SensorSharedFlowEffect...")
    onProvideFlow(flow.asSharedFlow())

    val scope = rememberCoroutineScope()

    fun onUpdate(data: SensorData) {
        scope.launch {
            flow.emit(data)
        }
    }

    SensorEffect(sensorType) {
        onUpdate(data = it)
    }
}