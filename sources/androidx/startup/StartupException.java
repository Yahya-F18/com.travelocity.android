package androidx.startup;

import androidx.annotation.NonNull;

/* loaded from: classes12.dex */
public final class StartupException extends RuntimeException {
    public StartupException(@NonNull String str) {
        super(str);
    }

    public StartupException(@NonNull Throwable th4) {
        super(th4);
    }
}
