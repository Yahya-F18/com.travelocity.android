package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.observers.C35182f;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import tt3.C74134a;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88517g;

/* compiled from: ObservableDebounceTimed.java */
/* renamed from: jt3.d0 */
/* loaded from: classes11.dex */
public final class C38009d0<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final long f146359e;

    /* renamed from: f */
    public final TimeUnit f146360f;

    /* renamed from: g */
    public final AbstractC80857y f146361g;

    /* renamed from: h */
    public final InterfaceC88517g<? super T> f146362h;

    /* compiled from: ObservableDebounceTimed.java */
    /* renamed from: jt3.d0$a */
    public static final class a<T> extends AtomicReference<InterfaceC83962c> implements Runnable, InterfaceC83962c {
        private static final long serialVersionUID = 6812032969491025141L;

        /* renamed from: d */
        public final T f146363d;

        /* renamed from: e */
        public final long f146364e;

        /* renamed from: f */
        public final b<T> f146365f;

        /* renamed from: g */
        public final AtomicBoolean f146366g = new AtomicBoolean();

        public a(T t14, long j14, b<T> bVar) {
            this.f146363d = t14;
            this.f146364e = j14;
            this.f146365f = bVar;
        }

        /* renamed from: a */
        public void m114017a(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25106p(this, interfaceC83962c);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get() == EnumC5403c.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f146366g.compareAndSet(false, true)) {
                this.f146365f.m114018a(this.f146364e, this.f146363d, this);
            }
        }
    }

    /* compiled from: ObservableDebounceTimed.java */
    /* renamed from: jt3.d0$b */
    public static final class b<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146367d;

        /* renamed from: e */
        public final long f146368e;

        /* renamed from: f */
        public final TimeUnit f146369f;

        /* renamed from: g */
        public final AbstractC80857y.c f146370g;

        /* renamed from: h */
        public final InterfaceC88517g<? super T> f146371h;

        /* renamed from: i */
        public InterfaceC83962c f146372i;

        /* renamed from: j */
        public a<T> f146373j;

        /* renamed from: k */
        public volatile long f146374k;

        /* renamed from: l */
        public boolean f146375l;

        public b(InterfaceC80856x<? super T> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y.c cVar, InterfaceC88517g<? super T> interfaceC88517g) {
            this.f146367d = interfaceC80856x;
            this.f146368e = j14;
            this.f146369f = timeUnit;
            this.f146370g = cVar;
            this.f146371h = interfaceC88517g;
        }

        /* renamed from: a */
        public void m114018a(long j14, T t14, a<T> aVar) {
            if (j14 == this.f146374k) {
                this.f146367d.onNext(t14);
                aVar.dispose();
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146372i.dispose();
            this.f146370g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146370g.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146375l) {
                return;
            }
            this.f146375l = true;
            a<T> aVar = this.f146373j;
            if (aVar != null) {
                aVar.dispose();
            }
            if (aVar != null) {
                aVar.run();
            }
            this.f146367d.onComplete();
            this.f146370g.dispose();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146375l) {
                C74134a.m233755t(th4);
                return;
            }
            a<T> aVar = this.f146373j;
            if (aVar != null) {
                aVar.dispose();
            }
            this.f146375l = true;
            this.f146367d.onError(th4);
            this.f146370g.dispose();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146375l) {
                return;
            }
            long j14 = this.f146374k + 1;
            this.f146374k = j14;
            a<T> aVar = this.f146373j;
            if (aVar != null) {
                aVar.dispose();
            }
            InterfaceC88517g<? super T> interfaceC88517g = this.f146371h;
            if (interfaceC88517g != null && aVar != null) {
                try {
                    interfaceC88517g.accept(this.f146373j.f146363d);
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    this.f146372i.dispose();
                    this.f146367d.onError(th4);
                    this.f146375l = true;
                }
            }
            a<T> aVar2 = new a<>(t14, j14, this);
            this.f146373j = aVar2;
            aVar2.m114017a(this.f146370g.mo84793c(aVar2, this.f146368e, this.f146369f));
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146372i, interfaceC83962c)) {
                this.f146372i = interfaceC83962c;
                this.f146367d.onSubscribe(this);
            }
        }
    }

    public C38009d0(InterfaceC80854v<T> interfaceC80854v, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC88517g<? super T> interfaceC88517g) {
        super(interfaceC80854v);
        this.f146359e = j14;
        this.f146360f = timeUnit;
        this.f146361g = abstractC80857y;
        this.f146362h = interfaceC88517g;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new b(new C35182f(interfaceC80856x), this.f146359e, this.f146360f, this.f146361g.mo84788c(), this.f146362h));
    }
}
