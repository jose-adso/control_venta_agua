package com.example.botellon;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\'J\u0018\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0010J&\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0016\u00a8\u0006\u0017"}, d2 = {"Lcom/example/botellon/BotellonDao;", "", "cleanOldRecords", "", "fifteenDaysAgo", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllRecords", "", "Lcom/example/botellon/BotellonRecord;", "getTodayRecord", "todayDate", "insertRecord", "record", "(Lcom/example/botellon/BotellonRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertTodayRecord", "sold", "", "paid", "pending", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface BotellonDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertRecord(@org.jetbrains.annotations.NotNull()
    com.example.botellon.BotellonRecord record, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM botellon_table ORDER BY date DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract java.util.List<com.example.botellon.BotellonRecord> getAllRecords();
    
    @androidx.room.Query(value = "DELETE FROM botellon_table")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object resetData(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM botellon_table WHERE date = :todayDate")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTodayRecord(@org.jetbrains.annotations.NotNull()
    java.lang.String todayDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.botellon.BotellonRecord> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object upsertTodayRecord(int sold, int paid, int pending, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM botellon_table WHERE date < :fifteenDaysAgo")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object cleanOldRecords(@org.jetbrains.annotations.NotNull()
    java.lang.String fifteenDaysAgo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
        
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object upsertTodayRecord(@org.jetbrains.annotations.NotNull()
        com.example.botellon.BotellonDao $this, int sold, int paid, int pending, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
            return null;
        }
    }
}