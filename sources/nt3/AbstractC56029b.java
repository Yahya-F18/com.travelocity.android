package nt3;

import ot3.EnumC58361b;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import st3.InterfaceC69713d;
import tt3.C74134a;
import ws3.InterfaceC80841i;
import ys3.C86095a;

/* compiled from: BasicFuseableSubscriber.java */
/* renamed from: nt3.b */
/* loaded from: classes11.dex */
public abstract class AbstractC56029b<T, R> implements InterfaceC80841i<T>, InterfaceC69713d<R> {

    /* renamed from: d */
    public final InterfaceC66731b<? super R> f222460d;

    /* renamed from: e */
    public InterfaceC66732c f222461e;

    /* renamed from: f */
    public InterfaceC69713d<T> f222462f;

    /* renamed from: g */
    public boolean f222463g;

    /* renamed from: h */
    public int f222464h;

    public AbstractC56029b(InterfaceC66731b<? super R> interfaceC66731b) {
        this.f222460d = interfaceC66731b;
    }

    @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
    /* renamed from: a */
    public final void mo91540a(InterfaceC66732c interfaceC66732c) {
        if (EnumC58361b.m182629q(this.f222461e, interfaceC66732c)) {
            this.f222461e = interfaceC66732c;
            if (interfaceC66732c instanceof InterfaceC69713d) {
                this.f222462f = (InterfaceC69713d) interfaceC66732c;
            }
            if (m174841d()) {
                this.f222460d.mo91540a(this);
                m174840c();
            }
        }
    }

    @Override // rx3.InterfaceC66732c
    public void cancel() {
        this.f222461e.cancel();
    }

    @Override // st3.InterfaceC69716g
    public void clear() {
        this.f222462f.clear();
    }

    /* renamed from: d */
    public boolean m174841d() {
        return true;
    }

    /* renamed from: e */
    public final void m174842e(Throwable th4) {
        C86095a.m270326b(th4);
        this.f222461e.cancel();
        onError(th4);
    }

    /* renamed from: f */
    public final int m174843f(int i14) {
        InterfaceC69713d<T> interfaceC69713d = this.f222462f;
        if (interfaceC69713d == null || (i14 & 4) != 0) {
            return 0;
        }
        int iMo25117b = interfaceC69713d.mo25117b(i14);
        if (iMo25117b != 0) {
            this.f222464h = iMo25117b;
        }
        return iMo25117b;
    }

    @Override // st3.InterfaceC69716g
    public boolean isEmpty() {
        return this.f222462f.isEmpty();
    }

    @Override // st3.InterfaceC69716g
    public final boolean offer(R r14) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // rx3.InterfaceC66731b
    public void onComplete() {
        if (this.f222463g) {
            return;
        }
        this.f222463g = true;
        this.f222460d.onComplete();
    }

    @Override // rx3.InterfaceC66731b
    public void onError(Throwable th4) {
        if (this.f222463g) {
            C74134a.m233755t(th4);
        } else {
            this.f222463g = true;
            this.f222460d.onError(th4);
        }
    }

    @Override // rx3.InterfaceC66732c
    public void request(long j14) {
        this.f222461e.request(j14);
    }

    /* renamed from: c */
    public void m174840c() {
    }
}
