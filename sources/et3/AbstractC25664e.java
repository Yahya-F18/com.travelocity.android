package et3;

import java.util.concurrent.CountDownLatch;
import pt3.C60981e;
import pt3.C60986j;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: BlockingBaseObserver.java */
/* renamed from: et3.e */
/* loaded from: classes11.dex */
public abstract class AbstractC25664e<T> extends CountDownLatch implements InterfaceC80856x<T>, InterfaceC83962c {

    /* renamed from: d */
    public T f92766d;

    /* renamed from: e */
    public Throwable f92767e;

    /* renamed from: f */
    public InterfaceC83962c f92768f;

    /* renamed from: g */
    public volatile boolean f92769g;

    public AbstractC25664e() {
        super(1);
    }

    /* renamed from: a */
    public final T m76283a() throws InterruptedException {
        if (getCount() != 0) {
            try {
                C60981e.m190446b();
                await();
            } catch (InterruptedException e14) {
                dispose();
                throw C60986j.m190459g(e14);
            }
        }
        Throwable th4 = this.f92767e;
        if (th4 == null) {
            return this.f92766d;
        }
        throw C60986j.m190459g(th4);
    }

    @Override // xs3.InterfaceC83962c
    public final void dispose() {
        this.f92769g = true;
        InterfaceC83962c interfaceC83962c = this.f92768f;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
    }

    @Override // xs3.InterfaceC83962c
    public final boolean isDisposed() {
        return this.f92769g;
    }

    @Override // ws3.InterfaceC80856x
    public final void onComplete() {
        countDown();
    }

    @Override // ws3.InterfaceC80856x
    public final void onSubscribe(InterfaceC83962c interfaceC83962c) {
        this.f92768f = interfaceC83962c;
        if (this.f92769g) {
            interfaceC83962c.dispose();
        }
    }
}
