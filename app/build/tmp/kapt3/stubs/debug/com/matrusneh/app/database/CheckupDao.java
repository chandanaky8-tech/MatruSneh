package com.matrusneh.app.database;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\fH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0019\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0015"}, d2 = {"Lcom/matrusneh/app/database/CheckupDao;", "", "delete", "", "checkup", "Lcom/matrusneh/app/model/Checkup;", "(Lcom/matrusneh/app/model/Checkup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCheckups", "Landroidx/lifecycle/LiveData;", "", "getCheckupsInRange", "start", "", "end", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNextCheckupDate", "now", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingCheckups", "insert", "update", "app_debug"})
@androidx.room.Dao
public abstract interface CheckupDao {
    
    @androidx.room.Insert
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull
    com.matrusneh.app.model.Checkup checkup, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull
    com.matrusneh.app.model.Checkup checkup, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull
    com.matrusneh.app.model.Checkup checkup, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM checkups ORDER BY scheduledDate ASC")
    @org.jetbrains.annotations.NotNull
    public abstract androidx.lifecycle.LiveData<java.util.List<com.matrusneh.app.model.Checkup>> getAllCheckups();
    
    @androidx.room.Query(value = "SELECT * FROM checkups WHERE isCompleted = 0 ORDER BY scheduledDate ASC")
    @org.jetbrains.annotations.NotNull
    public abstract androidx.lifecycle.LiveData<java.util.List<com.matrusneh.app.model.Checkup>> getPendingCheckups();
    
    @androidx.room.Query(value = "SELECT * FROM checkups WHERE scheduledDate BETWEEN :start AND :end")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getCheckupsInRange(long start, long end, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.matrusneh.app.model.Checkup>> $completion);
    
    @androidx.room.Query(value = "SELECT MIN(scheduledDate) FROM checkups WHERE isCompleted = 0 AND scheduledDate > :now")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getNextCheckupDate(long now, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
}