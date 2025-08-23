package jt3;

import at3.EnumC5404d;
import pt3.C60986j;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80837e;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88528r;

/* compiled from: ObservableGenerate.java */
/* renamed from: jt3.l1 */
/* loaded from: classes11.dex */
public final class C38058l1<T, S> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC88528r<S> f146704d;

    /* renamed from: e */
    public final InterfaceC88513c<S, InterfaceC80837e<T>, S> f146705e;

    /* renamed from: f */
    public final InterfaceC88517g<? super S> f146706f;

    /* compiled from: ObservableGenerate.java */
    /* renamed from: jt3.l1$a */
    public static final class a<T, S> implements InterfaceC80837e<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146707d;

        /* renamed from: e */
        public final InterfaceC88513c<S, ? super InterfaceC80837e<T>, S> f146708e;

        /* renamed from: f */
        public final InterfaceC88517g<? super S> f146709f;

        /* renamed from: g */
        public S f146710g;

        /* renamed from: h */
        public volatile boolean f146711h;

        /* renamed from: i */
        public boolean f146712i;

        /* renamed from: j */
        public boolean f146713j;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88513c<S, ? super InterfaceC80837e<T>, S> interfaceC88513c, InterfaceC88517g<? super S> interfaceC88517g, S s14) {
            this.f146707d = interfaceC80856x;
            this.f146708e = interfaceC88513c;
            this.f146709f = interfaceC88517g;
            this.f146710g = s14;
        }

        /* renamed from: d */
        public final void m114073d(S s14) {
            try {
                this.f146709f.accept(s14);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                C74134a.m233755t(th4);
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146711h = true;
        }

        /* renamed from: e */
        public void m114074e() {
            S sApply = this.f146710g;
            if (this.f146711h) {
                this.f146710g = null;
                m114073d(sApply);
                return;
            }
            InterfaceC88513c<S, ? super InterfaceC80837e<T>, S> interfaceC88513c = this.f146708e;
            while (!this.f146711h) {
                this.f146713j = false;
                try {
                    sApply = interfaceC88513c.apply(sApply, this);
                    if (this.f146712i) {
                        this.f146711h = true;
                        this.f146710g = null;
                        m114073d(sApply);
                        return;
                    }
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    this.f146710g = null;
                    this.f146711h = true;
                    onError(th4);
                    m114073d(sApply);
                    return;
                }
            }
            this.f146710g = null;
            m114073d(sApply);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146711h;
        }

        @Override // ws3.InterfaceC80837e
        public void onError(Throwable th4) {
            if (this.f146712i) {
                C74134a.m233755t(th4);
                return;
            }
            if (th4 == null) {
                th4 = C60986j.m190454b("onError called with a null Throwable.");
            }
            this.f146712i = true;
            this.f146707d.onError(th4);
        }
    }

    public C38058l1(InterfaceC88528r<S> interfaceC88528r, InterfaceC88513c<S, InterfaceC80837e<T>, S> interfaceC88513c, InterfaceC88517g<? super S> interfaceC88517g) {
        this.f146704d = interfaceC88528r;
        this.f146705e = interfaceC88513c;
        this.f146706f = interfaceC88517g;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        try {
            a aVar = new a(interfaceC80856x, this.f146705e, this.f146706f, this.f146704d.get());
            interfaceC80856x.onSubscribe(aVar);
            aVar.m114074e();
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
        }
    }
}
