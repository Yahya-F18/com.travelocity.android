package mt3;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import xs3.InterfaceC83962c;

/* compiled from: DisposeOnCancel.java */
/* renamed from: mt3.c */
/* loaded from: classes11.dex */
public final class FutureC53189c implements Future<Object> {

    /* renamed from: d */
    public final InterfaceC83962c f213288d;

    public FutureC53189c(InterfaceC83962c interfaceC83962c) {
        this.f213288d = interfaceC83962c;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z14) {
        this.f213288d.dispose();
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j14, TimeUnit timeUnit) {
        return null;
    }
}
