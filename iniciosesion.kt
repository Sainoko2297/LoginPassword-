package mx.ipn.upiicsa.dentiagenda.ui.theme.views

import android.util.Base64
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import mx.ipn.upiicsa.dentiagenda.R
import java.nio.charset.StandardCharsets
import java.security.MessageDigest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DentiAgendaLoginScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFC7E3FA))
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        Spacer(Modifier.height(40.dp))

        Text(
            text = "DentiAgenda",
            fontSize = 34.sp,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(24.dp))

        Text(
            text = "Bienvenido a DentiAgenda, una aplicación para agendar citas con tu dentista.",
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(Modifier.height(32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo electrónico") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
        )

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = {
                if (email.isBlank() || password.isBlank()) return@Button

                val passwordHashed = base64(sha512(password))

                val passwordCorrecta =
                    "N2ZjZjRiYTM5MWM0ODc4NGVkZGU1OTk4ODlkNmUzZjFlNDdhMjdkYjM2ZWNjMDUwY2M5MmYyNTliZmFjMzhhZmFkMmM2OGExYWU4MDRkNzcwNzVlOGZiNzIyNTAzZjNlY2EyYjJjMTAwNmVlNmY2YzdiNzYyOGNiNDVmZmZkMWQ="

                if (email == "admin" && passwordHashed == passwordCorrecta) {
                    navController.navigate("seleccervicio")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            Text("Iniciar sesión", fontSize = 18.sp)
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = { /* TODO: Google Login */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_google),
                    contentDescription = "Google",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(12.dp))
                Text("Continuar con Google", color = Color.Black, fontSize = 18.sp)
            }
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { /* TODO: Apple Login */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_apple),
                    contentDescription = "Apple",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(Modifier.width(12.dp))
                Text("Continuar con Apple", color = Color.Black, fontSize = 18.sp)
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            text = "¿Has olvidado tu contraseña?",
            color = Color(0xFF3F51B5),
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )
    }
}

/* ---------- FUNCIONES DE SEGURIDAD ---------- */

fun sha512(cadena: String): String {
    val bytes = cadena.toByteArray(Charsets.UTF_8)
    val md = MessageDigest.getInstance("SHA-512")
    val digest = md.digest(bytes)
    return digest.joinToString("") { "%02x".format(it) }
}

fun base64(texto: String): String {
    return Base64.encodeToString(
        texto.toByteArray(StandardCharsets.UTF_8),
        Base64.NO_WRAP
    )
}

/* ---------- PREVIEW ---------- */

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DentiAgendaLoginPreview() {
    val navController = rememberNavController()
    MaterialTheme {
        DentiAgendaLoginScreen(navController = navController)
    }
}
