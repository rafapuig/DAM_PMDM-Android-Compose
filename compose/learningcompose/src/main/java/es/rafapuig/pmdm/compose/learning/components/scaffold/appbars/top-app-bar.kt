package es.rafapuig.pmdm.compose.learning.components.scaffold

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachEmail
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Cast
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.compose.learning.ui.theme.pastel.PastelTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldWithTopAppBarDemo() {
    /**
     * Comportamiento cuando se hace scroll en el contenido de un Scaffold
     * donde se use una TopAppBar que haya aplicado este comportamiento.
     */
    val scrollBehavior =
        TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    val myTopAppBar = @Composable {
        // El composable TopAppBar es experimental
        TopAppBar(
            title = { Text(text = "Top App Bar") },
            // Icono a la izquierda del título
            navigationIcon = {
                IconButton(onClick = {}) {
                    /**
                     * Forma complicada de usar una imagen de icono
                     * (mejor usar el composable Icon:
                     * - no hay que crear un painter a partir de un ImageVector
                     * - no hay que aplicar explícitamente el tinte
                     * )
                     */
                    Image(
                        rememberVectorPainter(Icons.Filled.Menu),
                        null,
                        colorFilter = ColorFilter.tint(LocalContentColor.current)
                    )
                }
            },
            // Iconos a la derecha del título (RowScope)
            actions = {
                IconToggleButton(
                    checked = false,
                    onCheckedChange = {}
                ) {
                    Icon(Icons.Filled.AttachEmail, null)
                }
                IconButton(onClick = {}) {
                    Icon(Icons.Filled.AttachFile, null)
                }
                IconButton(onClick = {}) {
                    Icon(Icons.Filled.Cast, null)
                }
                IconButton(onClick = {}) {
                    Icon(Icons.Filled.MoreVert, null)
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                // Color cuando hay scroll del contenido y este queda oculto detrás de la appbar
                scrolledContainerColor = MaterialTheme.colorScheme.onTertiaryContainer,
                // Color que se usa para el título
                titleContentColor = MaterialTheme.colorScheme.primary,
                navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                actionIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ),
            // aplicamos el comportamiento cuando haya scroll en el contenido del Scaffold
            scrollBehavior = scrollBehavior
        )
    }

    Scaffold(
        modifier = Modifier
            //para que la topAppBar detecte el scroll
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = myTopAppBar,
    ) { innerPadding ->
        Content(innerPadding)
    }
}

/**
 * Observa la diferencia entre usar contentPadding
 * y el modificador padding
 * (El segundo tiene en cuenta también la barra de navegación)
 */
@Composable
private fun Content(
    innerPadding: PaddingValues
) {
    LazyColumn(
        //contentPadding = innerPadding,
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(Color.LightGray, Color.DarkGray)
                )
            )
    ) {
        items(100) {
            Text(
                text = "Item ${it + 1}",
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}

@Preview(
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun ScaffoldWithTopAppBarDemoPreview() {
    PastelTheme {
        ScaffoldWithTopAppBarDemo()
    }
}