package jt3;

import at3.EnumC5403c;
import ct3.InterfaceC20656c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60979c;
import tt3.C74134a;
import ws3.AbstractC80833b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80836d;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableFlatMapCompletableCompletable.java */
/* renamed from: jt3.x0 */
/* loaded from: classes11.dex */
public final class C38124x0<T> extends AbstractC80833b implements InterfaceC20656c<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f147425d;

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80836d> f147426e;

    /* renamed from: f */
    public final boolean f147427f;

    /* compiled from: ObservableFlatMapCompletableCompletable.java */
    /* renamed from: jt3.x0$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC83962c, InterfaceC80856x<T> {
        private static final long serialVersionUID = 8443155186132538303L;

        /* renamed from: d */
        public final InterfaceC80835c f147428d;

        /* renamed from: f */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80836d> f147430f;

        /* renamed from: g */
        public final boolean f147431g;

        /* renamed from: i */
        public InterfaceC83962c f147433i;

        /* renamed from: j */
        public volatile boolean f147434j;

        /* renamed from: e */
        public final C60979c f147429e = new C60979c();

        /* renamed from: h */
        public final C83961b f147432h = new C83961b();

        /* compiled from: ObservableFlatMapCompletableCompletable.java */
        /* renamed from: jt3.x0$a$a, reason: collision with other inner class name */
        public final class C89867a extends AtomicReference<InterfaceC83962c> implements InterfaceC80835c, InterfaceC83962c {
            private static final long serialVersionUID = 8606673141535671828L;

            public C89867a() {
            }

            @Override // xs3.InterfaceC83962c
            public void dispose() {
                EnumC5403c.m25104a(this);
            }

            @Override // xs3.InterfaceC83962c
            public boolean isDisposed() {
                return EnumC5403c.m25105b(get());
            }

            @Override // ws3.InterfaceC80835c, ws3.InterfaceC80843k
            public void onComplete() {
                a.this.m114244a(this);
            }

            @Override // ws3.InterfaceC80835c
            public void onError(Throwable th4) {
                a.this.m114245b(this, th4);
            }

            @Override // ws3.InterfaceC80835c
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }
        }

        public a(InterfaceC80835c interfaceC80835c, InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, boolean z14) {
            this.f147428d = interfaceC80835c;
            this.f147430f = interfaceC88525o;
            this.f147431g = z14;
            lazySet(1);
        }

        /* renamed from: a */
        public void m114244a(a<T>.C89867a c89867a) {
            this.f147432h.mo25120c(c89867a);
            onComplete();
        }

        /* renamed from: b */
        public void m114245b(a<T>.C89867a c89867a, Throwable th4) {
            this.f147432h.mo25120c(c89867a);
            onError(th4);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147434j = true;
            this.f147433i.dispose();
            this.f147432h.dispose();
            this.f147429e.m190438d();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147433i.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (decrementAndGet() == 0) {
                this.f147429e.m190440f(this.f147428d);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147429e.m190437c(th4)) {
                if (this.f147431g) {
                    if (decrementAndGet() == 0) {
                        this.f147429e.m190440f(this.f147428d);
                    }
                } else {
                    this.f147434j = true;
                    this.f147433i.dispose();
                    this.f147432h.dispose();
                    this.f147429e.m190440f(this.f147428d);
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            try {
                InterfaceC80836d interfaceC80836dApply = this.f147430f.apply(t14);
                Objects.requireNonNull(interfaceC80836dApply, "The mapper returned a null CompletableSource");
                InterfaceC80836d interfaceC80836d = interfaceC80836dApply;
                getAndIncrement();
                C89867a c89867a = new C89867a();
                if (this.f147434j || !this.f147432h.mo25118a(c89867a)) {
                    return;
                }
                interfaceC80836d.mo255785a(c89867a);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f147433i.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147433i, interfaceC83962c)) {
                this.f147433i = interfaceC83962c;
                this.f147428d.onSubscribe(this);
            }
        }
    }

    public C38124x0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, boolean z14) {
        this.f147425d = interfaceC80854v;
        this.f147426e = interfaceC88525o;
        this.f147427f = z14;
    }

    @Override // ct3.InterfaceC20656c
    /* renamed from: b */
    public AbstractC80849q<T> mo60559b() {
        return C74134a.m233751p(new C38119w0(this.f147425d, this.f147426e, this.f147427f));
    }

    @Override // ws3.AbstractC80833b
    /* renamed from: i */
    public void mo83420i(InterfaceC80835c interfaceC80835c) {
        this.f147425d.subscribe(new a(interfaceC80835c, this.f147426e, this.f147427f));
    }
}
