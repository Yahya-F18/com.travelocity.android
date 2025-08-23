package et3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: DisposableLambdaObserver.java */
/* renamed from: et3.n */
/* loaded from: classes11.dex */
public final class C25673n<T> implements InterfaceC80856x<T>, InterfaceC83962c {

    /* renamed from: d */
    public final InterfaceC80856x<? super T> f92783d;

    /* renamed from: e */
    public final InterfaceC88517g<? super InterfaceC83962c> f92784e;

    /* renamed from: f */
    public final InterfaceC88511a f92785f;

    /* renamed from: g */
    public InterfaceC83962c f92786g;

    public C25673n(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88517g<? super InterfaceC83962c> interfaceC88517g, InterfaceC88511a interfaceC88511a) {
        this.f92783d = interfaceC80856x;
        this.f92784e = interfaceC88517g;
        this.f92785f = interfaceC88511a;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        InterfaceC83962c interfaceC83962c = this.f92786g;
        EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
        if (interfaceC83962c != enumC5403c) {
            this.f92786g = enumC5403c;
            try {
                this.f92785f.run();
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                C74134a.m233755t(th4);
            }
            interfaceC83962c.dispose();
        }
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return this.f92786g.isDisposed();
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        InterfaceC83962c interfaceC83962c = this.f92786g;
        EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
        if (interfaceC83962c != enumC5403c) {
            this.f92786g = enumC5403c;
            this.f92783d.onComplete();
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        InterfaceC83962c interfaceC83962c = this.f92786g;
        EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
        if (interfaceC83962c == enumC5403c) {
            C74134a.m233755t(th4);
        } else {
            this.f92786g = enumC5403c;
            this.f92783d.onError(th4);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        this.f92783d.onNext(t14);
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        try {
            this.f92784e.accept(interfaceC83962c);
            if (EnumC5403c.m25111u(this.f92786g, interfaceC83962c)) {
                this.f92786g = interfaceC83962c;
                this.f92783d.onSubscribe(this);
            }
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            interfaceC83962c.dispose();
            this.f92786g = EnumC5403c.DISPOSED;
            EnumC5404d.m25115r(th4, this.f92783d);
        }
    }
}
