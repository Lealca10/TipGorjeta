package com.senac.atividade1903

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.senac.atividade1903.ui.theme.Atividade1903Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Atividade1903Theme {
                val viewModel: TipViewModel = viewModel()
                TipScreen(viewModel)
            }
        }
    }
}

@Composable
fun TipScreen(viewModel: TipViewModel) {

    val bill = viewModel.billAmount
    val percent = viewModel.tipPercent

    val tip15 = viewModel.calculateTip(15f)
    val total15 = viewModel.calculateTotalWithPercent(15f)

    val tipCustom = viewModel.calculateTip(percent)
    val totalCustom = viewModel.calculateTotalWithPercent(percent)

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "Calculadora de Gorjeta",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = bill,
            onValueChange = {
                if (it.all { char -> char.isDigit() || char == '.' }) {
                    viewModel.updateBill(it)
                }
            },
            label = { Text("Valor da conta") },
            prefix = { Text("R$ ") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Gorjeta personalizada: ${percent.toInt()}%")

        Slider(
            value = percent,
            onValueChange = { viewModel.updatePercent(it) },
            valueRange = 0f..30f,
            colors = SliderDefaults.colors(
                thumbColor = MaterialTheme.colorScheme.primary,
                activeTrackColor = MaterialTheme.colorScheme.primary
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 🔥 HEADER (percentuais)
        Row(modifier = Modifier.fillMaxWidth()) {

            Spacer(modifier = Modifier.weight(1f)) // espaço do "Tip/Total"

            Text("15%", modifier = Modifier.weight(1f))
            Text("${percent.toInt()}%", modifier = Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 🔹 LINHA TIP
        Row(modifier = Modifier.fillMaxWidth()) {

            Text("Tip", modifier = Modifier.weight(1f))

            Card(modifier = Modifier.weight(1f).padding(4.dp)) {
                Text(
                    "R$ ${"%.2f".format(tip15)}",
                    modifier = Modifier.padding(8.dp)
                )
            }

            Card(modifier = Modifier.weight(1f).padding(4.dp)) {
                Text(
                    "R$ ${"%.2f".format(tipCustom)}",
                    modifier = Modifier.padding(8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 🔹 LINHA TOTAL
        Row(modifier = Modifier.fillMaxWidth()) {

            Text("Total", modifier = Modifier.weight(1f))

            Card(modifier = Modifier.weight(1f).padding(4.dp)) {
                Text(
                    "R$ ${"%.2f".format(total15)}",
                    modifier = Modifier.padding(8.dp)
                )
            }

            Card(modifier = Modifier.weight(1f).padding(4.dp)) {
                Text(
                    "R$ ${"%.2f".format(totalCustom)}",
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}