package es.rafapuig.pmdm.side_effects.effect_handlers.remember_coroutine_scope

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * https://developer.android.com/develop/ui/compose/side-effects#remembercoroutinescope
 */

@Composable
fun RememberCoroutineDemo(
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {
    /**
     * rememberCoroutineScope
     * obtiene un ámbito de corrutinas conocedor de la composición
     * (que esta consciente el todo momento de lo que sucede a la composición)
     * Este ámbito de corrutinas creado nos permite lanzar una corrutina
     * fuera del ámbito de un composable
     * (por ejemplo,
     * en las lambdas que escribimos como callbacks controladores de eventos)
     *
     * Entonces, lo usamos cuando queremos lanzar una corrutina fuera
     * del ámbito del composable. Po ejemplo, en repuesta a eventos de callback
     * como clicks que necesiten ejecutar tareas suspendibles.
     *
     * y queremos que el scope de la corrutina vaya ligado al ciclo
     * de vida (entrada / salida de la composición)
     * del composable donde fue creado.
     *
     * Devuelve un scope de corrutinas vinculado al punto de composición
     * donde fue llamada.
     */

    // Este scope de corrutinas está vinculado al ciclo de vida
    // del composable RememberCoroutineDemo
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            /**
             * Establecemos la función de callback
             * para el evento clic del botón
             * mediante una lambda
             */
            onClick = {
                /**
                 * Este es el lugar correcto para lanzar una corrutina
                 * con el scope ligado al ciclo de vida del composable.
                 *
                 * Al lanzar la corrutina con el despachador de hilos IO
                 * la tarea se ejecuta en otro hilo que no es el Main
                 * correspondiente a la UI
                 */
                coroutineScope.launch(Dispatchers.IO) {
                    // Realizar una tarea suspendable / asíncrona
                    performSlowTask(snackbarHostState)
                }
            }
        ) {
            Text("Iniciar Tarea Lenta")
        }
    }
}


@Preview(showSystemUi = true)
@Composable
private fun RememberCoroutineDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {

        val snackbarHostState = remember { SnackbarHostState() }

        Scaffold(
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState)
            }
        ) { innerPadding ->
            RememberCoroutineDemo(
                snackbarHostState = snackbarHostState,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}