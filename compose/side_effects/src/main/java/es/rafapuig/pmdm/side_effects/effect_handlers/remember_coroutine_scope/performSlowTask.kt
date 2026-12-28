package es.rafapuig.pmdm.side_effects.effect_handlers.remember_coroutine_scope

import android.util.Log
import androidx.compose.material3.SnackbarHostState
import es.rafapuig.pmdm.side_effects.TAG
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

/**
 * performSlowTask llama a funciones de suspensión
 * y, por tanto, debe ser suspend también.
 * Para llamarla necesitamos hacerlo desde una corrutina,
 * para lanzar un corrutina necesitamos un scope de corrutinas,
 * y que ese scope cancele automáticamente la tarea
 * cuando el composable salga de la composición
 */
suspend fun performSlowTask(snackbarHostState: SnackbarHostState) {

    val taskID = currentCoroutineContext()[Job].toString().split("@")[1]

    Log.i(TAG, currentCoroutineContext().toString())

    Log.i(TAG, "Realizando tarea lenta $taskID ...")
    snackbarHostState.showSnackbar("Realizando tarea lenta $taskID ...")

    delay(2.seconds)

    Log.i(TAG, "Tarea lenta $taskID completada!!!")
    snackbarHostState.showSnackbar("Tarea lenta $taskID completada")
}