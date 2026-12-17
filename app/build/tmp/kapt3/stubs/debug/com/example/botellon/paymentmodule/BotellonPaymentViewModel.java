package com.example.botellon.paymentmodule;

/**
 * ViewModel independiente para el módulo de control de pagos y ganancias.
 *  
 * Responsabilidades:
 * - Almacenar las cantidades de botellones vendidos en cada precio.
 * - Exponer estados observables para la UI (cantidades, totales, desglose).
 * - Centralizar la lógica de cálculo para que cualquier pantalla pueda consumirla.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020\u0005H\u0002J\b\u0010$\u001a\u00020\u0007H\u0002J\b\u0010%\u001a\u00020\u0007H\u0002J\b\u0010&\u001a\u00020\u0007H\u0002J\b\u0010\'\u001a\u00020\u0007H\u0002J\b\u0010(\u001a\u00020)H\u0002J\u000e\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0007J\u000e\u0010,\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u001d\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012R\u0011\u0010\u001f\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b \u0010\u0012R\u0011\u0010!\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0012\u00a8\u0006-"}, d2 = {"Lcom/example/botellon/paymentmodule/BotellonPaymentViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_breakdown", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/botellon/paymentmodule/TypeBreakdown;", "_count7000", "", "_count7500", "_profit", "_revenue", "_totalBottles", "_totalToPay", "breakdown", "getBreakdown", "()Lcom/example/botellon/paymentmodule/TypeBreakdown;", "count7000", "getCount7000", "()I", "count7000Flow", "Lkotlinx/coroutines/flow/StateFlow;", "getCount7000Flow", "()Lkotlinx/coroutines/flow/StateFlow;", "count7500", "getCount7500", "count7500Flow", "getCount7500Flow", "profit", "getProfit", "revenue", "getRevenue", "totalBottles", "getTotalBottles", "totalToPay", "getTotalToPay", "calculateBreakdown", "calculateProfit", "calculateRevenue", "calculateTotalBottles", "calculateTotalToPay", "recalculateAll", "", "setCount7000", "newValue", "setCount7500", "app_debug"})
public final class BotellonPaymentViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> _count7000 = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> _count7500 = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> count7000Flow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> count7500Flow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> _revenue = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> _totalToPay = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> _profit = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> _totalBottles = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.botellon.paymentmodule.TypeBreakdown> _breakdown = null;
    
    public BotellonPaymentViewModel() {
        super();
    }
    
    public final int getCount7000() {
        return 0;
    }
    
    public final int getCount7500() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getCount7000Flow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getCount7500Flow() {
        return null;
    }
    
    public final int getRevenue() {
        return 0;
    }
    
    public final int getTotalToPay() {
        return 0;
    }
    
    public final int getProfit() {
        return 0;
    }
    
    public final int getTotalBottles() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.botellon.paymentmodule.TypeBreakdown getBreakdown() {
        return null;
    }
    
    public final void setCount7000(int newValue) {
    }
    
    public final void setCount7500(int newValue) {
    }
    
    private final void recalculateAll() {
    }
    
    private final int calculateRevenue() {
        return 0;
    }
    
    private final int calculateTotalToPay() {
        return 0;
    }
    
    private final int calculateProfit() {
        return 0;
    }
    
    private final int calculateTotalBottles() {
        return 0;
    }
    
    private final com.example.botellon.paymentmodule.TypeBreakdown calculateBreakdown() {
        return null;
    }
}