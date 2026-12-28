package es.rafapuig.pmdm.side_effects.effect_handlers.snapshot_flow.example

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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds


@Composable
fun LaunchedEffectDebounceDemo(
    modifier: Modifier = Modifier
) {
    var query by remember { mutableStateOf("") }

    var filteredCities by remember {
        mutableStateOf(emptyList<String>())
    }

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

        isSearching = false

        /** Esperamos un segundo */
        /** Si mientras tanto cambia query se relanzará la corrutina */
        delay(1.seconds)

        /** Si ha pasado un segundo
         * se procederá a  iniciar la búsqueda,
         * lo indicamos visualmente cambiando el estado de isSearching a true
         * (lo que provocará una recomposición)
         * */
        isSearching = true

        /** Ahora se simula una latencia de un segundo en la red */
        delay(1.seconds)
        isSearching = false

        /** Se actualiza el estado de filteredCities */
        filteredCities = cities.filter {
            it.contains(query, ignoreCase = true)
        }

    }


    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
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


@Preview
@Composable
private fun LaunchedEffectDebounceDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(text = "Búsqueda sin flow") },
                    subtitle = { Text(text = "Con debounce de 1 segundo - MutableStateList") },
                    titleHorizontalAlignment = Alignment.CenterHorizontally
                )
            }
        ) { innerPadding ->
            LaunchedEffectDebounceDemo(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}