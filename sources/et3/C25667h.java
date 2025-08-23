package et3;

import java.util.concurrent.CountDownLatch;
import pt3.C60981e;
import pt3.C60986j;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80843k;
import xs3.InterfaceC83962c;

/* compiled from: BlockingMultiObserver.java */
/* renamed from: et3.h */
/* loaded from: classes11.dex */
public final class C25667h<T> extends CountDownLatch implements InterfaceC80832a0<T>, InterfaceC80835c, InterfaceC80843k<T> {

    /* renamed from: d */
    public T f92770d;

    /* renamed from: e */
    public Throwable f92771e;

    /* renamed from: f */
    public InterfaceC83962c f92772f;

    /* renamed from: g */
    public volatile boolean f92773g;

    public C25667h() {
        super(1);
    }

    /* renamed from: a */
    public T m76284a() throws InterruptedException {
        if (getCount() != 0) {
            try {
                C60981e.m190446b();
                await();
            } catch (InterruptedException e14) {
                m76285b();
                throw C60986j.m190459g(e14);
            }
        }
        Throwable th4 = this.f92771e;
        if (th4 == null) {
            return this.f92770d;
        }
        throw C60986j.m190459g(th4);
    }

    /* renamed from: b */
    public void m76285b() {
        this.f92773g = true;
        InterfaceC83962c interfaceC83962c = this.f92772f;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
    }

    @Override // ws3.InterfaceC80835c, ws3.InterfaceC80843k
    public void onComplete() {
        countDown();
    }

    @Override // ws3.InterfaceC80832a0
    public void onError(Throwable th4) {
        this.f92771e = th4;
        countDown();
    }

    @Override // ws3.InterfaceC80832a0
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        this.f92772f = interfaceC83962c;
        if (this.f92773g) {
            interfaceC83962c.dispose();
        }
    }

    @Override // ws3.InterfaceC80832a0
    public void onSuccess(T t14) {
        this.f92770d = t14;
        countDown();
    }
}
