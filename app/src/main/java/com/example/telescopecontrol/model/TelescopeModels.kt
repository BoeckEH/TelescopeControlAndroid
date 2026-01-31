package com.example.telescopecontrol.model

data class TelescopeStatus(
    val azimuth: Double = 0.0,
    val altitude: Double = 0.0,
    val targetAz: Double = 0.0,
    val targetAlt: Double = 0.0,
    val azError: Double = 0.0,
    val altError: Double = 0.0,
    val azRate: Double = 0.0,
    val altRate: Double = 0.0,
    val isTracking: Boolean = false,
    val isMoving: Boolean = false,
    val currentTarget: String = "None",
    val isConnected: Boolean = false
)

data class SkyObject(
    val name: String,
    val displayName: String,
    val category: ObjectCategory
)

enum class ObjectCategory {
    PLANET,
    STAR,
    DEEP_SKY,
    SOLAR_SYSTEM
}

data class ApiResponse(
    val success: Boolean,
    val message: String? = null,
    val data: Map<String, Any>? = null
)

data class StatusResponse(
    val success: Boolean,
    val data: StatusData?
)

data class StatusData(
    val az_counts: Int?,
    val alt_counts: Int?,
    val az_deg: Double?,
    val alt_deg: Double?,
    val target_name: String?,
    val target_az_deg: Double?,
    val target_al_deg: Double?,
    val tracking: Boolean?,
    val moving: Boolean?,
    val az_error: Double?,
    val alt_error: Double?,
    val az_rate: Double?,
    val alt_rate: Double?
)

data class GotoRequest(
    val target: String
)

data class AdjustRequest(
    val direction: Int
)

data class TrackImmediatelyRequest(
    val enabled: Boolean
)

data class SettingsResponse(
    val track_immediately: Boolean?
)

val skyObjects = listOf(
    // Planets
    SkyObject("moon", "Moon", ObjectCategory.SOLAR_SYSTEM),
    SkyObject("sun", "Sun", ObjectCategory.SOLAR_SYSTEM),
    SkyObject("mercury", "Mercury", ObjectCategory.PLANET),
    SkyObject("venus", "Venus", ObjectCategory.PLANET),
    SkyObject("mars", "Mars", ObjectCategory.PLANET),
    SkyObject("jupiter", "Jupiter", ObjectCategory.PLANET),
    SkyObject("saturn", "Saturn", ObjectCategory.PLANET),
    SkyObject("uranus", "Uranus", ObjectCategory.PLANET),
    SkyObject("neptune", "Neptune", ObjectCategory.PLANET),

    // Bright Stars
    SkyObject("polaris", "Polaris", ObjectCategory.STAR),
    SkyObject("sirius", "Sirius", ObjectCategory.STAR),
    SkyObject("vega", "Vega", ObjectCategory.STAR),
    SkyObject("arcturus", "Arcturus", ObjectCategory.STAR),
    SkyObject("betelgeuse", "Betelgeuse", ObjectCategory.STAR),
    SkyObject("rigel", "Rigel", ObjectCategory.STAR),
    SkyObject("altair", "Altair", ObjectCategory.STAR),
    SkyObject("deneb", "Deneb", ObjectCategory.STAR),

    // Deep Sky Objects
    SkyObject("m31", "M31 Andromeda", ObjectCategory.DEEP_SKY),
    SkyObject("m42", "M42 Orion Nebula", ObjectCategory.DEEP_SKY),
    SkyObject("m45", "M45 Pleiades", ObjectCategory.DEEP_SKY),
    SkyObject("m13", "M13 Hercules Cluster", ObjectCategory.DEEP_SKY),
    SkyObject("m57", "M57 Ring Nebula", ObjectCategory.DEEP_SKY),
    SkyObject("m1", "M1 Crab Nebula", ObjectCategory.DEEP_SKY)
)
