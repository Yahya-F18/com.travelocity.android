package p393l;

import androidx.annotation.NonNull;

/* compiled from: TaskExecutor.java */
/* renamed from: l.e */
/* loaded from: classes.dex */
public abstract class AbstractC42538e {
    /* renamed from: a */
    public abstract void mo133907a(@NonNull Runnable runnable);

    /* renamed from: b */
    public void m133912b(@NonNull Runnable runnable) {
        if (mo133908c()) {
            runnable.run();
        } else {
            mo133909d(runnable);
        }
    }

    /* renamed from: c */
    public abstract boolean mo133908c();

    /* renamed from: d */
    public abstract void mo133909d(@NonNull Runnable runnable);
}
