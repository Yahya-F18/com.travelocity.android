package it3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicInteger;
import pt3.C60979c;
import pt3.EnumC60985i;
import st3.C69718i;
import st3.InterfaceC69711b;
import st3.InterfaceC69716g;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ConcatMapXMainObserver.java */
/* renamed from: it3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC35575a<T> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
    private static final long serialVersionUID = -3214213361171757852L;

    /* renamed from: d */
    public final C60979c f135933d = new C60979c();

    /* renamed from: e */
    public final int f135934e;

    /* renamed from: f */
    public final EnumC60985i f135935f;

    /* renamed from: g */
    public InterfaceC69716g<T> f135936g;

    /* renamed from: h */
    public InterfaceC83962c f135937h;

    /* renamed from: i */
    public volatile boolean f135938i;

    /* renamed from: j */
    public volatile boolean f135939j;

    public AbstractC35575a(int i14, EnumC60985i enumC60985i) {
        this.f135935f = enumC60985i;
        this.f135934e = i14;
    }

    /* renamed from: b */
    public abstract void mo106207b();

    /* renamed from: c */
    public abstract void mo106208c();

    /* renamed from: d */
    public abstract void mo106209d();

    @Override // xs3.InterfaceC83962c
    public final void dispose() {
        this.f135939j = true;
        this.f135937h.dispose();
        mo106207b();
        this.f135933d.m190438d();
        if (getAndIncrement() == 0) {
            this.f135936g.clear();
            mo106206a();
        }
    }

    @Override // xs3.InterfaceC83962c
    public final boolean isDisposed() {
        return this.f135939j;
    }

    @Override // ws3.InterfaceC80856x
    public final void onComplete() {
        this.f135938i = true;
        mo106208c();
    }

    @Override // ws3.InterfaceC80856x
    public final void onError(Throwable th4) {
        if (this.f135933d.m190437c(th4)) {
            if (this.f135935f == EnumC60985i.IMMEDIATE) {
                mo106207b();
            }
            this.f135938i = true;
            mo106208c();
        }
    }

    @Override // ws3.InterfaceC80856x
    public final void onNext(T t14) {
        if (t14 != null) {
            this.f135936g.offer(t14);
        }
        mo106208c();
    }

    @Override // ws3.InterfaceC80856x
    public final void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (EnumC5403c.m25111u(this.f135937h, interfaceC83962c)) {
            this.f135937h = interfaceC83962c;
            if (interfaceC83962c instanceof InterfaceC69711b) {
                InterfaceC69711b interfaceC69711b = (InterfaceC69711b) interfaceC83962c;
                int iMo25117b = interfaceC69711b.mo25117b(7);
                if (iMo25117b == 1) {
                    this.f135936g = interfaceC69711b;
                    this.f135938i = true;
                    mo106209d();
                    mo106208c();
                    return;
                }
                if (iMo25117b == 2) {
                    this.f135936g = interfaceC69711b;
                    mo106209d();
                    return;
                }
            }
            this.f135936g = new C69718i(this.f135934e);
            mo106209d();
        }
    }

    /* renamed from: a */
    public void mo106206a() {
    }
}
