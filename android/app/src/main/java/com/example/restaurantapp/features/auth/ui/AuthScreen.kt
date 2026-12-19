package com.example.restaurantapp.features.auth.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.restaurantapp.javaapi.util.Validators

@Composable
fun AuthScreen(isAdmin: Boolean, onSuccess: () -> Unit) {
    var mode by remember { mutableStateOf("login") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(if (isAdmin) "Staff login" else if (mode == "login") "Welcome back" else "Create account",
            style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(email, { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(password, { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth())
        error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            error = when {
                !Validators.email(email) -> "Enter a valid email."
                password.length < 6 -> "Password must be at least 6 characters."
                else -> null
            }
            if (error == null) onSuccess()
        }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text(if (mode == "login") "Log in" else "Register") }
        TextButton(onClick = { mode = if (mode == "login") "register" else "login" }) {
            Text(if (mode == "login") "New here? Register" else "Have an account? Log in")
        }
        TextButton(onClick = {}) { Text("Forgot password?") }
    }
}
