package jt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60979c;
import pt3.C60987k;
import ws3.AbstractC80849q;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80836d;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableMergeWithCompletable.java */
/* renamed from: jt3.c2 */
/* loaded from: classes11.dex */
public final class C38005c2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC80836d f146318e;

    /* compiled from: ObservableMergeWithCompletable.java */
    /* renamed from: jt3.c2$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -4592979584110982903L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146319d;

        /* renamed from: e */
        public final AtomicReference<InterfaceC83962c> f146320e = new AtomicReference<>();

        /* renamed from: f */
        public final C89853a f146321f = new C89853a(this);

        /* renamed from: g */
        public final C60979c f146322g = new C60979c();

        /* renamed from: h */
        public volatile boolean f146323h;

        /* renamed from: i */
        public volatile boolean f146324i;

        /* compiled from: ObservableMergeWithCompletable.java */
        /* renamed from: jt3.c2$a$a, reason: collision with other inner class name */
        public static final class C89853a extends AtomicReference<InterfaceC83962c> implements InterfaceC80835c {
            private static final long serialVersionUID = -2935427570954647017L;

            /* renamed from: d */
            public final a<?> f146325d;

            public C89853a(a<?> aVar) {
                this.f146325d = aVar;
            }

            @Override // ws3.InterfaceC80835c, ws3.InterfaceC80843k
            public void onComplete() {
                this.f146325d.m114012a();
            }

            @Override // ws3.InterfaceC80835c
            public void onError(Throwable th4) {
                this.f146325d.m114013b(th4);
            }

            @Override // ws3.InterfaceC80835c
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }
        }

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146319d = interfaceC80856x;
        }

        /* renamed from: a */
        public void m114012a() {
            this.f146324i = true;
            if (this.f146323h) {
                C60987k.m190461b(this.f146319d, this, this.f146322g);
            }
        }

        /* renamed from: b */
        public void m114013b(Throwable th4) {
            EnumC5403c.m25104a(this.f146320e);
            C60987k.m190463d(this.f146319d, th4, this, this.f146322g);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f146320e);
            EnumC5403c.m25104a(this.f146321f);
            this.f146322g.m190438d();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(this.f146320e.get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146323h = true;
            if (this.f146324i) {
                C60987k.m190461b(this.f146319d, this, this.f146322g);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            EnumC5403c.m25104a(this.f146321f);
            C60987k.m190463d(this.f146319d, th4, this, this.f146322g);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            C60987k.m190464e(this.f146319d, t14, this, this.f146322g);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146320e, interfaceC83962c);
        }
    }

    public C38005c2(AbstractC80849q<T> abstractC80849q, InterfaceC80836d interfaceC80836d) {
        super(abstractC80849q);
        this.f146318e = interfaceC80836d;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a aVar = new a(interfaceC80856x);
        interfaceC80856x.onSubscribe(aVar);
        this.f146232d.subscribe(aVar);
        this.f146318e.mo255785a(aVar.f146321f);
    }
}
