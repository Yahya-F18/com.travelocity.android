package in3;

import java.util.concurrent.Executor;

/* compiled from: FirebaseExecutors.java */
/* renamed from: in3.y */
/* loaded from: classes10.dex */
public class C35060y {

    /* compiled from: FirebaseExecutors.java */
    /* renamed from: in3.y$a */
    public enum a implements Executor {
        INSTANCE;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public static Executor m104727a() {
        return a.INSTANCE;
    }

    /* renamed from: b */
    public static Executor m104728b(Executor executor) {
        return new ExecutorC35061z(executor);
    }
}
