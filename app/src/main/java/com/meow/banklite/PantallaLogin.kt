package com.meow.banklite

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

fun registrar(
    usuario: String,
    password: String,
    almacen: Almacen,
    validador: ValidadorContrasena
): String {
    if (!validador.esValida(password)) return "Contraseña no válida"
    almacen.guardarUsuario(usuario, password)
    return "Usuario registrado"
}

fun iniciarSesion(
    usuario: String,
    password: String,
    almacen: Almacen,
    validador: ValidadorContrasena
): String {
    if (!validador.esValida(password)) return "Contraseña no válida"
    if (!almacen.usuarioValido(usuario, password)) return "Datos incorrectos"
    almacen.guardarSesion(usuario)
    return "Sesión iniciada como $usuario. Saldo: ${almacen.leerSaldo()}"
}

@Composable
fun PantallaLogin() {
    val context = LocalContext.current
    val almacen = remember { Almacen(context) }
    val validador = remember { ValidadorContrasena() }

    var usuario by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("BankLite", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = usuario,
            onValueChange = { usuario = it },
            label = { Text("Usuario") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                mensaje = registrar(usuario, password, almacen, validador)
            }) {
                Text("Registrar")
            }
            Button(onClick = {
                mensaje = iniciarSesion(usuario, password, almacen, validador)
            }) {
                Text("Entrar")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(mensaje)
    }
}