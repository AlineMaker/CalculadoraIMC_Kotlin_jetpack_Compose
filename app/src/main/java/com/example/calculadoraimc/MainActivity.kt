package com.example.calculadoraimc

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadoraimc.ui.theme.CalculadoraIMCTheme
import org.intellij.lang.annotations.JdkConstants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraIMCTheme {
                Scaffold(modifier = Modifier.fillMaxSize()){ innerPadding ->
                    IMCScreen(modifier = Modifier.padding(innerPadding))


                   }

                }
            }
        }
    }


@Composable
fun IMCScreen( modifier: Modifier = Modifier) {
    var altura by remember {
        mutableStateOf(value = "")
    }
    Column(
        modifier = modifier
            .fillMaxWidth()
            //.height(300.dp)
            .height(160.dp)
            .background(Color(0xFFAFA655)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.bmi_lauch),
            contentDescription = "IMC",
            modifier = Modifier
                .size(80.dp)
                .padding(vertical = 16.dp)

        )
        Text(
            text = "Calculadora de IMC",
            fontSize = (24.sp),
            color = Color(255, 255, 255, 255)
        )

    }

    Column(modifier = Modifier.fillMaxWidth()
        .padding(horizontal = 32.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .offset(y = (165).dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(217, 202, 82, 255)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            OutlinedTextField(
                value = altura,
                onValueChange = {altura = it},
                label = {Text(
                    text = "Altura(cm)")}
            )
        }

    }

}
