package pk3;

import android.annotation.SuppressLint;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: ExecutionModule.java */
/* renamed from: pk3.j */
/* loaded from: classes10.dex */
public abstract class AbstractC60506j {
    @SuppressLint({"ThreadPoolCreation"})
    /* renamed from: a */
    public static Executor m189044a() {
        return new ExecutorC60510n(Executors.newSingleThreadExecutor());
    }
}
