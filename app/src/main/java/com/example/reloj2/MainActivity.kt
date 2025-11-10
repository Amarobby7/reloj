package com.example.reloj2
import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RelojVozApp()
        }
    }
}

@Composable
fun RelojVozApp() {
    val context = LocalContext.current
    var horaActual by remember { mutableStateOf("") }
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

    // Actualiza la hora cada segundo
    LaunchedEffect(Unit) {
        while (true) {
            val hora = SimpleDateFormat("hh:mm:ss a", Locale.getDefault()).format(Date())
            horaActual = hora
            kotlinx.coroutines.delay(1000)
        }
    }

    // Interfaz
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = horaActual,
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                // Detiene el audio anterior
                mediaPlayer?.release()

                // Obtiene la hora actual en formato 12h
                val calendar = Calendar.getInstance()
                val hora = calendar.get(Calendar.HOUR)
                val horaReal = if (hora == 0) 12 else hora
                val amPm = if (calendar.get(Calendar.AM_PM) == Calendar.AM) "am" else "pm"

                // Nombre del archivo según la hora
                val nombreArchivo = "hora_${horaReal}_${amPm}"
                val resId = context.resources.getIdentifier(nombreArchivo, "raw", context.packageName)

                if (resId != 0) {
                    mediaPlayer = MediaPlayer.create(context, resId)
                    mediaPlayer?.start()
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text(text = "Decir hora", fontSize = 20.sp)
        }
    }
}