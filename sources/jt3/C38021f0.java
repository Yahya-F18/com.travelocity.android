package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.observers.C35182f;
import java.util.concurrent.TimeUnit;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableDelay.java */
/* renamed from: jt3.f0 */
/* loaded from: classes11.dex */
public final class C38021f0<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final long f146451e;

    /* renamed from: f */
    public final TimeUnit f146452f;

    /* renamed from: g */
    public final AbstractC80857y f146453g;

    /* renamed from: h */
    public final boolean f146454h;

    /* compiled from: ObservableDelay.java */
    /* renamed from: jt3.f0$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146455d;

        /* renamed from: e */
        public final long f146456e;

        /* renamed from: f */
        public final TimeUnit f146457f;

        /* renamed from: g */
        public final AbstractC80857y.c f146458g;

        /* renamed from: h */
        public final boolean f146459h;

        /* renamed from: i */
        public InterfaceC83962c f146460i;

        /* compiled from: ObservableDelay.java */
        /* renamed from: jt3.f0$a$a, reason: collision with other inner class name */
        public final class RunnableC89857a implements Runnable {
            public RunnableC89857a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f146455d.onComplete();
                } finally {
                    a.this.f146458g.dispose();
                }
            }
        }

        /* compiled from: ObservableDelay.java */
        /* renamed from: jt3.f0$a$b */
        public final class b implements Runnable {

            /* renamed from: d */
            public final Throwable f146462d;

            public b(Throwable th4) {
                this.f146462d = th4;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f146455d.onError(this.f146462d);
                } finally {
                    a.this.f146458g.dispose();
                }
            }
        }

        /* compiled from: ObservableDelay.java */
        /* renamed from: jt3.f0$a$c */
        public final class c implements Runnable {

            /* renamed from: d */
            public final T f146464d;

            public c(T t14) {
                this.f146464d = t14;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f146455d.onNext(this.f146464d);
            }
        }

        public a(InterfaceC80856x<? super T> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y.c cVar, boolean z14) {
            this.f146455d = interfaceC80856x;
            this.f146456e = j14;
            this.f146457f = timeUnit;
            this.f146458g = cVar;
            this.f146459h = z14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146460i.dispose();
            this.f146458g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146458g.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146458g.mo84793c(new RunnableC89857a(), this.f146456e, this.f146457f);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146458g.mo84793c(new b(th4), this.f146459h ? this.f146456e : 0L, this.f146457f);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146458g.mo84793c(new c(t14), this.f146456e, this.f146457f);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146460i, interfaceC83962c)) {
                this.f146460i = interfaceC83962c;
                this.f146455d.onSubscribe(this);
            }
        }
    }

    public C38021f0(InterfaceC80854v<T> interfaceC80854v, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        super(interfaceC80854v);
        this.f146451e = j14;
        this.f146452f = timeUnit;
        this.f146453g = abstractC80857y;
        this.f146454h = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(this.f146454h ? interfaceC80856x : new C35182f(interfaceC80856x), this.f146451e, this.f146452f, this.f146453g.mo84788c(), this.f146454h));
    }
}
