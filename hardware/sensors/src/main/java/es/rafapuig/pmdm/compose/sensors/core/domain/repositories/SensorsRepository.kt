package es.rafapuig.pmdm.compose.sensors.core.domain.repositories

import es.rafapuig.pmdm.compose.sensors.core.domain.model.AccelerometerData
import es.rafapuig.pmdm.compose.sensors.core.domain.model.GyroscopeData
import es.rafapuig.pmdm.compose.sensors.core.domain.model.LightData
import kotlinx.coroutines.flow.Flow

interface SensorsRepository {

    val accelerometerFlow: Flow<AccelerometerData>

    val gyroscopeFlow: Flow<GyroscopeData>

    val lightFlow: Flow<LightData>
}