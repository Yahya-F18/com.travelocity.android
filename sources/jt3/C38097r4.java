package jt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObserverResourceWrapper.java */
/* renamed from: jt3.r4 */
/* loaded from: classes11.dex */
public final class C38097r4<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC83962c {
    private static final long serialVersionUID = -8612022020200669122L;

    /* renamed from: d */
    public final InterfaceC80856x<? super T> f147140d;

    /* renamed from: e */
    public final AtomicReference<InterfaceC83962c> f147141e = new AtomicReference<>();

    public C38097r4(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f147140d = interfaceC80856x;
    }

    /* renamed from: a */
    public void m114168a(InterfaceC83962c interfaceC83962c) {
        EnumC5403c.m25108r(this, interfaceC83962c);
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        EnumC5403c.m25104a(this.f147141e);
        EnumC5403c.m25104a(this);
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return this.f147141e.get() == EnumC5403c.DISPOSED;
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        dispose();
        this.f147140d.onComplete();
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        dispose();
        this.f147140d.onError(th4);
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        this.f147140d.onNext(t14);
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (EnumC5403c.m25109s(this.f147141e, interfaceC83962c)) {
            this.f147140d.onSubscribe(this);
        }
    }
}
