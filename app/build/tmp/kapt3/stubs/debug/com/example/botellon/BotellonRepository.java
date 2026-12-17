package com.example.botellon;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u000e\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010J&\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/example/botellon/BotellonRepository;", "", "database", "Lcom/example/botellon/BotellonDatabase;", "(Lcom/example/botellon/BotellonDatabase;)V", "dao", "Lcom/example/botellon/BotellonDao;", "getDao", "()Lcom/example/botellon/BotellonDao;", "exportData", "", "getAllRecords", "", "Lcom/example/botellon/BotellonRecord;", "resetData", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertToday", "sold", "", "paid", "pending", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class BotellonRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.botellon.BotellonDatabase database = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.botellon.BotellonDao dao = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.botellon.BotellonRepository.Companion Companion = null;
    
    public BotellonRepository(@org.jetbrains.annotations.NotNull()
    com.example.botellon.BotellonDatabase database) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.botellon.BotellonDao getDao() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object upsertToday(int sold, int paid, int pending, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.botellon.BotellonRecord> getAllRecords() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object resetData(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String exportData() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/example/botellon/BotellonRepository$Companion;", "", "()V", "getInstance", "Lcom/example/botellon/BotellonRepository;", "context", "Landroid/content/Context;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.botellon.BotellonRepository getInstance(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return null;
        }
    }
}