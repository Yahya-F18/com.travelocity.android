package p011a9;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import xv3.AbstractC84087k0;
import xv3.C84124t1;

/* compiled from: TaskExecutor.java */
/* renamed from: a9.b */
/* loaded from: classes12.dex */
public interface InterfaceC0345b {
    @NonNull
    /* renamed from: a */
    default AbstractC84087k0 mo952a() {
        return C84124t1.m264745a(mo955d());
    }

    /* renamed from: b */
    default void m953b(@NonNull Runnable runnable) {
        mo955d().execute(runnable);
    }

    @NonNull
    /* renamed from: c */
    Executor mo954c();

    @NonNull
    /* renamed from: d */
    InterfaceExecutorC0344a mo955d();
}
