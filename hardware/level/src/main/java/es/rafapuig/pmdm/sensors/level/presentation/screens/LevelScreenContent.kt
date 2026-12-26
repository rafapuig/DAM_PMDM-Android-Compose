package es.rafapuig.pmdm.sensors.level.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.sensors.level.presentation.components.AxisXPanel
import es.rafapuig.pmdm.sensors.level.presentation.components.AxisYPanel
import es.rafapuig.pmdm.sensors.level.presentation.components.LevelPanel
import es.rafapuig.pmdm.sensors.level.ui.theme.PMDMComposeTheme

@Composable
internal fun LevelScreenContent(
    yAxis: Float,
    xAxis: Float,
    color: Color,
    modifier: Modifier = Modifier
) {
    val panelColumnWeight = .87f
    val panelRowWeight = .87f

    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .weight(panelRowWeight)
                .fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f - panelColumnWeight)
                    .fillMaxSize()
                //.background(Color.Cyan)
            ) {
                AxisYPanel(
                    yAxis = yAxis,
                    fraction = 0.5f
                )
            }

            Box(
                modifier = Modifier
                    .weight(panelColumnWeight)
                    .fillMaxSize()
                //.background(Color.Magenta)
            ) {
                LevelPanel(
                    color = color,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp)
                )
            }
        }
        Row(
            modifier = Modifier
                .weight(1 - panelRowWeight)
                .fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f - panelColumnWeight)
                    .fillMaxSize()
                //.background(Color.Red)
            )
            Box(
                modifier = Modifier
                    .weight(panelColumnWeight)
                    .fillMaxSize()
                //.background(Color.Blue)
            ) {
                AxisXPanel(xAxis = xAxis)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LevelScreenContentPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Surface {
            LevelScreenContent(
                xAxis = 0.5f,
                yAxis = 0.5f,
                color = Color.Green
            )
        }
    }
}