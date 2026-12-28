package es.rafapuig.pmdm.side_effects.examples.temperature.core.sensors

import android.util.Log
import es.rafapuig.pmdm.side_effects.TAG
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.isActive
import kotlin.math.roundToInt
import kotlin.random.Random
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

/**
 * Sensor de temperatura simulado basado en **corrutinas y `Flow`**.
 *
 * Ideal para ejemplos con:
 * - `LaunchedEffect` (`readTemperatureOnce()` o `observeTemperatures().collect { ... }`)
 * - `produceState` (`observeTemperatures().collect { value = it }`)
 * - `collectAsState` / `collectAsStateWithLifecycle`
 *
 * Al estar basado en corrutinas, cuando el scope se cancela (por ejemplo,
 * al cambiar una `key` o salir de la composición), el flujo se detiene solo
 * sin necesidad de desregistrar ningún listener manualmente.
 */
class CoroutineTemperatureSensor(
    initialTemperature: Float = 22.0f,
) {
    private var currentTemperature: Float = initialTemperature

    /**
     * Simula una lectura puntual asíncrona (por ejemplo, una petición a una API meteorológica).
     */
    suspend fun readTemperatureOnce(
        simulatedLatency: Duration = 1.seconds,
    ): Float {
        Log.i(TAG, "[CoroutineTemperatureSensor] Leyendo temperatura...")
        delay(simulatedLatency)
        currentTemperature = nextTemperature(currentTemperature)
        Log.i(TAG, "[CoroutineTemperatureSensor] Lectura recibida: $currentTemperature °C")
        return currentTemperature
    }

    /**
     * Emite lecturas continuas en un [Flow] frío que se cancela automáticamente
     * cuando deja de recolectarse.
     */
    fun observeTemperatures(
        interval: Duration = 1.seconds,
    ): Flow<Float> = flow {
        Log.i(TAG, "[CoroutineTemperatureSensor] Iniciando Flow (intervalo = $interval)")
        try {
            while (currentCoroutineContext().isActive) {
                currentTemperature = nextTemperature(currentTemperature)
                Log.i(TAG, "[CoroutineTemperatureSensor] Emitiendo: $currentTemperature °C")
                emit(currentTemperature)
                delay(interval)
            }
        } catch (ex: CancellationException) {
            Log.i(TAG, "[CoroutineTemperatureSensor] Flow cancelado")
            throw ex
        }
    }

    private fun nextTemperature(current: Float): Float {
        val delta = Random.nextDouble(-0.6, 0.6).toFloat()
        val clamped = (current + delta).coerceIn(15.0f, 35.0f)
        return (clamped * 10f).roundToInt() / 10f
    }
}

/**
 * Puente didáctico entre ambas implementaciones:
 * adapta un [CallbackTemperatureSensor] (callbacks) a un [Flow] usando `callbackFlow`
 * y `awaitClose` para desregistrar automáticamente el listener al cancelar la corrutina.
 */
fun CallbackTemperatureSensor.asFlow(
    intervalMs: Long = 1_000L,
): Flow<Float> = callbackFlow {
    val listener = TemperatureListener { temperature ->
        trySend(temperature)
    }
    registerListener(listener, intervalMs)

    awaitClose {
        unregisterListener(listener)
    }
}
