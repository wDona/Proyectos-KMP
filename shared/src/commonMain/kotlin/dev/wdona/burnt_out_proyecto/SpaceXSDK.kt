package dev.wdona.burnt_out_proyecto

import dev.wdona.burnt_out_proyecto.cache.Database
import dev.wdona.burnt_out_proyecto.cache.DatabaseDriverFactory
import dev.wdona.burnt_out_proyecto.entity.RocketLaunch
import dev.wdona.burnt_out_proyecto.network.SpaceXApi

class SpaceXSDK(databaseDriverFactory: DatabaseDriverFactory, val api: SpaceXApi) {
    private val database = Database(databaseDriverFactory)

    @Throws(Exception::class)
    suspend fun getLaunches(forceReload: Boolean): List<RocketLaunch> {
        val cachedLaunches = database.getAllLaunches()
        return if (cachedLaunches.isNotEmpty() && !forceReload) {
            cachedLaunches
        } else {
            api.getAllLaunches().also {
                database.clearAndCreateLaunches(it)
            }
        }
    }
}