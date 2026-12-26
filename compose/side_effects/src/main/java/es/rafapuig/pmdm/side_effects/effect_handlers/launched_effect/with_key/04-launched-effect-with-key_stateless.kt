package es.rafapuig.pmdm.side_effects.effect_handlers.launched_effect.ok

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun LaunchedEffectWithKeyStateless(
    rate: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {

    var elapsedTime by remember { mutableLongStateOf(0L) }

    /**
     * Esta entrada del Log la veremos
     * - cuando LaunchedEffectWithKeyDemo entra en la composición
     * - cada vez que haya un cambio de estado
     * que produzca una recomposición del composable LaunchedEffectWithKeyDemo
     */
    Log.i(
        TAG, "Componiendo (o recomponiendo) LaunchedEffectWithKeyDemo..." +
                "con rate = $rate y elapsedTime = $elapsedTime"
    )

    /**
     * La corrutina del bloque lambda de un LaunchedEffect
     * se cancela y se lanza cada vez que cambia el valor de la key (rate)
     */
    LaunchedEffect(key1 = rate) {

        val key = rate

        fun getCoroutineJobId() =
            coroutineContext[Job].toString().split("@")[1]

        Log.d(
            TAG,
            "Lanzando corrutina ${getCoroutineJobId()} con key = $key"
        )

        try {
            val initialTime = System.currentTimeMillis()

            withContext(Dispatchers.Default) {

                while (isActive) {

                    delay(rate.milliseconds)

                    if (rate > 0)
                        elapsedTime = System.currentTimeMillis() - initialTime
                }
            }
        } catch (ex: CancellationException) {
            Log.d(TAG, "Se esta cancelando ${getCoroutineJobId()} con key = $key")
            throw ex
        }
    }

    /**
     * Si queremos que no se cancele la corrutina
     * usamos un LaunchedEffect con key Unit
     *
     * y rememberUpdatedState para que se use el valor actual de rate
     * que recibimos en cada recomposición
     * y con este actualizamos un estado que delegamos
     * en una variable `updatedRate`
     */

    val updatedRate by rememberUpdatedState(
        newValue = run {
            Log.w(TAG, "Rate = $rate")
            rate
        }
    )


    var elapsedTime2 by remember { mutableLongStateOf(0L) }

    /**
     * Este efecto LaunchedEffect tiene como key Unit
     * de manera que solo se lanza en la composición
     */
    LaunchedEffect(Unit) {

        Log.d(TAG, "Lanzando la corrutina ${coroutineContext[Job]} con valor de key = $Unit")

        try {
            val initialTime = System.currentTimeMillis()

            withContext(Dispatchers.Default) {
                while (isActive) {

                    /**
                     * Ahora sí que leemos el valor actual del estado updatedRate
                     * (que es actualizado en cada recomposición a partir
                     * del parámetro de entrada rate del composable LaunchedEffectWithKeyStateless)
                     *
                     */
                    delay(updatedRate.milliseconds)

                    if (updatedRate > 0)
                        elapsedTime2 = System.currentTimeMillis() - initialTime
                }
            }
        } catch (ex: CancellationException) {
            Log.d(TAG, "Cancelando corrutina ${coroutineContext[Job]} con valor de key = $Unit ...")
            throw ex // Para no tragarnos la excepción de cancelación y se pueda cancelar
        }

    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Tiempo transcurrido", fontSize = 30.sp)

        Text("Con reinicio", fontSize = 24.sp)
        Text("$elapsedTime ms", fontSize = 30.sp)

        Text("Sin reinicio", fontSize = 24.sp)
        Text("$elapsedTime2 ms", fontSize = 30.sp)

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = onDecrement) {
                Text("-")
            }
            Text("$rate", fontSize = 30.sp)
            Button(onClick = onIncrement) {
                Text("+")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun LaunchedEffectWithKeyStatelessPreview() {
    PMDMComposeTheme(darkTheme = true) {

        var rate by remember { mutableIntStateOf(100) }

        Surface {
            LaunchedEffectWithKeyStateless(
                rate = rate,
                { rate += 100 },
                onDecrement = { rate -= 100 }
            )
        }
    }
}