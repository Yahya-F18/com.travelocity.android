package jt3;

import at3.C5406f;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableDelaySubscriptionOther.java */
/* renamed from: jt3.g0 */
/* loaded from: classes11.dex */
public final class C38027g0<T, U> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC80854v<? extends T> f146499d;

    /* renamed from: e */
    public final InterfaceC80854v<U> f146500e;

    /* compiled from: ObservableDelaySubscriptionOther.java */
    /* renamed from: jt3.g0$a */
    public final class a implements InterfaceC80856x<U> {

        /* renamed from: d */
        public final C5406f f146501d;

        /* renamed from: e */
        public final InterfaceC80856x<? super T> f146502e;

        /* renamed from: f */
        public boolean f146503f;

        /* compiled from: ObservableDelaySubscriptionOther.java */
        /* renamed from: jt3.g0$a$a, reason: collision with other inner class name */
        public final class C89858a implements InterfaceC80856x<T> {
            public C89858a() {
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                a.this.f146502e.onComplete();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
                a.this.f146502e.onError(th4);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(T t14) {
                a.this.f146502e.onNext(t14);
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                a.this.f146501d.m25123b(interfaceC83962c);
            }
        }

        public a(C5406f c5406f, InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146501d = c5406f;
            this.f146502e = interfaceC80856x;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146503f) {
                return;
            }
            this.f146503f = true;
            C38027g0.this.f146499d.subscribe(new C89858a());
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146503f) {
                C74134a.m233755t(th4);
            } else {
                this.f146503f = true;
                this.f146502e.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(U u14) {
            onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f146501d.m25123b(interfaceC83962c);
        }
    }

    public C38027g0(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<U> interfaceC80854v2) {
        this.f146499d = interfaceC80854v;
        this.f146500e = interfaceC80854v2;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        C5406f c5406f = new C5406f();
        interfaceC80856x.onSubscribe(c5406f);
        this.f146500e.subscribe(new a(c5406f, interfaceC80856x));
    }
}
