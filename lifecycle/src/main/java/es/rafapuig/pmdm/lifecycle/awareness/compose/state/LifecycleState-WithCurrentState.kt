package es.rafapuig.pmdm.lifecycle.awareness.compose.state

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.LocalLifecycleOwner
import es.rafapuig.pmdm.compose.lifecycle.TAG
import es.rafapuig.pmdm.compose.lifecycle.ui.theme.PMDMComposeTheme

/**
 * https://developer.android.com/topic/libraries/architecture/lifecycle#lc
 */
@Composable
fun LifecycleStateWithCurrentStateDemo(
    modifier: Modifier = Modifier
) {
    Log.i(TAG,"Componiendo LifecycleStateWithCurrentStateDemo...")

    /**
     * https://developer.android.com/topic/libraries/architecture/lifecycle#lc-ac
     */
    // El lifecycleOwner (normalmente el componente con ciclo de vida es la actividad)
    val lifecycleOwner = LocalLifecycleOwner.current

    /**
     * El composable Text lee currentState pero no es un estado de Compose
     * es una propiedad común no observable por Compose,
     * por tanto, no produce recomposiciones
     */

    val currentState = lifecycleOwner.lifecycle.currentState

    Text(
        text = currentState.toString(),
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.headlineMedium,
        modifier = modifier
            .systemBarsPadding()
            .fillMaxSize()
            .wrapContentHeight()
    )

    SideEffect {
        Log.d(TAG, "Lifecycle State actual: ${lifecycleOwner.lifecycle.currentState}")
    }
}

@Preview
@Composable
private fun Preview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold {
            LifecycleStateWithCurrentStateDemo(
                modifier = Modifier.padding(it)
            )
        }
    }
}