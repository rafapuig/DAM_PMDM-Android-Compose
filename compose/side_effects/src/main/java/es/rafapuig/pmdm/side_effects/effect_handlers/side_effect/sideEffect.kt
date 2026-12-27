package es.rafapuig.pmdm.compose.learning.side_effects.effecthandlers

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme

/**
 * https://developer.android.com/develop/ui/compose/side-effects#sideeffect-publish
 *  *
 * SideEffect se llama cada vez que se produce una recomposición con éxito
 *
 * Compartir / publicar estado de Compose a código no-Compose
 */

@Preview(showBackground = true)
@Composable
fun SideEffectDemo() {

    var checked by remember { mutableStateOf(false) }

    Switch(
        modifier = Modifier.fillMaxSize(),
        checked = checked,
        onCheckedChange = {
            Log.i(TAG,"Cambio de estado del Switch")
            checked = it
        }
    )

    /**
     * Llamar mediante SideEffect
     * garantiza el que efecto se ejecuta después de cada
     * recomposición exitosa.
     * Es incorrecto llevar a cabo el efecto secundario
     * antes de que se haya garantizado una recomposición realizada
     * con éxito.
     */
    SideEffect {
        Log.i(TAG,"Llamada cada vez que hay recomposición con éxito")
    }

}

@Preview
@Composable
private fun SideEffectDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Surface {
            SideEffectDemo()
        }
    }
}