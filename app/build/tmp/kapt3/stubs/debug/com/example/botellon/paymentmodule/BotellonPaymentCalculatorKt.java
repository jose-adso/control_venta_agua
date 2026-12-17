package com.example.botellon.paymentmodule;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003\u00a8\u0006\t"}, d2 = {"calculateBreakdown", "Lcom/example/botellon/paymentmodule/TypeBreakdown;", "quantities", "Lcom/example/botellon/paymentmodule/BotellonQuantities;", "calculateProfit", "", "calculateRevenue", "calculateTotalBottles", "calculateTotalToPay", "app_debug"})
public final class BotellonPaymentCalculatorKt {
    
    /**
     * Revenue total: cantidad de dinero recibido por las ventas.
     */
    public static final int calculateRevenue(@org.jetbrains.annotations.NotNull()
    com.example.botellon.paymentmodule.BotellonQuantities quantities) {
        return 0;
    }
    
    /**
     * Total dinero que se debe pagar (lo que corresponde restar las ganancias $2.000).
     */
    public static final int calculateTotalToPay(@org.jetbrains.annotations.NotNull()
    com.example.botellon.paymentmodule.BotellonQuantities quantities) {
        return 0;
    }
    
    /**
     * Ganancias totales obtenidas (descontando $2.000 por botellón).
     */
    public static final int calculateProfit(@org.jetbrains.annotations.NotNull()
    com.example.botellon.paymentmodule.BotellonQuantities quantities) {
        return 0;
    }
    
    /**
     * Total de botellones vendidos (suma de ambas categorías).
     */
    public static final int calculateTotalBottles(@org.jetbrains.annotations.NotNull()
    com.example.botellon.paymentmodule.BotellonQuantities quantities) {
        return 0;
    }
    
    /**
     * Calcula el desglose detallado por cada tipo de botellón.
     */
    @org.jetbrains.annotations.NotNull()
    public static final com.example.botellon.paymentmodule.TypeBreakdown calculateBreakdown(@org.jetbrains.annotations.NotNull()
    com.example.botellon.paymentmodule.BotellonQuantities quantities) {
        return null;
    }
}