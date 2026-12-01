package com.dannytv.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.dannytv.app.core.Config
import com.dannytv.app.core.Mode
import com.dannytv.app.core.Prefs
import com.dannytv.app.ui.components.NeonFilledButton
import com.dannytv.app.ui.components.NeonLogo
import com.dannytv.app.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(prefs: Prefs) {
    val scope = rememberCoroutineScope()
    var mode by remember { mutableStateOf(Mode.M3U) }
    var m3u by remember { mutableStateOf("") }
    var base by remember { mutableStateOf("") }
    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        NeonLogo()
        Spacer(Modifier.height(10.dp))
        Text("Conecta tu lista", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
        Spacer(Modifier.height(20.dp))

        Row {
            FilterChip(mode == Mode.M3U, { mode = Mode.M3U }, { Text("M3U") })
            Spacer(Modifier.width(8.dp))
            FilterChip(mode == Mode.XTREAM, { mode = Mode.XTREAM }, { Text("Xtream") })
        }
        Spacer(Modifier.height(16.dp))

        if (mode == Mode.M3U) {
            Field("URL de la lista M3U", m3u, { m3u = it })
        } else {
            Field("Host (http://servidor:puerto)", base, { base = it })
            Field("Usuario", user, { user = it })
            Field("Contraseña", pass, { pass = it }, password = true)
        }

        Spacer(Modifier.height(24.dp))
        NeonFilledButton("Entrar") {
            scope.launch { prefs.save(Config(mode, m3u, base, user, pass)) }
        }
    }
}

@Composable
private fun Field(label: String, value: String, onValue: (String) -> Unit, password: Boolean = false) {
    Column(Modifier.padding(bottom = 12.dp)) {
        Text(label, color = TextMuted, style = MaterialTheme.typography.labelSmall)
        Spacer(Modifier.height(5.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValue,
            singleLine = true,
            visualTransformation = if (password) PasswordVisualTransformation() else VisualTransformation.None,
            keyboardOptions = KeyboardOptions(keyboardType = if (password) KeyboardType.Password else KeyboardType.Uri),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Primary,
                unfocusedBorderColor = SurfaceHigh,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                cursorColor = Primary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
        )
    }
}
