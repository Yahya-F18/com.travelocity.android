package io.reactivex.rxjava3.observers;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60984h;
import ws3.InterfaceC80832a0;
import xs3.InterfaceC83962c;

/* compiled from: DisposableSingleObserver.java */
/* renamed from: io.reactivex.rxjava3.observers.d */
/* loaded from: classes11.dex */
public abstract class AbstractC35180d<T> implements InterfaceC80832a0<T>, InterfaceC83962c {
    final AtomicReference<InterfaceC83962c> upstream = new AtomicReference<>();

    @Override // xs3.InterfaceC83962c
    public final void dispose() {
        EnumC5403c.m25104a(this.upstream);
    }

    @Override // xs3.InterfaceC83962c
    public final boolean isDisposed() {
        return this.upstream.get() == EnumC5403c.DISPOSED;
    }

    @Override // ws3.InterfaceC80832a0
    public final void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (C60984h.m190451c(this.upstream, interfaceC83962c, getClass())) {
            onStart();
        }
    }

    public void onStart() {
    }
}
