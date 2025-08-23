package jt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60979c;
import pt3.C60987k;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableTakeUntil.java */
/* renamed from: jt3.v3 */
/* loaded from: classes11.dex */
public final class C38117v3<T, U> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC80854v<? extends U> f147386e;

    /* compiled from: ObservableTakeUntil.java */
    /* renamed from: jt3.v3$a */
    public static final class a<T, U> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = 1418547743690811973L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147387d;

        /* renamed from: e */
        public final AtomicReference<InterfaceC83962c> f147388e = new AtomicReference<>();

        /* renamed from: f */
        public final a<T, U>.C89865a f147389f = new C89865a();

        /* renamed from: g */
        public final C60979c f147390g = new C60979c();

        /* compiled from: ObservableTakeUntil.java */
        /* renamed from: jt3.v3$a$a, reason: collision with other inner class name */
        public final class C89865a extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<U> {
            private static final long serialVersionUID = -8693423678067375039L;

            public C89865a() {
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                a.this.m114239a();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
                a.this.m114240b(th4);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(U u14) {
                EnumC5403c.m25104a(this);
                a.this.m114239a();
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }
        }

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f147387d = interfaceC80856x;
        }

        /* renamed from: a */
        public void m114239a() {
            EnumC5403c.m25104a(this.f147388e);
            C60987k.m190461b(this.f147387d, this, this.f147390g);
        }

        /* renamed from: b */
        public void m114240b(Throwable th4) {
            EnumC5403c.m25104a(this.f147388e);
            C60987k.m190463d(this.f147387d, th4, this, this.f147390g);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f147388e);
            EnumC5403c.m25104a(this.f147389f);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(this.f147388e.get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            EnumC5403c.m25104a(this.f147389f);
            C60987k.m190461b(this.f147387d, this, this.f147390g);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            EnumC5403c.m25104a(this.f147389f);
            C60987k.m190463d(this.f147387d, th4, this, this.f147390g);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            C60987k.m190464e(this.f147387d, t14, this, this.f147390g);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f147388e, interfaceC83962c);
        }
    }

    public C38117v3(InterfaceC80854v<T> interfaceC80854v, InterfaceC80854v<? extends U> interfaceC80854v2) {
        super(interfaceC80854v);
        this.f147386e = interfaceC80854v2;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a aVar = new a(interfaceC80856x);
        interfaceC80856x.onSubscribe(aVar);
        this.f147386e.subscribe(aVar.f147389f);
        this.f146232d.subscribe(aVar);
    }
}
