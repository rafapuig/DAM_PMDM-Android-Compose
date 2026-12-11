package es.rafapuig.pmdm.compose.learning.components.scaffold.appbars

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AppBarRow
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FlexibleBottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.compose.learning.ui.theme.PMDMComposeTheme

@Composable
fun FlexibleBottomAppBarDemo() {

    val icons =
        listOf(
            Icons.AutoMirrored.Default.ArrowBack,
            Icons.AutoMirrored.Default.ArrowForward,
            Icons.Default.Add,
            Icons.Default.Check,
            Icons.Default.Edit,
            Icons.Default.Favorite,
        )

    val items = listOf("Back", "Forward", "Add", "Check", "Edit", "Favorite")

    FlexibleBottomAppBar(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = BottomAppBarDefaults.FlexibleFixedHorizontalArrangement,
    ) {
        AppBarRow(
            maxItemCount = 5,
            overflowIndicator = { menuState ->
                IconButton(
                    onClick = {
                        if (menuState.isShowing) {
                            menuState.dismiss()
                        } else {
                            menuState.show()
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Overflow",
                    )
                }
            }
        ) {
            items.forEachIndexed { index, item ->
                // función DSL de AppBarRow para añadir un item clickable
                clickableItem(
                    onClick = { /* doSomething() */ },
                    icon = {
                        Icon(
                            imageVector = icons[index],
                            contentDescription = item,
                        )
                    },
                    label = item,
                )
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun FlexibleBottomAppBarDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold(
            bottomBar = { FlexibleBottomAppBarDemo() },
            topBar = {
                TopAppBar(
                    title = { Text("Demo de Flexible Bottom App Bar") },
                )
            }
        ) {

        }
    }
}