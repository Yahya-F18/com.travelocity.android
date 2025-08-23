package jt3;

import at3.EnumC5403c;
import et3.AbstractC25662c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60979c;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80836d;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableFlatMapCompletable.java */
/* renamed from: jt3.w0 */
/* loaded from: classes11.dex */
public final class C38119w0<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80836d> f147396e;

    /* renamed from: f */
    public final boolean f147397f;

    public C38119w0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, boolean z14) {
        super(interfaceC80854v);
        this.f147396e = interfaceC88525o;
        this.f147397f = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147396e, this.f147397f));
    }

    /* compiled from: ObservableFlatMapCompletable.java */
    /* renamed from: jt3.w0$a */
    public static final class a<T> extends AbstractC25662c<T> implements InterfaceC80856x<T> {
        private static final long serialVersionUID = 8443155186132538303L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147398d;

        /* renamed from: f */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80836d> f147400f;

        /* renamed from: g */
        public final boolean f147401g;

        /* renamed from: i */
        public InterfaceC83962c f147403i;

        /* renamed from: j */
        public volatile boolean f147404j;

        /* renamed from: e */
        public final C60979c f147399e = new C60979c();

        /* renamed from: h */
        public final C83961b f147402h = new C83961b();

        /* compiled from: ObservableFlatMapCompletable.java */
        /* renamed from: jt3.w0$a$a, reason: collision with other inner class name */
        public final class C89866a extends AtomicReference<InterfaceC83962c> implements InterfaceC80835c, InterfaceC83962c {
            private static final long serialVersionUID = 8606673141535671828L;

            public C89866a() {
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
                a.this.m114241a(this);
            }

            @Override // ws3.InterfaceC80835c
            public void onError(Throwable th4) {
                a.this.m114242c(this, th4);
            }

            @Override // ws3.InterfaceC80835c
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }
        }

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, boolean z14) {
            this.f147398d = interfaceC80856x;
            this.f147400f = interfaceC88525o;
            this.f147401g = z14;
            lazySet(1);
        }

        /* renamed from: a */
        public void m114241a(a<T>.C89866a c89866a) {
            this.f147402h.mo25120c(c89866a);
            onComplete();
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            return i14 & 2;
        }

        /* renamed from: c */
        public void m114242c(a<T>.C89866a c89866a, Throwable th4) {
            this.f147402h.mo25120c(c89866a);
            onError(th4);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147404j = true;
            this.f147403i.dispose();
            this.f147402h.dispose();
            this.f147399e.m190438d();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147403i.isDisposed();
        }

        @Override // st3.InterfaceC69716g
        public boolean isEmpty() {
            return true;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (decrementAndGet() == 0) {
                this.f147399e.m190441g(this.f147398d);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147399e.m190437c(th4)) {
                if (this.f147401g) {
                    if (decrementAndGet() == 0) {
                        this.f147399e.m190441g(this.f147398d);
                    }
                } else {
                    this.f147404j = true;
                    this.f147403i.dispose();
                    this.f147402h.dispose();
                    this.f147399e.m190441g(this.f147398d);
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            try {
                InterfaceC80836d interfaceC80836dApply = this.f147400f.apply(t14);
                Objects.requireNonNull(interfaceC80836dApply, "The mapper returned a null CompletableSource");
                InterfaceC80836d interfaceC80836d = interfaceC80836dApply;
                getAndIncrement();
                C89866a c89866a = new C89866a();
                if (this.f147404j || !this.f147402h.mo25118a(c89866a)) {
                    return;
                }
                interfaceC80836d.mo255785a(c89866a);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f147403i.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147403i, interfaceC83962c)) {
                this.f147403i = interfaceC83962c;
                this.f147398d.onSubscribe(this);
            }
        }

        @Override // st3.InterfaceC69716g
        public T poll() {
            return null;
        }

        @Override // st3.InterfaceC69716g
        public void clear() {
        }
    }
}
