package es.rafapuig.pmdm.side_effects.effect_handlers.derived_state_of

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme

val names = listOf("Juan", "Julio", "Lucía", "Mario", "Carmen", "Luis")

/**
 * Ejemplo didáctico de `derivedStateOf` vs `remember(key)` vs sin `remember`.
 *
 * Qué probar en Logcat (filtrando por TAG):
 * 1. Pulsa "Recomponer":
 *    - (1) Sin remember → RECALCULA aunque `query` no haya cambiado.
 *    - (2) remember(query) → NO recalcula.
 *    - (3) derivedStateOf → NO recalcula.
 *
 * 2. Escribe "j", luego "u", luego "l" ("jul"):
 *    - En las listas filtradas, tanto (2) como (3) recalculan al cambiar `query`,
 *      y `NamesList` puede saltarse si el resultado filtrado no cambia.
 *    - En los indicadores de "Hay coincidencias" de abajo SÍ se ve la diferencia real:
 *      - `HasResultsWithoutDerived` se recompone en CADA tecla ("j", "ju", "jul").
 *      - `HasResultsWithDerived` NO se recompone mientras siga siendo `true`;
 *        solo se recompone al cambiar `true ↔ false` (ej. al escribir "julx").
 */
@Composable
fun SearchListExample(
    modifier: Modifier = Modifier
) {
    Log.i(TAG, "Componiendo SearchListExample...")

    var toggle by remember { mutableStateOf(false) }
    var query by remember { mutableStateOf("") }

    /**
     * (1) MAL: se recalcula en CADA recomposición (incluso al pulsar "Recomponer").
     */
    val filteredNamesWrong = run {
        Log.i(TAG, "(1) Recalculando filtro con query = '$query' (sin remember)")
        names.filter { name ->
            name.contains(query.trim(), ignoreCase = true)
        }
    }

    /**
     * (2) remember(query): se recalcula solo cuando cambia `query`.
     * No se recalcula al pulsar "Recomponer".
     */
    val filteredNamesWithRememberKey = remember(query) {
        Log.i(TAG, "(2) Recalculando filtro con query = '$query' (remember + key)")
        names.filter { name ->
            name.contains(query.trim(), ignoreCase = true)
        }
    }

    /**
     * (3) remember { derivedStateOf { ... } }: también se recalcula solo cuando cambia `query`.
     *
     * Ojo: como `query` ya se lee en este composable (en el `TextField`), `SearchListExample`
     * se recompone en cada tecla de todos modos, así que aquí (2) y (3) se comportan casi igual.
     * Donde `derivedStateOf` brilla de verdad es en un composable que NO lee `query` directamente
     * (ver `HasResultsWithDerived` más abajo).
     */
    val filteredNamesWithDerived by remember {
        derivedStateOf {
            Log.i(TAG, "(3) Recalculando filtro con query = '$query' (derivedStateOf)")
            names.filter { name ->
                name.contains(query.trim(), ignoreCase = true)
            }
        }
    }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = query,
            onValueChange = { query = it },
            label = { Text("Buscar (prueba: j, ju, jul, julx)") }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            HasResultsWithoutDerived(
                queryProvider = { query },
                modifier = Modifier.weight(1f)
            )
            HasResultsWithDerived(
                queryProvider = { query },
                modifier = Modifier.weight(1f)
            )
        }

        HorizontalDivider()

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("(1) Sin remember", style = MaterialTheme.typography.labelMedium)
                NamesList(id = "1", names = filteredNamesWrong)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("(2) remember(key)", style = MaterialTheme.typography.labelMedium)
                NamesList(id = "2", names = filteredNamesWithRememberKey)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("(3) derivedStateOf", style = MaterialTheme.typography.labelMedium)
                NamesList(id = "3", names = filteredNamesWithDerived)
            }
        }

        HorizontalDivider()

        Button(
            onClick = { toggle = !toggle },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(text = "Recomponer")
        }
        /** Leemos el estado para que su cambio produzca recomposición de SearchListExample */
        Text(
            text = "Estado de 'toggle': $toggle",
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

/**
 * Lee `queryProvider()` directamente durante la composición:
 * se recompone en CADA tecla aunque el resultado Boolean no cambie.
 */
@Composable
private fun HasResultsWithoutDerived(
    queryProvider: () -> String,
    modifier: Modifier = Modifier
) {
    val hasResults = names.any {
        it.contains(queryProvider().trim(), ignoreCase = true)
    }
    ResultsText(hasResults, false, modifier)
}

/**
 * Difiere la lectura de `queryProvider()` dentro de `derivedStateOf`:
 * se suscribe únicamente al Boolean resultante (`hasResults`).
 * NO se recompone al escribir "j" → "ju" → "jul";
 * SOLO se recompone cuando cambia `true ↔ false` (ej. al escribir "julx").
 */
@Composable
private fun HasResultsWithDerived(
    queryProvider: () -> String,
    modifier: Modifier = Modifier
) {
    val hasResults by remember(queryProvider) {
        derivedStateOf {
            Log.i(TAG, "HasResults derivedStateOf → calculando...")
            names.any {
                it.contains(queryProvider().trim(), ignoreCase = true)
            }
        }
    }
    ResultsText(hasResults, true, modifier)
}


@Composable
fun ResultsText(
    hasResults: Boolean,
    derived: Boolean,
    modifier: Modifier = Modifier
) {
    val prefix = if (derived) "Con" else "Sin"

    Log.i(TAG, "HasResults ${prefix.uppercase()} derivedStateOf → recompuesto (hasResults = $hasResults)")

    Text(
        text = "$prefix derived:\n${if (hasResults) "Hay resultados" else "Sin resultados"}",
        style = MaterialTheme.typography.bodySmall,
        modifier = modifier
    )
}


@Composable
fun NamesList(
    names: List<String>,
    modifier: Modifier = Modifier,
    id: String = ""
) {
    Log.i(TAG, "Llamada a NamesList ($id)")

    LazyColumn(modifier = modifier) {
        items(names) { name ->
            Text(text = name)
        }
    }
}

@Preview
@Composable
fun SearchListExamplePreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("DerivedStateOf effect") },
                    subtitle = { Text("Recomposiciones evitables") },
                    titleHorizontalAlignment = Alignment.CenterHorizontally
                )
            }
        ) { innerPadding ->
            SearchListExample(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
