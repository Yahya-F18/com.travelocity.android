package et3;

import pt3.C60993q;
import pt3.InterfaceC60990n;
import st3.InterfaceC69715f;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: QueueDrainObserver.java */
/* renamed from: et3.t */
/* loaded from: classes11.dex */
public abstract class AbstractC25679t<T, U, V> extends C25681v implements InterfaceC80856x<T>, InterfaceC60990n<U, V> {

    /* renamed from: e */
    public final InterfaceC80856x<? super V> f92803e;

    /* renamed from: f */
    public final InterfaceC69715f<U> f92804f;

    /* renamed from: g */
    public volatile boolean f92805g;

    /* renamed from: h */
    public volatile boolean f92806h;

    /* renamed from: i */
    public Throwable f92807i;

    public AbstractC25679t(InterfaceC80856x<? super V> interfaceC80856x, InterfaceC69715f<U> interfaceC69715f) {
        this.f92803e = interfaceC80856x;
        this.f92804f = interfaceC69715f;
    }

    @Override // pt3.InterfaceC60990n
    /* renamed from: a */
    public abstract void mo76296a(InterfaceC80856x<? super V> interfaceC80856x, U u14);

    @Override // pt3.InterfaceC60990n
    /* renamed from: b */
    public final int mo76297b(int i14) {
        return this.f92808d.addAndGet(i14);
    }

    @Override // pt3.InterfaceC60990n
    /* renamed from: c */
    public final boolean mo76298c() {
        return this.f92806h;
    }

    @Override // pt3.InterfaceC60990n
    /* renamed from: d */
    public final boolean mo76299d() {
        return this.f92805g;
    }

    /* renamed from: e */
    public final boolean m76300e() {
        return this.f92808d.getAndIncrement() == 0;
    }

    /* renamed from: f */
    public final void m76301f(U u14, boolean z14, InterfaceC83962c interfaceC83962c) {
        InterfaceC80856x<? super V> interfaceC80856x = this.f92803e;
        InterfaceC69715f<U> interfaceC69715f = this.f92804f;
        if (this.f92808d.get() == 0 && this.f92808d.compareAndSet(0, 1)) {
            mo76296a(interfaceC80856x, u14);
            if (mo76297b(-1) == 0) {
                return;
            }
        } else {
            interfaceC69715f.offer(u14);
            if (!m76300e()) {
                return;
            }
        }
        C60993q.m190488c(interfaceC69715f, interfaceC80856x, z14, interfaceC83962c, this);
    }

    /* renamed from: g */
    public final void m76302g(U u14, boolean z14, InterfaceC83962c interfaceC83962c) {
        InterfaceC80856x<? super V> interfaceC80856x = this.f92803e;
        InterfaceC69715f<U> interfaceC69715f = this.f92804f;
        if (this.f92808d.get() != 0 || !this.f92808d.compareAndSet(0, 1)) {
            interfaceC69715f.offer(u14);
            if (!m76300e()) {
                return;
            }
        } else if (interfaceC69715f.isEmpty()) {
            mo76296a(interfaceC80856x, u14);
            if (mo76297b(-1) == 0) {
                return;
            }
        } else {
            interfaceC69715f.offer(u14);
        }
        C60993q.m190488c(interfaceC69715f, interfaceC80856x, z14, interfaceC83962c, this);
    }

    @Override // pt3.InterfaceC60990n
    /* renamed from: n */
    public final Throwable mo76303n() {
        return this.f92807i;
    }
}
