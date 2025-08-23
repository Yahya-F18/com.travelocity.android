package pk3;

import java.util.concurrent.Executor;
import tk3.C72904a;

/* compiled from: SafeLoggingExecutor.java */
/* renamed from: pk3.n */
/* loaded from: classes10.dex */
public class ExecutorC60510n implements Executor {

    /* renamed from: d */
    public final Executor f240615d;

    /* compiled from: SafeLoggingExecutor.java */
    /* renamed from: pk3.n$a */
    public static class a implements Runnable {

        /* renamed from: d */
        public final Runnable f240616d;

        public a(Runnable runnable) {
            this.f240616d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f240616d.run();
            } catch (Exception e14) {
                C72904a.m229580c("Executor", "Background execution failure.", e14);
            }
        }
    }

    public ExecutorC60510n(Executor executor) {
        this.f240615d = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f240615d.execute(new a(runnable));
    }
}
