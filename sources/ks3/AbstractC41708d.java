package ks3;

import java.util.concurrent.atomic.AtomicReference;
import os3.C58328b;

/* compiled from: ReferenceDisposable.java */
/* renamed from: ks3.d */
/* loaded from: classes11.dex */
public abstract class AbstractC41708d<T> extends AtomicReference<T> implements InterfaceC41706b {
    private static final long serialVersionUID = 6537757548749041217L;

    public AbstractC41708d(T t14) {
        super(C58328b.m182548c(t14, "value is null"));
    }

    /* renamed from: a */
    public abstract void mo131454a(T t14);

    @Override // ks3.InterfaceC41706b
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        mo131454a(andSet);
    }

    @Override // ks3.InterfaceC41706b
    public final boolean isDisposed() {
        return get() == null;
    }
}
