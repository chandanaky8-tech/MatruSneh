package com.matrusneh.app.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/matrusneh/app/ui/KickCounterActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "DEBOUNCE_MS", "", "binding", "Lcom/matrusneh/app/databinding/ActivityKickCounterBinding;", "db", "Lcom/matrusneh/app/database/AppDatabase;", "lastKickTimestamp", "loadKickData", "", "loadWeeklyTable", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSupportNavigateUp", "", "recordKick", "timestamp", "setupKickButton", "app_debug"})
public final class KickCounterActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.matrusneh.app.databinding.ActivityKickCounterBinding binding;
    private com.matrusneh.app.database.AppDatabase db;
    private long lastKickTimestamp = 0L;
    private final long DEBOUNCE_MS = 1000L;
    
    public KickCounterActivity() {
        super();
    }
    
    @java.lang.Override
    protected void onCreate(@org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupKickButton() {
    }
    
    private final void recordKick(long timestamp) {
    }
    
    private final void loadKickData() {
    }
    
    private final void loadWeeklyTable() {
    }
    
    @java.lang.Override
    public boolean onSupportNavigateUp() {
        return false;
    }
}