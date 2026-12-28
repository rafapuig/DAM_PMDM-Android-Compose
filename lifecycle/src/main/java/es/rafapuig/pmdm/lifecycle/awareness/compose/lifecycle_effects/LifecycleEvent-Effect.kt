package es.rafapuig.pmdm.lifecycle.awareness.compose.lifecycle_effects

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.traceEventEnd
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.LocalLifecycleOwner
import es.rafapuig.pmdm.compose.lifecycle.TAG
import es.rafapuig.pmdm.compose.lifecycle.ui.theme.PMDMComposeTheme

/**
 * https://developer.android.com/topic/libraries/architecture/lifecycle#lco
 */
@Composable
fun LifecycleEventEffectDemo(
    modifier: Modifier = Modifier
) {
    Log.i(TAG,"Componiendo LifecycleEventEffectDemo...")

    var state by remember { mutableStateOf("") }

    LifecycleEventEffect(Lifecycle.Event.ON_CREATE) {
        Log.d(TAG, "Created")
        state = "Created"
    }

    LifecycleEventEffect(Lifecycle.Event.ON_START) {
        Log.d(TAG, "Started")
        state = "Started"
    }

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        Log.d(TAG, "Resumed")
        state = "Resumed"
    }

    LifecycleEventEffect(Lifecycle.Event.ON_PAUSE) {
        Log.d(TAG, "Paused")
        state = "Paused"
    }

    LifecycleEventEffect(Lifecycle.Event.ON_STOP) {
        Log.d(TAG, "Stopped")
        state = "Stopped"
    }

    Text(
        text = state,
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
            LifecycleEventEffectDemo(
                modifier = Modifier.padding(it)
            )
        }
    }
}