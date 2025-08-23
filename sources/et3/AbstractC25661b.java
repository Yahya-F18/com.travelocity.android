package et3;

import at3.EnumC5403c;
import st3.InterfaceC69711b;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* compiled from: BasicFuseableObserver.java */
/* renamed from: et3.b */
/* loaded from: classes11.dex */
public abstract class AbstractC25661b<T, R> implements InterfaceC80856x<T>, InterfaceC69711b<R> {

    /* renamed from: d */
    public final InterfaceC80856x<? super R> f92761d;

    /* renamed from: e */
    public InterfaceC83962c f92762e;

    /* renamed from: f */
    public InterfaceC69711b<T> f92763f;

    /* renamed from: g */
    public boolean f92764g;

    /* renamed from: h */
    public int f92765h;

    public AbstractC25661b(InterfaceC80856x<? super R> interfaceC80856x) {
        this.f92761d = interfaceC80856x;
    }

    /* renamed from: c */
    public boolean m76280c() {
        return true;
    }

    @Override // st3.InterfaceC69716g
    public void clear() {
        this.f92763f.clear();
    }

    /* renamed from: d */
    public final void m76281d(Throwable th4) {
        C86095a.m270326b(th4);
        this.f92762e.dispose();
        onError(th4);
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        this.f92762e.dispose();
    }

    /* renamed from: e */
    public final int m76282e(int i14) {
        InterfaceC69711b<T> interfaceC69711b = this.f92763f;
        if (interfaceC69711b == null || (i14 & 4) != 0) {
            return 0;
        }
        int iMo25117b = interfaceC69711b.mo25117b(i14);
        if (iMo25117b != 0) {
            this.f92765h = iMo25117b;
        }
        return iMo25117b;
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return this.f92762e.isDisposed();
    }

    @Override // st3.InterfaceC69716g
    public boolean isEmpty() {
        return this.f92763f.isEmpty();
    }

    @Override // st3.InterfaceC69716g
    public final boolean offer(R r14) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (this.f92764g) {
            return;
        }
        this.f92764g = true;
        this.f92761d.onComplete();
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        if (this.f92764g) {
            C74134a.m233755t(th4);
        } else {
            this.f92764g = true;
            this.f92761d.onError(th4);
        }
    }

    @Override // ws3.InterfaceC80856x
    public final void onSubscribe(InterfaceC83962c interfaceC83962c) {
        if (EnumC5403c.m25111u(this.f92762e, interfaceC83962c)) {
            this.f92762e = interfaceC83962c;
            if (interfaceC83962c instanceof InterfaceC69711b) {
                this.f92763f = (InterfaceC69711b) interfaceC83962c;
            }
            if (m76280c()) {
                this.f92761d.onSubscribe(this);
                m76279a();
            }
        }
    }

    /* renamed from: a */
    public void m76279a() {
    }
}
