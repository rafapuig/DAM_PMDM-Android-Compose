package es.rafapuig.pmdm.side_effects.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme

@Composable
fun ColorButton(
    color: Color,
    isSelected: Boolean = false,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .clickable { onClick() }
            .then(
                if (isSelected)
                    Modifier
                        .border(
                            3.dp,
                            MaterialTheme.colorScheme.onBackground,
                            CircleShape
                        )
                //.padding(16.dp)
                else Modifier
            )
            .background(color)
    )
}

@PreviewLightDark
@Composable
fun ColorButtonPreview() {
    PMDMComposeTheme {
        Surface {
            ColorButton(
                color = Color.Red,
                isSelected = true
            )
        }
    }
}