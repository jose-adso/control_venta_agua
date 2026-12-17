package com.example.botellon.paymentmodule

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun BotellonPaymentScreen(
    pending7000: Int = 0,
    pending7500: Int = 0,
    paid: Int = 0
) {
    TotalPaymentGraphicCard(
        pending7000 = pending7000,
        pending7500 = pending7500,
        paid = paid
    )
}

@Composable
fun TotalPaymentGraphicCard(
    pending7000: Int,
    pending7500: Int,
    paid: Int
) {
    val total5000 = pending7000 * 5000
    val total5500 = pending7500 * 5500
    val subtotalToPay = total5000 + total5500
    val discountConsignacion = paid * 2000
    val grandTotal = (subtotalToPay - discountConsignacion).coerceAtLeast(0)

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Gráfico - Total a Pagar",
                style = MaterialTheme.typography.h6,
                fontWeight = FontWeight.Bold
            )

            // Colors for segments
            val color5000 = MaterialTheme.colors.primary
            val color5500 = MaterialTheme.colors.secondary

            // Gráfico Visual de Distribución
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(24.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx())
                    if (subtotalToPay == 0) {
                        drawRoundRect(
                            color = Color.LightGray.copy(alpha = 0.4f),
                            cornerRadius = cornerRadius
                        )
                    } else {
                        val fraction5000 = total5000.toFloat() / subtotalToPay
                        val width5000 = size.width * fraction5000

                        // Fondo gris
                        drawRoundRect(
                            color = Color.LightGray.copy(alpha = 0.3f),
                            cornerRadius = cornerRadius
                        )

                        // Segmento $5.000
                        if (total5000 > 0) {
                            drawRoundRect(
                                color = color5000,
                                size = Size(if (total5500 > 0) width5000 else size.width, size.height),
                                cornerRadius = cornerRadius
                            )
                        }

                        // Segmento $5.500
                        if (total5500 > 0) {
                            drawRoundRect(
                                color = color5500,
                                topLeft = Offset(if (total5000 > 0) width5000 else 0f, 0f),
                                size = Size(if (total5000 > 0) size.width - width5000 else size.width, size.height),
                                cornerRadius = cornerRadius
                            )
                        }
                    }
                }
            }

            // Leyenda y Desglose Detallado
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(color5000, shape = CircleShape)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Pendientes $7.000 ($5.000 c/u): $pending7000 bot.",
                        style = MaterialTheme.typography.body2
                    )
                }
                Text(
                    text = "$$total5000",
                    style = MaterialTheme.typography.body2,
                    fontWeight = FontWeight.Bold
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(color5500, shape = CircleShape)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Pendientes $7.500 ($5.500 c/u): $pending7500 bot.",
                        style = MaterialTheme.typography.body2
                    )
                }
                Text(
                    text = "$$total5500",
                    style = MaterialTheme.typography.body2,
                    fontWeight = FontWeight.Bold
                )
            }

            if (paid > 0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Descuento por Consignación ($2.000 c/u): $paid bot.",
                        style = MaterialTheme.typography.body2,
                        color = MaterialTheme.colors.primaryVariant,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "-$$discountConsignacion",
                        style = MaterialTheme.typography.body2,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colors.primaryVariant
                    )
                }
            }

            Divider(modifier = Modifier.padding(vertical = 4.dp))

            // Total Final a Pagar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "TOTAL A PAGAR:",
                    style = MaterialTheme.typography.subtitle1,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$$grandTotal",
                    style = MaterialTheme.typography.h5,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colors.primary
                )
            }
        }
    }
}
