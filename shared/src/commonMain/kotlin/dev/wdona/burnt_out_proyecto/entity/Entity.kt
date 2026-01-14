package dev.wdona.burnt_out_proyecto.entity

import kotlinx.serialization.Serializable

@Serializable
data class RocketLaunch(
    val flightNumber: Int,
    val missionName: String,
    val launchDateUTC: String,
    val details: String?,
    val launchSuccess: Boolean?,
    val links: Links
)

@Serializable
data class Links(
    val patch: Patch?,
    val article: String?
)

@Serializable
data class Patch(
    val small: String?,
    val large: String?
)

@Serializable
data class Rocket(val rocketName: String, val rocketType: String);
