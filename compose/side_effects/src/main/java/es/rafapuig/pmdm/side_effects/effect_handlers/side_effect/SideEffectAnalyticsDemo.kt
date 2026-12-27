package es.rafapuig.pmdm.side_effects.effect_handlers.side_effect

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme

/**
 * Simula una librería o clase EXTERNA que NO forma parte de Compose
 * (por ejemplo: Firebase Analytics, un logger externo, la Window de Android, etc.).
 *
 * No entiende de `State` ni de recomposiciones: solo tiene propiedades normales.
 */
private object ExternalAnalytics {
    var userPlan: String = "DESCONOCIDO"
        set(value) {
            field = value
            Log.i(TAG, "📦 [ExternalAnalytics] userPlan actualizado a: $value")
        }
}

/**
 * Ejemplo didáctico de `SideEffect`:
 *
 * Objetivo: mantener sincronizado `ExternalAnalytics.userPlan` (código NO-Compose)
 * con el estado que realmente está mostrando `UserProfileScreen` (código Compose).
 *
 * ¿Por qué hace falta `SideEffect`?
 * 1. NO hacerlo directamente en el cuerpo del composable:
 *    una recomposición puede ejecutarse y luego descartarse/cancelarse antes de aplicarse
 *    a la UI; si mutas el objeto externo ahí, quedaría desincronizado con la pantalla.
 *    `SideEffect` solo corre cuando la composición/recomposición TERMINA con éxito.
 *
 * 2. NO basta con ponerlo en el `onClick`:
 *    `UserProfileScreen` recibe `userPlan` como parámetro (podría venir de un ViewModel,
 *    un Flow o la primera composición, donde no ha habido ningún `onClick`).
 *
 * 3. Diferencia frente a `LaunchedEffect(key)`:
 *    - `SideEffect` NO crea corrutinas y se ejecuta tras CADA recomposición exitosa.
 *    - Mira en Logcat qué pasa al pulsar "Sumar clic": `SideEffect` también se ejecuta
 *      porque hubo una recomposición exitosa de `UserProfileScreen`.
 */
@Composable
fun SideEffectAnalyticsDemo(
    modifier: Modifier = Modifier,
) {
    var isPremium by remember { mutableStateOf(false) }
    var clicks by remember { mutableIntStateOf(0) }

    UserProfileScreen(
        userPlan = if (isPremium) "PREMIUM" else "GRATIS",
        clicks = clicks,
        onTogglePlan = { isPremium = !isPremium },
        onIncrementClicks = { clicks++ },
        modifier = modifier,
    )
}

@Composable
private fun UserProfileScreen(
    userPlan: String,
    clicks: Int,
    onTogglePlan: () -> Unit,
    onIncrementClicks: () -> Unit,
    modifier: Modifier = Modifier,
) {
    /**
     * ❌ INCORRECTO: mutar un objeto externo aquí ocurre ANTES de confirmar la recomposición.
     * Si Compose descarta este pase de recomposición, `ExternalAnalytics` quedaría con un
     * valor que el usuario nunca llegó a ver.
     */
    Log.i(TAG, "1️⃣ Componiendo UserProfileScreen (userPlan = $userPlan, clicks = $clicks)")

    /**
     * ✅ CORRECTO: `SideEffect` se ejecuta SOLO después de que esta composición/recomposición
     * haya terminado con éxito y los cambios ya estén confirmados.
     */
    SideEffect {
        Log.i(TAG, "2️⃣ SideEffect ejecutado tras recomposición exitosa")
        ExternalAnalytics.userPlan = userPlan
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Plan actual: $userPlan",
            style = MaterialTheme.typography.headlineSmall,
        )
        Text(
            text = "Clics (otra recomposición): $clicks",
            style = MaterialTheme.typography.bodyLarge,
        )

        Button(onClick = onTogglePlan) {
            Text(text = if (userPlan == "PREMIUM") "Cambiar a GRATIS" else "Cambiar a PREMIUM")
        }

        Button(onClick = onIncrementClicks) {
            Text(text = "Sumar clic")
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Abre Logcat (filtro: $TAG) para ver el orden:\n" +
                    "1️⃣ Primero termina la composición.\n" +
                    "2️⃣ Después se ejecuta SideEffect y actualiza ExternalAnalytics.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(16.dp),
            )
        }
    }
}

@Preview
@Composable
private fun SideEffectAnalyticsDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold { innerPadding ->
            SideEffectAnalyticsDemo(
                modifier = Modifier.padding(innerPadding),
            )
        }
    }
}
