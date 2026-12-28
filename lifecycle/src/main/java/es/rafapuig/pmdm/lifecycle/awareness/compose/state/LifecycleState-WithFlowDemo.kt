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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
fun LifecycleStateWithFlowDemo(
    modifier: Modifier = Modifier
) {
    Log.i(TAG,"Componiendo LifecycleStateWithFlowDemo...")

    // El lifecycleOwner (normalmente el componente con ciclo de vida es la actividad)
    val lifecycleOwner = LocalLifecycleOwner.current

    // Es un StateFlow (un hot flow)
    val ownerLifecycleStateFlow = lifecycleOwner.lifecycle.currentStateFlow

    val currentLifecycleState by ownerLifecycleStateFlow.collectAsState()

    LaunchedEffect(lifecycleOwner) {
        ownerLifecycleStateFlow.collect {lifecycleState ->
            Log.d(TAG, "Lifecycle State actual: $lifecycleState")
            //Log.d(TAG, "Lifecycle State actual: ${lifecycleOwner.lifecycle.currentState}")
        }
    }

    SideEffect {
        Log.i(TAG, "Lifecycle State actual: $currentLifecycleState")
    }

    Text(
        text = currentLifecycleState.toString(),
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.headlineMedium,
        modifier = modifier
            .systemBarsPadding()
            .fillMaxSize()
            .wrapContentHeight()
    )
}

@Preview
@Composable
private fun Preview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold {
            LifecycleStateWithFlowDemo(
                modifier = Modifier.padding(it)
            )
        }
    }
}