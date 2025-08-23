package nt3;

import ot3.EnumC58361b;
import rx3.InterfaceC66732c;
import st3.InterfaceC69710a;
import st3.InterfaceC69713d;
import tt3.C74134a;
import ys3.C86095a;

/* compiled from: BasicFuseableConditionalSubscriber.java */
/* renamed from: nt3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC56028a<T, R> implements InterfaceC69710a<T>, InterfaceC69713d<R> {

    /* renamed from: d */
    public final InterfaceC69710a<? super R> f222455d;

    /* renamed from: e */
    public InterfaceC66732c f222456e;

    /* renamed from: f */
    public InterfaceC69713d<T> f222457f;

    /* renamed from: g */
    public boolean f222458g;

    /* renamed from: h */
    public int f222459h;

    public AbstractC56028a(InterfaceC69710a<? super R> interfaceC69710a) {
        this.f222455d = interfaceC69710a;
    }

    @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
    /* renamed from: a */
    public final void mo91540a(InterfaceC66732c interfaceC66732c) {
        if (EnumC58361b.m182629q(this.f222456e, interfaceC66732c)) {
            this.f222456e = interfaceC66732c;
            if (interfaceC66732c instanceof InterfaceC69713d) {
                this.f222457f = (InterfaceC69713d) interfaceC66732c;
            }
            if (m174837d()) {
                this.f222455d.mo91540a(this);
                m174836c();
            }
        }
    }

    @Override // rx3.InterfaceC66732c
    public void cancel() {
        this.f222456e.cancel();
    }

    @Override // st3.InterfaceC69716g
    public void clear() {
        this.f222457f.clear();
    }

    /* renamed from: d */
    public boolean m174837d() {
        return true;
    }

    /* renamed from: e */
    public final void m174838e(Throwable th4) {
        C86095a.m270326b(th4);
        this.f222456e.cancel();
        onError(th4);
    }

    /* renamed from: f */
    public final int m174839f(int i14) {
        InterfaceC69713d<T> interfaceC69713d = this.f222457f;
        if (interfaceC69713d == null || (i14 & 4) != 0) {
            return 0;
        }
        int iMo25117b = interfaceC69713d.mo25117b(i14);
        if (iMo25117b != 0) {
            this.f222459h = iMo25117b;
        }
        return iMo25117b;
    }

    @Override // st3.InterfaceC69716g
    public boolean isEmpty() {
        return this.f222457f.isEmpty();
    }

    @Override // st3.InterfaceC69716g
    public final boolean offer(R r14) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // rx3.InterfaceC66731b
    public void onComplete() {
        if (this.f222458g) {
            return;
        }
        this.f222458g = true;
        this.f222455d.onComplete();
    }

    @Override // rx3.InterfaceC66731b
    public void onError(Throwable th4) {
        if (this.f222458g) {
            C74134a.m233755t(th4);
        } else {
            this.f222458g = true;
            this.f222455d.onError(th4);
        }
    }

    @Override // rx3.InterfaceC66732c
    public void request(long j14) {
        this.f222456e.request(j14);
    }

    /* renamed from: c */
    public void m174836c() {
    }
}
