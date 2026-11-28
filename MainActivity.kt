package com.ivasimon.luluz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Purple = Color(0xFF5422A8)
private val Pink = Color(0xFFFF4F9A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LuluzApp() }
    }
}

@Composable
fun LuluzApp() {
    var screen by remember { mutableStateOf("welcome") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }

    MaterialTheme(colorScheme = lightColorScheme(primary = Purple, secondary = Pink)) {
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color(0xFF241044), Color(0xFF5422A8), Color(0xFF8A2E8B)))
            ).padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("LULUZ", color = Color.White, fontSize = 42.sp, fontWeight = FontWeight.Black)
                Text("Connect. Share. Live.", color = Color.White.copy(alpha = .85f), fontSize = 16.sp)
                when (screen) {
                    "welcome" -> {
                        Text("Yon sèl kominote. Tout mond lan.", color = Color.White, fontSize = 18.sp)
                        Button(onClick = { screen = "signup" }, modifier = Modifier.fillMaxWidth()) { Text("Kreye kont") }
                        OutlinedButton(onClick = { screen = "login" }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)) { Text("Konekte") }
                    }
                    "signup", "login" -> {
                        if (screen == "signup") OutlinedTextField(name, { name = it }, label = { Text("Non ou") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(email, { email = it }, label = { Text("Imèl") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(password, { password = it }, label = { Text("Modpas") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
                        Button(onClick = { screen = "home" }, modifier = Modifier.fillMaxWidth()) { Text(if (screen == "signup") "Enskri" else "Konekte") }
                        TextButton(onClick = { screen = "welcome" }) { Text("Retounen", color = Color.White) }
                        Text("Demonstrasyon entèfas sèlman — koneksyon Supabase poko aktive.", color = Color.White, fontSize = 12.sp)
                    }
                    else -> {
                        Text("Byenveni sou LULUZ!", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        Text("Pwochen etap la se konekte kont ak baz done Supabase.", color = Color.White)
                        Button(onClick = { screen = "welcome" }) { Text("Dekonekte") }
                    }
                }
            }
        }
    }
}
