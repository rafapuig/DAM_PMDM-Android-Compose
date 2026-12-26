package es.rafapuig.pmdm.compose.sensors.core.domain.repositories

import android.content.Context
import android.hardware.SensorManager
import es.rafapuig.pmdm.compose.sensors.core.domain.accelerometerFlow
import es.rafapuig.pmdm.compose.sensors.core.domain.gyroscopeFlow
import es.rafapuig.pmdm.compose.sensors.core.domain.lightFlow
import es.rafapuig.pmdm.compose.sensors.core.domain.model.AccelerometerData
import es.rafapuig.pmdm.compose.sensors.core.domain.model.GyroscopeData
import es.rafapuig.pmdm.compose.sensors.core.domain.model.LightData
import kotlinx.coroutines.flow.Flow

class SensorsRepositoryImpl(
    applicationContext: Context
) : SensorsRepository {

    val sensorManager = applicationContext
        .getSystemService(Context.SENSOR_SERVICE) as SensorManager

    override val accelerometerFlow: Flow<AccelerometerData>
        get() = sensorManager.accelerometerFlow()

    override val gyroscopeFlow: Flow<GyroscopeData>
        get() = sensorManager.gyroscopeFlow()

    override val lightFlow: Flow<LightData>
        get() = sensorManager.lightFlow()

}