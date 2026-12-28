package es.rafapuig.pmdm.lifecycle.views.awareness.intro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import es.rafapuig.pmdm.compose.lifecycle.ui.theme.PMDMComposeTheme

/**
 * https://developer.android.com/topic/libraries/architecture/lifecycle#kotlin
 */

/**
 * La clase base ComponentActivity implementa la interface LifecycleOwner
 */
class ObserverActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Registrar el observer en una Activity
        /** Hacemos que la activity sea observada por el Lifecycle observer */
        lifecycle.addObserver(MyObserver())

        /**
         * Hacemos que un MyOwner (que implementa LifecycleOwner)
         * sea observado por otro MyObserver
         */
        val owner = MyOwner()

        owner.lifecycle.addObserver(MyObserver())

        owner.resumeOwner()
        owner.pauseOwner()
        owner.stopOwner()
        owner.startOwner()

        enableEdgeToEdge()

        setContent {
            PMDMComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Text(
                        text = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}