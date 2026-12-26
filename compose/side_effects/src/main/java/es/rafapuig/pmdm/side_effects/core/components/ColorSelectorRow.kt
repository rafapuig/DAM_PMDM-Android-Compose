package es.rafapuig.pmdm.side_effects.core.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark

@Composable
fun ColorSelectorRow(
    selectedIndex: Int = 0,
    onColorSelected: (Int) -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        buttonColors.forEachIndexed { index, color ->
            ColorButton(
                color = color,
                isSelected = selectedIndex == index,
                onClick = { onColorSelected(index) }
            )
        }
    }
}

@PreviewLightDark
@Composable
fun ColorSelectorRowPreview() {
    ColorSelectorRow()
}