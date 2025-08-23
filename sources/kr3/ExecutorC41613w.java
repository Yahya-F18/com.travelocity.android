package kr3;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* compiled from: MainThreadExecutor.java */
/* renamed from: kr3.w */
/* loaded from: classes11.dex */
public final class ExecutorC41613w implements Executor {

    /* renamed from: d */
    public final Handler f165427d = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f165427d.post(runnable);
    }
}
