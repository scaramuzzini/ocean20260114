package com.oceanbrasil.ocean202601

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.oceanbrasil.ocean202601.ui.theme.Ocean202601Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ocean202601Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Mário",
//                        modifier = Modifier.padding(innerPadding)
//                    )
                    FormularioSimples(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier.fillMaxHeight()
    ) {
        Text(
            color = Color.Red,
            text = "Olá $name!",
            modifier = modifier
        )
        Row() {
            BotaoQualquer(
                texto = "A",
                onClick = { Log.d("OCEAN@@@", "PRIMEIRO BOTAO") }
            )
            Column() {
                BotaoQualquer(
                    texto = "B",
                    onClick = {Log.d("OCEAN@@@", "SEGUNDO BOTAO") }
                )
                BotaoQualquer(
                    texto = "C",
                    onClick = { Log.d("OCEAN@@@", "TERCEIRO BOTAO")}
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Ocean202601Theme {
        Greeting("Android")
    }
}

@Composable
fun BotaoQualquer(texto: String, onClick: () -> Unit) {
    Button(onClick = { onClick() }) {
        Text(texto)
    }
}

@Composable
fun FormularioSimples(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var nomeCompleto by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = nomeCompleto,
            onValueChange = { nomeCompleto = it },
            label = { Text("Nome completo:") },
            modifier = Modifier.fillMaxWidth()
        )
        BotaoQualquer(
            texto = "Mostrar nome",
            onClick = {
                Log.d("OCEAN@@@", "O nome digitado é "+nomeCompleto)
                Toast.makeText(context, "Nome é: "+nomeCompleto, Toast.LENGTH_LONG).show()
                //Chamar outra activity....
                val intent = Intent(context,
                    ResultadoActivity::class.java).apply {
                        putExtra("NOME_DIGITADO", nomeCompleto)
                }
                context.startActivity(intent)
            }
        )
    }
}