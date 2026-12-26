package es.rafapuig.pmdm.side_effects.effect_handlers.launched_effect.with_key.example.flow

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.effect_handlers.launched_effect.with_key.example.cities
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.flow.transform
import kotlinx.coroutines.time.debounce
import kotlin.time.Duration.Companion.seconds


@Composable
fun LaunchedEffectDebounceFlowDemo(
    onSearch: (String) -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Búsqueda con debounce de 1 segundo") }
            )
        }
    ) { innerPadding ->

        var query by remember { mutableStateOf("") }

        //var filteredCities by remember { mutableStateOf(emptyList<String>()) }
        val filteredCities = remember { mutableStateListOf<String>() }

        var isSearching by remember { mutableStateOf(false) }

        /**
         * Cuando cambia query
         * se cancela la corrutina anterior y se lanza otra nueva.
         *
         * (Dentro de la corrutina se están usando variables delegadas en estados
         * de compose:
         * - isSearching
         * - filteredCities
         * y, por tanto, van a leer el valor actualizado de estos estados,
         * pero solamente un cambio de query cancela la tarea de la corrutina e inicia
         * otra nueva
         * )
         */
        LaunchedEffect(query) {

            //filteredCities =
            @OptIn(FlowPreview::class)
            snapshotFlow { query }
                .onEach { isSearching = false }
                /** Si ha pasado un segundo
                 * se procederá a  iniciar la búsqueda,
                 * lo indicamos visualmente cambiando el estado de isSearching a true
                 * (lo que provocará una recomposición)
                 * */
                .debounce(1.seconds)
                .onEach { isSearching = true }
                /** Ahora se simula una latencia de un segundo en la red */
                .onEach { delay(1.seconds) }
                .onEach { isSearching = false }
                /** Se filtra cada ciudad según criterio de la query */
                .transform { currentQuery ->
                    filteredCities.clear()
                    cities.filter {
                        it.contains(currentQuery, ignoreCase = true)
                    }.forEach {
                        emit(it)
                    }
                }
                /** Se actualiza el estado de filteredCities */
                .toList(filteredCities)
        }


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
        ) {

            TextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Buscar...") },
                modifier = Modifier.fillMaxWidth()
            )

            if (isSearching) {
                Text(text = "Buscando...")
            } else {
                LazyColumn {
                    items(filteredCities) { city ->
                        Text(text = city)
                    }
                }
            }

        }
    }
}


@Preview
@Composable
private fun LaunchedEffectDebounceFlowDemoPreview() {
    PMDMComposeTheme {
        LaunchedEffectDebounceFlowDemo { }
    }
}