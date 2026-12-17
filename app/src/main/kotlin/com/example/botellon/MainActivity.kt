package com.example.botellon

import android.app.Activity
import android.app.Application
import android.app.KeyguardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.botellon.paymentmodule.BotellonPaymentScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    BotellonApp()
                }
            }
        }
    }
}

// Helper para solicitar la contraseña/PIN/patrón del teléfono usando KeyguardManager
@Suppress("DEPRECATION")
fun authenticateWithDevicePassword(
    context: Context,
    launcher: ActivityResultLauncher<Intent>,
    onShowFallbackDialog: () -> Unit
) {
    val keyguardManager = context.getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager

    if (!keyguardManager.isKeyguardSecure) {
        onShowFallbackDialog()
        return
    }

    val intent = keyguardManager.createConfirmDeviceCredentialIntent(
        "Confirmar contraseña del teléfono",
        "Ingrese la contraseña, PIN o patrón de su teléfono para reiniciar el conteo."
    )
    if (intent != null) {
        launcher.launch(intent)
    } else {
        onShowFallbackDialog()
    }
}

// Data class for UI row
data class RecordUi(
    val date: String,
    val sold: Int,
    val paid: Int,
    val pending: Int,
    val pending7500: Int
)

@Composable
fun RecordRow(record: RecordUi, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(vertical = 4.dp)
            .fillMaxWidth(),
        elevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Fecha: ${record.date}",
                style = MaterialTheme.typography.subtitle1,
                fontWeight = FontWeight.Bold
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Vendidos: ${record.sold}", style = MaterialTheme.typography.body2)
                    Text("Pagados: ${record.paid}", style = MaterialTheme.typography.body2)
                }
                Column {
                    Text("Pend. $7.000: ${record.pending}", style = MaterialTheme.typography.body2)
                    Text("Pend. $7.500: ${record.pending7500}", style = MaterialTheme.typography.body2)
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    viewModel: BotellonViewModel,
    onReset: () -> Unit,
    onExport: (csv: String) -> Unit
) {
    val records by viewModel.records.observeAsState(emptyList())
    val todaySummary by viewModel.todaySummary.observeAsState(BotellonViewModel.TodaySummary(0, 0, 0, 0))
    val scrollState = rememberScrollState()

    val context = LocalContext.current
    var showFallbackDialog by remember { mutableStateOf(false) }

    // Launcher para recibir el resultado de la pantalla de bloqueo del teléfono
    val authLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            onReset()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        // Encabezado
        Text(
            text = "Ventas y Control de Botellones",
            style = MaterialTheme.typography.h5,
            fontWeight = FontWeight.Bold
        )

        // Resumen de Hoy y Botones de Registro Rápido
        Card(modifier = Modifier.fillMaxWidth(), elevation = 4.dp) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Resumen de hoy", style = MaterialTheme.typography.h6, fontWeight = FontWeight.Bold)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Vendidos: ${todaySummary.sold}", style = MaterialTheme.typography.subtitle1)
                        Text("Pagados: ${todaySummary.paid}", style = MaterialTheme.typography.subtitle1)
                    }
                    Column {
                        Text("Pend. $7.000: ${todaySummary.pending}", style = MaterialTheme.typography.subtitle1)
                        Text("Pend. $7.500: ${todaySummary.pending7500}", style = MaterialTheme.typography.subtitle1)
                    }
                }

                Divider()

                Text("Registrar Rápido:", style = MaterialTheme.typography.subtitle2, fontWeight = FontWeight.Bold)

                // Fila 1 de Botones Solicitados: Pagos Efectivo / Consignación
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Botón para agregar pagos en efectivo (Suma a PENDIENTES 7.000)
                    Button(
                        onClick = {
                            viewModel.incrementToday(sold = 1, paid = 0, pending = 1, pending7500 = 0)
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(backgroundColor = MaterialTheme.colors.secondary)
                    ) {
                        Text("+ Pago Efectivo ($7k)", fontSize = 11.sp)
                    }

                    // Botón para agregar pagos en consignación (Suma a PAGADOS)
                    Button(
                        onClick = {
                            viewModel.incrementToday(sold = 1, paid = 1, pending = 0, pending7500 = 0)
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(backgroundColor = MaterialTheme.colors.primaryVariant)
                    ) {
                        Text("+ Pago Consignación", fontSize = 10.sp)
                    }
                }

                // Fila 2 de Botones: Botellón 7500 / Sumar 1 vendido
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Botón para agregar botellones de 7500 (Suma a PENDIENTES 7.500)
                    Button(
                        onClick = {
                            viewModel.incrementToday(sold = 1, paid = 0, pending = 0, pending7500 = 1)
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(backgroundColor = MaterialTheme.colors.primary)
                    ) {
                        Text("+ Botellón $7.500", fontSize = 11.sp)
                    }

                    // Botón sumar 1 vendido general
                    OutlinedButton(
                        onClick = { viewModel.incrementToday(sold = 1, paid = 0, pending = 0, pending7500 = 0) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("+ 1 Vendido General", fontSize = 11.sp)
                    }
                }
            }
        }

        // Gráfico - Total a Pagar (Sumando todos los de $5.000 y $5.500 con descuento por consignación)
        BotellonPaymentScreen(
            pending7000 = todaySummary.pending,
            pending7500 = todaySummary.pending7500,
            paid = todaySummary.paid
        )

        // Historial de Registros
        Card(modifier = Modifier.fillMaxWidth(), elevation = 4.dp) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Historial de Registros", style = MaterialTheme.typography.h6, fontWeight = FontWeight.Bold)
                if (records.isEmpty()) {
                    Text(
                        text = "No hay registros aún. ¡Vende tu primer botellón!",
                        modifier = Modifier.padding(vertical = 8.dp),
                        style = MaterialTheme.typography.body1
                    )
                } else {
                    records.forEach { record ->
                        RecordRow(
                            RecordUi(
                                date = record.date,
                                sold = record.sold,
                                paid = record.paid,
                                pending = record.pending,
                                pending7500 = record.pending7500
                            ),
                            onDelete = {}
                        )
                    }
                }
            }
        }

        // Action buttons at bottom
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Botón Reiniciar Conteo protegido por la contraseña del teléfono
            Button(
                onClick = {
                    authenticateWithDevicePassword(
                        context = context,
                        launcher = authLauncher,
                        onShowFallbackDialog = { showFallbackDialog = true }
                    )
                },
                colors = ButtonDefaults.buttonColors(backgroundColor = MaterialTheme.colors.error)
            ) {
                Text("Reiniciar conteo", color = MaterialTheme.colors.onError)
            }
            Button(
                onClick = {
                    val csv = viewModel.exportData()
                    onExport(csv)
                }
            ) {
                Text("Exportar datos")
            }
        }
    }

    // Diálogo de confirmación (si el celular no tiene contraseña/PIN configurado)
    if (showFallbackDialog) {
        AlertDialog(
            onDismissRequest = { showFallbackDialog = false },
            title = { Text("Confirmar reinicio") },
            text = { Text("¿Está seguro de que desea reiniciar todo el conteo? Esta acción no se puede deshacer.") },
            confirmButton = {
                Button(
                    onClick = {
                        showFallbackDialog = false
                        onReset()
                    },
                    colors = ButtonDefaults.buttonColors(backgroundColor = MaterialTheme.colors.error)
                ) {
                    Text("Sí, reiniciar", color = MaterialTheme.colors.onError)
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { showFallbackDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
fun BotellonApp() {
    val context = LocalContext.current
    val application = context.applicationContext as Application
    val viewModel: BotellonViewModel = viewModel(
        factory = BotellonViewModelFactory(application)
    )

    var csvString by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        MainScreen(
            viewModel = viewModel,
            onReset = { viewModel.resetAllData() },
            onExport = { csvString = it }
        )

        if (csvString.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text("Datos exportados (CSV):", style = MaterialTheme.typography.body1)
            OutlinedTextField(
                value = csvString,
                onValueChange = {},
                readOnly = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .padding(16.dp),
                label = { Text("CSV") }
            )
        }
    }
}

// Simple ViewModel factory
class BotellonViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BotellonViewModel::class.java)) {
            return BotellonViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
