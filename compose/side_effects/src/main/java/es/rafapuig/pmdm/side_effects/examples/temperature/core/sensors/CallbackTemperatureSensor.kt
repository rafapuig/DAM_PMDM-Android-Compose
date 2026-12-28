package es.rafapuig.pmdm.side_effects.examples.temperature.core.sensors

import android.os.Handler
import android.os.Looper
import android.util.Log
import es.rafapuig.pmdm.side_effects.TAG
import kotlin.math.roundToInt
import kotlin.random.Random

/**
 * Listener clásico basado en callback (estilo `SensorEventListener` de Android).
 *
 * Al ser `fun interface`, puede usarse tanto con un `object : TemperatureListener`
 * como con una lambda `{ temp -> ... }`.
 */
fun interface TemperatureListener {
    fun onTemperatureChanged(temperatureCelsius: Float)
}

/**
 * Sensor de temperatura simulado basado en **callbacks**.
 *
 * Ideal para ejemplos con:
 * - `DisposableEffect` (`registerListener` / `onDispose { unregisterListener }`)
 * - `produceState` con `awaitDispose { unregisterListener }`
 *
 * Emite una lectura simulada en el hilo principal cada `intervalMs`.
 * Si se olvida llamar a [unregisterListener], los logs de Logcat seguirán
 * apareciendo aunque el composable haya abandonado la composición.
 */
class CallbackTemperatureSensor(
    initialTemperature: Float = 22.0f,
) {
    private val handler = Handler(Looper.getMainLooper())
    private val scheduledTasks = mutableMapOf<TemperatureListener, Runnable>()
    private var currentTemperature: Float = initialTemperature

    fun registerListener(
        listener: TemperatureListener,
        intervalMs: Long = 1_000L,
    ) {
        if (listener in scheduledTasks) return

        Log.i(TAG, "[CallbackTemperatureSensor] Registrando listener (intervalo = ${intervalMs}ms)")

        val task = object : Runnable {
            override fun run() {
                currentTemperature = nextTemperature(currentTemperature)
                Log.i(TAG, "[CallbackTemperatureSensor] Emitiendo: $currentTemperature °C")
                listener.onTemperatureChanged(currentTemperature)
                handler.postDelayed(this, intervalMs)
            }
        }

        scheduledTasks[listener] = task
        // Emitimos una primera lectura inmediata para que la UI no empiece vacía
        handler.post(task)
    }

    fun unregisterListener(listener: TemperatureListener) {
        val task = scheduledTasks.remove(listener) ?: return
        handler.removeCallbacks(task)
        Log.i(TAG, "[CallbackTemperatureSensor] Listener desregistrado")
    }

    private fun nextTemperature(current: Float): Float {
        val delta = Random.nextDouble(-0.6, 0.6).toFloat()
        val clamped = (current + delta).coerceIn(15.0f, 35.0f)
        return (clamped * 10f).roundToInt() / 10f
    }
}
