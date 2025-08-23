package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.observers.C35182f;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableSampleWithObservable.java */
/* renamed from: jt3.a3 */
/* loaded from: classes11.dex */
public final class C37994a3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC80854v<?> f146249e;

    /* renamed from: f */
    public final boolean f146250f;

    /* compiled from: ObservableSampleWithObservable.java */
    /* renamed from: jt3.a3$a */
    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = -3029755663834015785L;

        /* renamed from: h */
        public final AtomicInteger f146251h;

        /* renamed from: i */
        public volatile boolean f146252i;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC80854v<?> interfaceC80854v) {
            super(interfaceC80856x, interfaceC80854v);
            this.f146251h = new AtomicInteger();
        }

        @Override // jt3.C37994a3.c
        /* renamed from: b */
        public void mo113992b() {
            this.f146252i = true;
            if (this.f146251h.getAndIncrement() == 0) {
                m113995c();
                this.f146253d.onComplete();
            }
        }

        @Override // jt3.C37994a3.c
        /* renamed from: e */
        public void mo113993e() {
            if (this.f146251h.getAndIncrement() == 0) {
                do {
                    boolean z14 = this.f146252i;
                    m113995c();
                    if (z14) {
                        this.f146253d.onComplete();
                        return;
                    }
                } while (this.f146251h.decrementAndGet() != 0);
            }
        }
    }

    /* compiled from: ObservableSampleWithObservable.java */
    /* renamed from: jt3.a3$b */
    public static final class b<T> extends c<T> {
        private static final long serialVersionUID = -3029755663834015785L;

        public b(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC80854v<?> interfaceC80854v) {
            super(interfaceC80856x, interfaceC80854v);
        }

        @Override // jt3.C37994a3.c
        /* renamed from: b */
        public void mo113992b() {
            this.f146253d.onComplete();
        }

        @Override // jt3.C37994a3.c
        /* renamed from: e */
        public void mo113993e() {
            m113995c();
        }
    }

    /* compiled from: ObservableSampleWithObservable.java */
    /* renamed from: jt3.a3$c */
    public static abstract class c<T> extends AtomicReference<T> implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -3517602651313910099L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146253d;

        /* renamed from: e */
        public final InterfaceC80854v<?> f146254e;

        /* renamed from: f */
        public final AtomicReference<InterfaceC83962c> f146255f = new AtomicReference<>();

        /* renamed from: g */
        public InterfaceC83962c f146256g;

        public c(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC80854v<?> interfaceC80854v) {
            this.f146253d = interfaceC80856x;
            this.f146254e = interfaceC80854v;
        }

        /* renamed from: a */
        public void m113994a() {
            this.f146256g.dispose();
            mo113992b();
        }

        /* renamed from: b */
        public abstract void mo113992b();

        /* renamed from: c */
        public void m113995c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f146253d.onNext(andSet);
            }
        }

        /* renamed from: d */
        public void m113996d(Throwable th4) {
            this.f146256g.dispose();
            this.f146253d.onError(th4);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f146255f);
            this.f146256g.dispose();
        }

        /* renamed from: e */
        public abstract void mo113993e();

        /* renamed from: f */
        public boolean m113997f(InterfaceC83962c interfaceC83962c) {
            return EnumC5403c.m25109s(this.f146255f, interfaceC83962c);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146255f.get() == EnumC5403c.DISPOSED;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            EnumC5403c.m25104a(this.f146255f);
            mo113992b();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            EnumC5403c.m25104a(this.f146255f);
            this.f146253d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            lazySet(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146256g, interfaceC83962c)) {
                this.f146256g = interfaceC83962c;
                this.f146253d.onSubscribe(this);
                if (this.f146255f.get() == null) {
                    this.f146254e.subscribe(new d(this));
                }
            }
        }
    }

    /* compiled from: ObservableSampleWithObservable.java */
    /* renamed from: jt3.a3$d */
    public static final class d<T> implements InterfaceC80856x<Object> {

        /* renamed from: d */
        public final c<T> f146257d;

        public d(c<T> cVar) {
            this.f146257d = cVar;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146257d.m113994a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146257d.m113996d(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Object obj) {
            this.f146257d.mo113993e();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f146257d.m113997f(interfaceC83962c);
        }
    }

    public C37994a3(InterfaceC80854v<T> interfaceC80854v, InterfaceC80854v<?> interfaceC80854v2, boolean z14) {
        super(interfaceC80854v);
        this.f146249e = interfaceC80854v2;
        this.f146250f = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        C35182f c35182f = new C35182f(interfaceC80856x);
        if (this.f146250f) {
            this.f146232d.subscribe(new a(c35182f, this.f146249e));
        } else {
            this.f146232d.subscribe(new b(c35182f, this.f146249e));
        }
    }
}
