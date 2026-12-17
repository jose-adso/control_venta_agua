package com.example.botellon.paymentmodule

/**
 * Cálculos actualizados:
 * - Solo se suman los ítems PENDIENTES para calcular el "Total a Pagar" (costo por entregar).
 * - Botellón $7.000 -> Costo a pagar por pendiente: $5.000
 * - Botellón $7.500 -> Costo a pagar por pendiente: $5.500
 * - Bolsas de Agua ($2.300) -> Costo a pagar por pendiente: $2.000
 */

data class BotellonQuantities(
    val pending7000: Int = 0,
    val pending7500: Int = 0,
    val pendingWater: Int = 0,
    val cashAmount: Int = 0,
    val transferAmount: Int = 0
)

fun calculateTotalToPay(q: BotellonQuantities): Int {
    return (q.pending7000 * 5000) + (q.pending7500 * 5500) + (q.pendingWater * 2000)
}

fun calculateTotalPendingItems(q: BotellonQuantities): Int {
    return q.pending7000 + q.pending7500 + q.pendingWater
}

data class TypeBreakdown(
    val pending7000: Int,
    val toPay7000: Int,
    val pending7500: Int,
    val toPay7500: Int,
    val pendingWater: Int,
    val toPayWater: Int
)

fun calculateBreakdown(q: BotellonQuantities): TypeBreakdown {
    return TypeBreakdown(
        pending7000 = q.pending7000,
        toPay7000 = q.pending7000 * 5000,
        pending7500 = q.pending7500,
        toPay7500 = q.pending7500 * 5500,
        pendingWater = q.pendingWater,
        toPayWater = q.pendingWater * 2000
    )
}
