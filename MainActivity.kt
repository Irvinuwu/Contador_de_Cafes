package com.example.contadorcafe
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contadorcafe.ui.theme.ContadorCafeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContadorCafeTheme(){
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                ContadorCafe()
            }
        }
        }
    }
}

@Composable
fun ContadorCafe() {

    var contador = remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Contador de Café",
            fontSize = 35.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "${contador.value}",
            style = MaterialTheme.typography.bodyLarge,
            fontSize = 100.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { contador.value++ },colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF22730E),
                contentColor = Color.White
            )
        ) {
            Text("Añadir una taza")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { contador.value = 0 },colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF22730E),
                contentColor = Color.White
            )
        ) {
            Text("Reiniciar")
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (contador.value >= 10) {
            Text(
                text = "Demasiada Cafeína",
                color = Color.Red,
                fontSize = 30.sp
            )

        }
    }
}

@Preview()
@Composable
fun PreviewComponent(){
    ContadorCafeTheme{
        ContadorCafe()
    }
}