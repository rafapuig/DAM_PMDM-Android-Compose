package es.rafapuig.pmdm.side_effects.effect_handlers.derivedStateOf.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme

@Composable
fun Indicator(
    active : Boolean,
    modifier: Modifier = Modifier
) {
    val backcolor = if (active) Color.Green else Color.Red

    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(backcolor)
            .aspectRatio(1f)
    )
}

@Preview
@Composable
private fun IndicatorPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Indicator(active = true)
    }
}

@Preview
@Composable
private fun IndicatorInactivePreview() {
    PMDMComposeTheme(darkTheme = true) {
        Indicator(active = false)
    }
}