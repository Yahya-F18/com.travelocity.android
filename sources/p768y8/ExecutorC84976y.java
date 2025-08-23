package p768y8;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* compiled from: SynchronousExecutor.java */
/* renamed from: y8.y */
/* loaded from: classes12.dex */
public class ExecutorC84976y implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        runnable.run();
    }
}
