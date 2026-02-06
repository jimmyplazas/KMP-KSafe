package dev.alejo.ksafekmp.example

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.alejo.ksafekmp.domain.AuthInfo
import dev.alejo.ksafekmp.domain.SessionStorage
import dev.alejo.ksafekmp.domain.User
import eu.anifantakis.lib.ksafe.KSafe
import eu.anifantakis.lib.ksafe.compose.mutableStateOf
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ExampleViewModel(
    private val sessionStorage: SessionStorage
) : ViewModel() {

    private var hasLoadedInitialData = false

    private val _state = MutableStateFlow(ExampleState())
    val state = _state
        .onStart {
            if (!hasLoadedInitialData) {
                observeSessionState()
                hasLoadedInitialData = true
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = ExampleState()
        )

    fun observeSessionState() {
        viewModelScope.launch {
            sessionStorage
                .observeAuthInfo()
                .collect { authInfo ->
                    _state.update {
                        it.copy(
                            email = authInfo?.user?.email ?: "",
                            fullName = authInfo?.user?.fullName ?: "",
                            isLoggedIn = authInfo != null
                        )
                    }
                }
        }
    }

    fun onLogout() {
        viewModelScope.launch {
            sessionStorage.set(null)
        }
    }

    fun onLogin() {
        viewModelScope.launch {
            val authInfo = AuthInfo(
                accessToken = "accessToken",
                refreshToken = "refreshToken",
                user = User(
                    email = "test@test.com",
                    fullName = "Test Name"
                )
            )
            sessionStorage
                .set(authInfo)
        }
    }
}