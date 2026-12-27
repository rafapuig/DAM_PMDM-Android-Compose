package es.rafapuig.pmdm.side_effects

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.effect_handlers.derivedStateOf.DerivedStateSimpleDemo
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PMDMComposeTheme(darkTheme = true) {
                Scaffold { innerPadding ->
                    DerivedStateSimpleDemo(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
