package com.example.eduardo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Calculadora(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Calculadora(modifier: Modifier = Modifier) {
    // 1. Lógica (Tus variables de estado)
    var pantalla by remember { mutableStateOf("0") }
    var operacion by remember { mutableStateOf("") }
    var primerNumero by remember { mutableStateOf("") }
    var esNuevaOperacion by remember { mutableStateOf(false) }

    val agregarNumero = { valor: String ->
        if (esNuevaOperacion) {
            pantalla = valor
            esNuevaOperacion = false
        } else if (pantalla == "0") {
            pantalla = valor
        } else {
            pantalla += valor
        }
    }

    val clicOperacion = { op: String ->
        primerNumero = pantalla
        operacion = op
        esNuevaOperacion = true
    }

    val calcular = {
        val numero1 = primerNumero.toDoubleOrNull() ?: 0.0
        val numero2 = pantalla.toDoubleOrNull() ?: 0.0
        val resultado = when (operacion) {
            "+" -> numero1 + numero2
            "-" -> numero1 - numero2
            "x" -> numero1 * numero2
            "÷" -> if (numero2 != 0.0) numero1 / numero2 else 0.0
            else -> numero2
        }
        pantalla = if (resultado % 1 == 0.0) {
            resultado.toInt().toString()
        } else {
            resultado.toString()
        }
        esNuevaOperacion = true
    }

    val limpiar = {
        pantalla = "0"
        operacion = ""
        primerNumero = ""
        esNuevaOperacion = false
    }

    Column(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {
        Text(
            text = pantalla,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp),
            textAlign = TextAlign.End,
            fontSize = 48.sp,
            lineHeight = 50.sp,
            color = MaterialTheme.colorScheme.onSurface
        )

        @Composable
        fun BotonCalculadora(
            texto: String,
            colorFondo: Color,
            colorTexto: Color,
            alClic: () -> Unit
        ) {
            Button(
                onClick = alClic,
                modifier = Modifier
                    .weight(1f)
                    .padding(4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorFondo,
                    contentColor = colorTexto
                )
            ) {
                Text(text = texto, fontSize = 24.sp)
            }
        }


        Row(modifier = Modifier.fillMaxWidth()) {
            BotonCalculadora("7", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) { agregarNumero("7") }
            BotonCalculadora("8", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) { agregarNumero("8") }
            BotonCalculadora("9", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) { agregarNumero("9") }
            BotonCalculadora("÷", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer) { clicOperacion("÷") }
        }

        Row(modifier = Modifier.fillMaxWidth()) {
            BotonCalculadora("4", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) { agregarNumero("4") }
            BotonCalculadora("5", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) { agregarNumero("5") }
            BotonCalculadora("6", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) { agregarNumero("6") }
            BotonCalculadora("x", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer) { clicOperacion("x") }
        }

        Row(modifier = Modifier.fillMaxWidth()) {
            BotonCalculadora("1", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) { agregarNumero("1") }
            BotonCalculadora("2", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) { agregarNumero("2") }
            BotonCalculadora("3", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) { agregarNumero("3") }
            BotonCalculadora("-", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer) { clicOperacion("-") }
        }

        Row(modifier = Modifier.fillMaxWidth()) {
            BotonCalculadora("0", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer) { agregarNumero("0") }
            BotonCalculadora("C", MaterialTheme.colorScheme.tertiaryContainer, MaterialTheme.colorScheme.onTertiaryContainer) { limpiar() }
            BotonCalculadora("=", MaterialTheme.colorScheme.tertiaryContainer, MaterialTheme.colorScheme.onTertiaryContainer) { calcular() }
            BotonCalculadora("+", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer) { clicOperacion("+") }
        }
    }
}
