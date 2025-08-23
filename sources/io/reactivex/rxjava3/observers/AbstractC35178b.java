package io.reactivex.rxjava3.observers;

import pt3.C60984h;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: DefaultObserver.java */
/* renamed from: io.reactivex.rxjava3.observers.b */
/* loaded from: classes11.dex */
public abstract class AbstractC35178b<T> implements InterfaceC80856x<T> {

    /* renamed from: d */
    public InterfaceC83962c f134191d;

    @Override // ws3.InterfaceC80856x
    public final void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (C60984h.m190452d(this.f134191d, interfaceC83962c, getClass())) {
            this.f134191d = interfaceC83962c;
            m105288a();
        }
    }

    /* renamed from: a */
    public void m105288a() {
    }
}
