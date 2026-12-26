package es.rafapuig.pmdm.compose.sensors.dashboard.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.compose.sensors.core.domain.model.AccelerometerData
import es.rafapuig.pmdm.compose.sensors.core.ui.utils.format
import es.rafapuig.pmdm.compose.sensors.ui.theme.PMDMComposeTheme

@Composable
fun AccelerometerGraph(
    accelerometer: AccelerometerData,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        // Acelerómetro
        with(accelerometer) {
            Text(
                "Acelerómetro: " +
                        "x=${x.format(2)}, " +
                        "y=${y.format(2)}, " +
                        "z=${z.format(2)}",
                color = Color.Cyan
            )
            GraphBar(x, y, z)
        }
    }
}

@Preview
@Composable
private fun AccelerometerGraphPreview() {
    PMDMComposeTheme {
        AccelerometerGraph(
            accelerometer = AccelerometerData(1f,2f,3f)
        )
    }
    
}
