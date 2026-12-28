package es.rafapuig.pmdm.side_effects.effect_handlers.produce_state

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.side_effects.TAG
import es.rafapuig.pmdm.side_effects.ui.theme.PMDMComposeTheme
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

private data class FakeUser(
    val id: Int,
    val name: String,
    val role: String,
)

private sealed interface UserUiState {
    data object Loading : UserUiState
    data class Success(val user: FakeUser) : UserUiState
    data class Error(val message: String) : UserUiState
}

/**
 * Simula una llamada asíncrona a una fuente EXTERNA (red, BD, etc.)
 * que NO sabe nada de Jetpack Compose.
 */
private suspend fun fetchUserFromNetwork(userId: Int): FakeUser {
    delay(2.seconds)
    return when (userId) {
        1 -> FakeUser(id = 1, name = "Esther Malgín", role = "Android Developer")
        2 -> FakeUser(id = 2, name = "Victor Nado", role = "UI Designer")
        3 -> error("No se pudo cargar el usuario #$userId")
        else -> FakeUser(id = userId, name = "Usuario #$userId", role = "Invitado")
    }
}

/**
 * Ejemplo didáctico de `produceState`:
 *
 * Convierte una operación asíncrona externa (`fetchUserFromNetwork`) en un
 * `State<UserUiState>` de solo lectura observable por Compose.
 *
 * Conceptos clave que muestra este ejemplo:
 * 1. `initialValue`: empieza directamente en `UserUiState.Loading`.
 * 2. `key1 = userId`: cada vez que cambia `userId`, la corrutina anterior se cancela
 *    y se lanza una nueva automáticamente (si pulsas rápido "Usuario 1" → "Usuario 2",
 *    el Logcat muestra cómo se cancela la petición 1).
 * 3. `value = ...`: publica el resultado en el `State` devuelto.
 *    (Si asignas el mismo valor, no dispara recomposición — conflation.)
 * 4. `awaitDispose { ... }`: opcional; permite liberar recursos (listeners, callbacks,
 *    etc.) cuando cambia la key o el composable sale de la composición.
 *
 * Equivalencia mental para clase:
 * ```kotlin
 * // produceState reemplaza el patrón típico:
 * var uiState by remember(userId) { mutableStateOf<UserUiState>(UserUiState.Loading) }
 * LaunchedEffect(userId) {
 *     uiState = loadUser(userId)
 * }
 * ```
 */
@Composable
fun ProduceStateUserDemo(
    modifier: Modifier = Modifier,
) {
    var selectedUserId by remember { mutableIntStateOf(1) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Carga de perfil con produceState",
            style = MaterialTheme.typography.titleLarge,
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        ) {
            listOf(1, 2, 3).forEach { id ->
                Button(
                    onClick = { selectedUserId = id },
                    enabled = selectedUserId != id,
                ) {
                    Text(text = if (id == 3) "User 3 (Error)" else "User $id")
                }
            }
        }

        UserProfileCard(userId = selectedUserId)
    }
}

@Composable
private fun UserProfileCard(
    userId: Int,
) {
    val uiState by produceState<UserUiState>(
        initialValue = UserUiState.Loading,
        key1 = userId,
    ) {
        // Nos aseguramos de volver a Loading si cambia userId
        value = UserUiState.Loading
        Log.i(TAG, "produceState → Cargando usuario #$userId...")

        try {
            val user = fetchUserFromNetwork(userId)
            value = UserUiState.Success(user)
            Log.i(TAG, "produceState → Usuario #$userId cargado: ${user.name}")
        } catch (ex: CancellationException) {
            Log.i(TAG, "produceState → Carga cancelada para usuario #$userId")
            throw ex
        } catch (ex: Exception) {
            value = UserUiState.Error(ex.message ?: "Error desconocido")
            Log.i(TAG, "produceState → Error cargando usuario #$userId: ${ex.message}")
        }

        // Opcional: si hubiéramos registrado un listener/callback externo,
        // aquí esperaríamos hasta salir de composición o cambiar de key para limpiarlo.
        awaitDispose {
            Log.i(TAG, "produceState → awaitDispose ejecutado para usuario #$userId")
        }
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            when (val state = uiState) {
                UserUiState.Loading -> {
                    CircularProgressIndicator()
                    Text(text = "Cargando usuario #$userId...")
                }

                is UserUiState.Success -> {
                    Text(
                        text = state.user.name,
                        style = MaterialTheme.typography.headlineSmall,
                    )
                    Text(
                        text = state.user.role,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }

                is UserUiState.Error -> {
                    Text(
                        text = state.message,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyLarge,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun ProduceStateUserDemoPreview() {
    PMDMComposeTheme(darkTheme = true) {
        Scaffold { innerPadding ->
            ProduceStateUserDemo(
                modifier = Modifier.padding(innerPadding),
            )
        }
    }
}
