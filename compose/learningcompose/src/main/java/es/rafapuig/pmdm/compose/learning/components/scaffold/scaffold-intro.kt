package es.rafapuig.pmdm.compose.learning.components.scaffold

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.compose.learning.ui.theme.PMDMComposeTheme


/**
 * Un Scaffold es una función composable que sirve de andamiaje, (esqueleto), estructura
 * de la interfaz de usuario.
 * A este esqueleto de UI se le acoplan o ensamblan otros componentes como:
 * - App Bar (top y bottom)
 * - floating action button
 * - etc
 * Proporcionando a la aplicación un Look-and-feel coherente
 *
 * Los componentes a ensamblar en el Scaffold se pasan como argumentos para
 * algunos de los parámetros declarados en la función Scaffold:
 * - topBar
 * - bottomBar
 * - floatingActionButton
 * - etc..
 *
 * El Scaffold acepta un composable como contenido mediante el último parámetro: content
 * La lambda que sirve de argumento de content recibe un argumento de tipo PaddingValues
 *
 * El valor del PaddingValues lo debemos aplicar al composable raíz de nuestra jerarquía de composables
 * que forman el contenido del Scaffold para restringir el tamaño del composable raíz. De esta forma,
 * no se superpone el contenido con los elementos del sistema como las notificaciones, la hora, etc.
 */

@Preview(showSystemUi = true)
@Composable
fun ScaffoldPaddingDemo() {
    PMDMComposeTheme(darkTheme = false) {
        Scaffold { innerPadding -> // padding para dejar espacio para elems del sistema
            // Composable raíz de la jerarquía de composables del contenido del Scaffold
            Box(
                modifier = Modifier
                    // aplicamos el padding proporcionado por el Scaffold
                    // Veremos que no invade las áreas superior e inferior del sistema
                    .padding(innerPadding)
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.primary)
            )
        }
    }
}

