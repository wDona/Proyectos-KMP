package dev.wdona.burnt_out_proyecto

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import dev.wdona.burnt_out_proyecto.entity.RocketLaunch
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class RocketLaunchViewModel(private val sdk: SpaceXSDK) {
    private val _state = mutableStateOf(RocketLaunchScreenState())
    val state: State<RocketLaunchScreenState> = _state

    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    init {
        loadLaunches()
    }

    fun loadLaunches() {
        scope.launch {
            _state.value = _state.value.copy(isLoading = true, launches = emptyList())

            try {
                val launches = sdk.getLaunches(forceReload = true)
                _state.value = _state.value.copy(isLoading = false, launches = launches)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, launches = emptyList())
            }
        }
    }

    fun onClear() {
        scope.cancel()
    }
}

data class RocketLaunchScreenState(
    val isLoading: Boolean = false,
    val launches: List<RocketLaunch> = emptyList()
)
