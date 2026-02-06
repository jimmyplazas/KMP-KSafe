package dev.alejo.ksafekmp.example

import androidx.lifecycle.ViewModel
import eu.anifantakis.lib.ksafe.KSafe
import eu.anifantakis.lib.ksafe.compose.mutableStateOf

class ExampleViewModel(
    private val kSafe: KSafe
) : ViewModel() {

    var counter by kSafe.mutableStateOf(0)
        private set

    var userCredentials by kSafe.mutableStateOf(UserCredentials())

    fun incrementCounter() {
        counter++
    }

    fun updateEmail(email: String) {
        userCredentials = userCredentials.copy(
            email = email
        )
    }

    fun updatePassword(password: String) {
        userCredentials = userCredentials.copy(
            password = password
        )
    }
}