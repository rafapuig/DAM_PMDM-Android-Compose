@file:OptIn(ExperimentalMaterial3Api::class)

package es.rafapuig.pmdm.sensors.level.presentation.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.sensors.level.ui.theme.PMDMComposeTheme


@Composable
fun LevelScreen(
    yAxis: Float,
    xAxis: Float,
    color: Color,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = "Sensores - Nivel")
                }
            )
        }
    )
    { innerPadding ->
        LevelScreenContent(
            modifier = Modifier.padding(innerPadding),
            yAxis = yAxis,
            xAxis = xAxis,
            color = color
        )
    }
}



@Preview(
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun LevelScreenPreview() {
    PMDMComposeTheme {
        LevelScreen(
            xAxis = 0.5f,
            yAxis = 0.5f,
            color = Color.Green
        )
    }
}
