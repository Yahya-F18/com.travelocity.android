package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: ObservableDoOnEach.java */
/* renamed from: jt3.n0 */
/* loaded from: classes11.dex */
public final class C38069n0<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88517g<? super T> f146849e;

    /* renamed from: f */
    public final InterfaceC88517g<? super Throwable> f146850f;

    /* renamed from: g */
    public final InterfaceC88511a f146851g;

    /* renamed from: h */
    public final InterfaceC88511a f146852h;

    /* compiled from: ObservableDoOnEach.java */
    /* renamed from: jt3.n0$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146853d;

        /* renamed from: e */
        public final InterfaceC88517g<? super T> f146854e;

        /* renamed from: f */
        public final InterfaceC88517g<? super Throwable> f146855f;

        /* renamed from: g */
        public final InterfaceC88511a f146856g;

        /* renamed from: h */
        public final InterfaceC88511a f146857h;

        /* renamed from: i */
        public InterfaceC83962c f146858i;

        /* renamed from: j */
        public boolean f146859j;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2, InterfaceC88511a interfaceC88511a, InterfaceC88511a interfaceC88511a2) {
            this.f146853d = interfaceC80856x;
            this.f146854e = interfaceC88517g;
            this.f146855f = interfaceC88517g2;
            this.f146856g = interfaceC88511a;
            this.f146857h = interfaceC88511a2;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146858i.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146858i.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146859j) {
                return;
            }
            try {
                this.f146856g.run();
                this.f146859j = true;
                this.f146853d.onComplete();
                try {
                    this.f146857h.run();
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    C74134a.m233755t(th4);
                }
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                onError(th5);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146859j) {
                C74134a.m233755t(th4);
                return;
            }
            this.f146859j = true;
            try {
                this.f146855f.accept(th4);
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                th4 = new CompositeException(th4, th5);
            }
            this.f146853d.onError(th4);
            try {
                this.f146857h.run();
            } catch (Throwable th6) {
                C86095a.m270326b(th6);
                C74134a.m233755t(th6);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146859j) {
                return;
            }
            try {
                this.f146854e.accept(t14);
                this.f146853d.onNext(t14);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146858i.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146858i, interfaceC83962c)) {
                this.f146858i = interfaceC83962c;
                this.f146853d.onSubscribe(this);
            }
        }
    }

    public C38069n0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2, InterfaceC88511a interfaceC88511a, InterfaceC88511a interfaceC88511a2) {
        super(interfaceC80854v);
        this.f146849e = interfaceC88517g;
        this.f146850f = interfaceC88517g2;
        this.f146851g = interfaceC88511a;
        this.f146852h = interfaceC88511a2;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146849e, this.f146850f, this.f146851g, this.f146852h));
    }
}
