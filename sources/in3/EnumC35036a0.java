package in3;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: UiExecutor.java */
/* renamed from: in3.a0 */
/* loaded from: classes10.dex */
public enum EnumC35036a0 implements Executor {
    INSTANCE;


    /* renamed from: e */
    @SuppressLint({"ThreadPoolCreation"})
    public static final Handler f133543e = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        f133543e.post(runnable);
    }
}
