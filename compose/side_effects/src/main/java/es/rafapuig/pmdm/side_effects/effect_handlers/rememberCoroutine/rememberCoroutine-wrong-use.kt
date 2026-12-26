package es.rafapuig.pmdm.side_effects.effect_handlers.rememberCoroutine

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch


@Composable
fun ComposableCannotLaunchCoroutine(
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {

    Log.i(TAG, "Llamada por comp / recomp a ComposableCannotLaunchCoroutine !!!")

    // Creamos un scope de corrutinas ligado al composable ComposableCannotLaunchCoroutine
    val coroutineScope = rememberCoroutineScope()

    /**
     * Esto es un ejemplo de lo que NUNCA se debería hacer
     * dado que con cada recomposición de ComposableCannotLaunchCoroutine
     * se lanzaría una nueva corrutina
     */
    Log.i(TAG, "Lanzando corrutina ...")
    coroutineScope.launch(Dispatchers.IO) {
        Log.i(TAG, "Ejecutando corrutina ${coroutineContext[Job]}...")
        /**
         * Observa el LogCat y verás como se lanza una nueva corrutina
         * con cada recomposición de ComposableCannotLaunchCoroutine
         * (escribe en el TextField)
         */
        try {
            performSlowTask(snackbarHostState)
        } catch (ex: CancellationException) {
            Log.i(TAG, "Cancelando corrutina ${coroutineContext[Job]}...")
            throw ex
        }
    }

    var checked by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Switch(
            checked = checked,
            onCheckedChange = { checked = it }
        )
    }
}

@Preview
@Composable
private fun ComposableCannotLaunchCoroutinePreview() {
    PMDMComposeTheme(darkTheme = true) {
        val snackbarHostState = remember { SnackbarHostState() }
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { innerPadding ->
            ComposableCannotLaunchCoroutine(
                snackbarHostState = snackbarHostState,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}