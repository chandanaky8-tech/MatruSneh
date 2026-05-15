package com.matrusneh.app.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/matrusneh/app/ui/DangerSignsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/matrusneh/app/databinding/ActivityDangerSignsBinding;", "checkedSigns", "", "", "dangerSigns", "", "Lcom/matrusneh/app/ui/DangerSignsActivity$DangerSign;", "buildDangerSignsList", "", "evaluateDangerSigns", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSupportNavigateUp", "", "DangerSign", "app_debug"})
public final class DangerSignsActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.matrusneh.app.databinding.ActivityDangerSignsBinding binding;
    @org.jetbrains.annotations.NotNull
    private final java.util.List<com.matrusneh.app.ui.DangerSignsActivity.DangerSign> dangerSigns = null;
    @org.jetbrains.annotations.NotNull
    private final java.util.Set<java.lang.Integer> checkedSigns = null;
    
    public DangerSignsActivity() {
        super();
    }
    
    @java.lang.Override
    protected void onCreate(@org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
    
    private final void buildDangerSignsList() {
    }
    
    private final void evaluateDangerSigns() {
    }
    
    @java.lang.Override
    public boolean onSupportNavigateUp() {
        return false;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2 = {"Lcom/matrusneh/app/ui/DangerSignsActivity$DangerSign;", "", "kannada", "", "english", "severity", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnglish", "()Ljava/lang/String;", "getKannada", "getSeverity", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class DangerSign {
        @org.jetbrains.annotations.NotNull
        private final java.lang.String kannada = null;
        @org.jetbrains.annotations.NotNull
        private final java.lang.String english = null;
        @org.jetbrains.annotations.NotNull
        private final java.lang.String severity = null;
        
        public DangerSign(@org.jetbrains.annotations.NotNull
        java.lang.String kannada, @org.jetbrains.annotations.NotNull
        java.lang.String english, @org.jetbrains.annotations.NotNull
        java.lang.String severity) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getKannada() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getEnglish() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getSeverity() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.matrusneh.app.ui.DangerSignsActivity.DangerSign copy(@org.jetbrains.annotations.NotNull
        java.lang.String kannada, @org.jetbrains.annotations.NotNull
        java.lang.String english, @org.jetbrains.annotations.NotNull
        java.lang.String severity) {
            return null;
        }
        
        @java.lang.Override
        public boolean equals(@org.jetbrains.annotations.Nullable
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override
        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return null;
        }
    }
}