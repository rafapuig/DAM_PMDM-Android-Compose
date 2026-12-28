package es.rafapuig.pmdm.lifecycle.awareness.compose.event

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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.eventFlow
import es.rafapuig.pmdm.compose.lifecycle.TAG
import es.rafapuig.pmdm.compose.lifecycle.ui.theme.PMDMComposeTheme

/**
 * https://developer.android.com/topic/libraries/architecture/lifecycle#lc
 */
@Composable
fun LifecycleEventFlowDemo(
    modifier: Modifier = Modifier
) {
    Log.i(TAG,"Componiendo LifecycleEventFlowDemo...")

    // El lifecycleOwner (normalmente el componente con ciclo de vida es la actividad)
    val lifecycleOwner = LocalLifecycleOwner.current

    // Es un Flow (un cold flow)
    val ownerLifecycleEventFlow = remember { lifecycleOwner.lifecycle.eventFlow }

    val currentLifecycleEvent by ownerLifecycleEventFlow.collectAsState(Lifecycle.Event.ON_ANY)

    LaunchedEffect(lifecycleOwner) {
        ownerLifecycleEventFlow.collect {lifecycleState ->
            Log.d(TAG, "Lifecycle event: $lifecycleState")
        }
    }

    SideEffect {
        Log.i(TAG, "Lifecycle State actual: $currentLifecycleEvent")
    }

    Text(
        text = currentLifecycleEvent.toString(),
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
            LifecycleEventFlowDemo(
                modifier = Modifier.padding(it)
            )
        }
    }
}