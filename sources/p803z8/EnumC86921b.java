package p803z8;

import java.util.concurrent.Executor;

/* compiled from: DirectExecutor.java */
/* renamed from: z8.b */
/* loaded from: classes12.dex */
public enum EnumC86921b implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "DirectExecutor";
    }
}
