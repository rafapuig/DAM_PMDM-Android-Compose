package es.rafapuig.pmdm.side_effects.effect_handlers.derived_state_of

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.launch

/**
 * Ejemplo comparativo:
 *
 * - Izquierda: `remember(listState.firstVisibleItemIndex)` sin `derivedStateOf`.
 *   Como leemos `listState.firstVisibleItemIndex` en composición para pasarlo
 *   como key, TODO el composable se recompone cada vez que cambia el primer ítem
 *   visible al hacer scroll (1 → 2 → 3 → 4...), aunque `showButton` siga valiendo `true`.
 *
 * - Derecha: `remember` SIN key + `derivedStateOf`.
 *   `listState.firstVisibleItemIndex` solo se lee dentro de `derivedStateOf`.
 *   El composable únicamente se suscribe al resultado Boolean (`showButton`),
 *   por lo que SOLO se recompone cuando cambia de `false` ↔ `true`.
 */
@Composable
fun ScrollToTopDerivedStateDemo(
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier.fillMaxSize()) {

        ScrollListWithRememberKey(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        )

        VerticalDivider()

        ScrollListWithDerivedStateOf(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        )
    }
}


@Composable
private fun ScrollListWithRememberKey(
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    /**
     * ❌ Lee `listState.firstVisibleItemIndex` directamente en composición
     * para usarlo como clave de `remember`.
     * Provoca recomposición en CADA cambio de ítem visible.
     */
    val showButton = remember(listState.firstVisibleItemIndex) {
        Log.i(TAG, "(remember + key) Recalculando showButton")
        listState.firstVisibleItemIndex > 0
    }

    Log.i(TAG, "(remember + key) Componiendo lista (showButton = $showButton)")

    Column(modifier = modifier) {
        Text(
            text = "remember(key)",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(12.dp)
        )
        HorizontalDivider()

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize()
            ) {
                items(100) { index ->
                    Text(
                        text = "Elemento $index",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    )
                }
            }

            if (showButton) {
                FloatingActionButton(
                    onClick = {
                        coroutineScope.launch {
                            listState.animateScrollToItem(0)
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(12.dp)
                ) {
                    Text(text = "↑")
                }
            }
        }
    }
}


@Composable
private fun ScrollListWithDerivedStateOf(
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    /**
     * ✅ `remember` sin key + `derivedStateOf`.
     * La lectura de `listState.firstVisibleItemIndex` ocurre dentro de `derivedStateOf`,
     * no durante la composición de `ScrollListWithDerivedStateOf`.
     * Solo se recompone cuando `showButton` cambia de `false` ↔ `true`.
     */
    val showButton by remember {
        derivedStateOf {
            Log.i(TAG, "(derivedStateOf) Recalculando showButton")
            listState.firstVisibleItemIndex > 0
        }
    }

    Log.i(TAG, "(derivedStateOf) Componiendo lista (showButton = $showButton)")

    Column(modifier = modifier) {
        Text(
            text = "derivedStateOf",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(12.dp)
        )
        HorizontalDivider()

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize()
            ) {
                items(100) { index ->
                    Text(
                        text = "Elemento $index",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    )
                }
            }

            if (showButton) {
                FloatingActionButton(
                    onClick = {
                        coroutineScope.launch {
                            listState.animateScrollToItem(0)
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(12.dp)
                ) {
                    Text(text = "↑")
                }
            }
        }
    }
}

@Preview
@Composable
private fun ScrollToTopDerivedStateDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold { innerPadding ->
            ScrollToTopDerivedStateDemo(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
