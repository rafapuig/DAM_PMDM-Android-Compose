package es.rafapuig.pmdm.compose.sensors.dashboard.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.compose.sensors.core.domain.model.GyroscopeData
import es.rafapuig.pmdm.compose.sensors.core.ui.utils.format
import es.rafapuig.pmdm.compose.sensors.ui.theme.PMDMComposeTheme

@Composable
fun GyroscopeGraph(
    gyroscope: GyroscopeData,
    modifier: Modifier = Modifier
) {
    Column {
        // Giroscopio
        with(gyroscope) {
            Text(
                "Giroscopio: " +
                        "x=${x.format(2)}, " +
                        "y=${y.format(2)}, " +
                        "z=${z.format(2)}",
                color = Color.Magenta
            )
            GraphBar(x, y, z)
        }
    }
}


@Preview
@Composable
private fun GyroscopeGraphPreview() {
    PMDMComposeTheme {
        GyroscopeGraph(
            GyroscopeData(1f,2f,3f)
        )
    }
}