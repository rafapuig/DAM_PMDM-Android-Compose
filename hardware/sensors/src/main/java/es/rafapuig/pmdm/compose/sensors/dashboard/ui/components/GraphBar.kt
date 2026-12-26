package es.rafapuig.pmdm.compose.sensors.dashboard.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun GraphBar(
    v1: Float,
    v2: Float,
    v3: Float,
    modifier: Modifier = Modifier,
    factor: Float = 20f,
    height: Dp = 180.dp,
    colors: List<Color> = listOf(Color.Cyan, Color.Magenta, Color.Yellow)
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
    ) {

        // Ancho por barra
        val widthPerBar = this.size.width / 3

        val strokeWidth = 4f

        val data = listOf(v1, v2, v3)

        data.forEachIndexed { index, value ->

            val barColor = colors[index]

            val topLeft = Offset(
                widthPerBar * index + strokeWidth / 2f,
                size.height - value * factor - strokeWidth / 2f
            )

            val barSize = Size(
                width = widthPerBar - strokeWidth,
                height = value * factor
            )

            drawRect(
                color = barColor,
                topLeft = topLeft,
                size = barSize,
                style = Stroke(strokeWidth)
            )
        }
    }
}


@Preview(showBackground = false)
@Composable
fun GraphBarPreview() {
    GraphBar(1f, 3f, 2f)
}

