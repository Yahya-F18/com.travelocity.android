package et3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60993q;
import st3.InterfaceC69711b;
import st3.InterfaceC69716g;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: InnerQueuedObserver.java */
/* renamed from: et3.q */
/* loaded from: classes11.dex */
public final class C25676q<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC83962c {
    private static final long serialVersionUID = -5417183359794346637L;

    /* renamed from: d */
    public final InterfaceC25677r<T> f92794d;

    /* renamed from: e */
    public final int f92795e;

    /* renamed from: f */
    public InterfaceC69716g<T> f92796f;

    /* renamed from: g */
    public volatile boolean f92797g;

    /* renamed from: h */
    public int f92798h;

    public C25676q(InterfaceC25677r<T> interfaceC25677r, int i14) {
        this.f92794d = interfaceC25677r;
        this.f92795e = i14;
    }

    /* renamed from: a */
    public boolean m76289a() {
        return this.f92797g;
    }

    /* renamed from: b */
    public InterfaceC69716g<T> m76290b() {
        return this.f92796f;
    }

    /* renamed from: c */
    public void m76291c() {
        this.f92797g = true;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        EnumC5403c.m25104a(this);
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return EnumC5403c.m25105b(get());
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        this.f92794d.mo76293b(this);
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        this.f92794d.mo76292a(this, th4);
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        if (this.f92798h == 0) {
            this.f92794d.mo76295d(this, t14);
        } else {
            this.f92794d.mo76294c();
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (EnumC5403c.m25109s(this, interfaceC83962c)) {
            if (interfaceC83962c instanceof InterfaceC69711b) {
                InterfaceC69711b interfaceC69711b = (InterfaceC69711b) interfaceC83962c;
                int iMo25117b = interfaceC69711b.mo25117b(3);
                if (iMo25117b == 1) {
                    this.f92798h = iMo25117b;
                    this.f92796f = interfaceC69711b;
                    this.f92797g = true;
                    this.f92794d.mo76293b(this);
                    return;
                }
                if (iMo25117b == 2) {
                    this.f92798h = iMo25117b;
                    this.f92796f = interfaceC69711b;
                    return;
                }
            }
            this.f92796f = C60993q.m190487b(-this.f92795e);
        }
    }
}
