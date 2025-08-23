package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60979c;
import pt3.C60987k;
import vt3.AbstractC78335e;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableRetryWhen.java */
/* renamed from: jt3.y2 */
/* loaded from: classes11.dex */
public final class C38131y2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88525o<? super AbstractC80849q<Throwable>, ? extends InterfaceC80854v<?>> f147470e;

    /* compiled from: ObservableRetryWhen.java */
    /* renamed from: jt3.y2$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = 802743776666017014L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147471d;

        /* renamed from: g */
        public final AbstractC78335e<Throwable> f147474g;

        /* renamed from: j */
        public final InterfaceC80854v<T> f147477j;

        /* renamed from: k */
        public volatile boolean f147478k;

        /* renamed from: e */
        public final AtomicInteger f147472e = new AtomicInteger();

        /* renamed from: f */
        public final C60979c f147473f = new C60979c();

        /* renamed from: h */
        public final a<T>.C89869a f147475h = new C89869a();

        /* renamed from: i */
        public final AtomicReference<InterfaceC83962c> f147476i = new AtomicReference<>();

        /* compiled from: ObservableRetryWhen.java */
        /* renamed from: jt3.y2$a$a, reason: collision with other inner class name */
        public final class C89869a extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<Object> {
            private static final long serialVersionUID = 3254781284376480842L;

            public C89869a() {
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                a.this.m114254a();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
                a.this.m114255b(th4);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Object obj) {
                a.this.m114256c();
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }
        }

        public a(InterfaceC80856x<? super T> interfaceC80856x, AbstractC78335e<Throwable> abstractC78335e, InterfaceC80854v<T> interfaceC80854v) {
            this.f147471d = interfaceC80856x;
            this.f147474g = abstractC78335e;
            this.f147477j = interfaceC80854v;
        }

        /* renamed from: a */
        public void m114254a() {
            EnumC5403c.m25104a(this.f147476i);
            C60987k.m190461b(this.f147471d, this, this.f147473f);
        }

        /* renamed from: b */
        public void m114255b(Throwable th4) {
            EnumC5403c.m25104a(this.f147476i);
            C60987k.m190463d(this.f147471d, th4, this, this.f147473f);
        }

        /* renamed from: c */
        public void m114256c() {
            m114257d();
        }

        /* renamed from: d */
        public void m114257d() {
            if (this.f147472e.getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.f147478k) {
                        this.f147478k = true;
                        this.f147477j.subscribe(this);
                    }
                    if (this.f147472e.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f147476i);
            EnumC5403c.m25104a(this.f147475h);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(this.f147476i.get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            EnumC5403c.m25104a(this.f147475h);
            C60987k.m190461b(this.f147471d, this, this.f147473f);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            EnumC5403c.m25106p(this.f147476i, null);
            this.f147478k = false;
            this.f147474g.onNext(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            C60987k.m190464e(this.f147471d, t14, this, this.f147473f);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25106p(this.f147476i, interfaceC83962c);
        }
    }

    public C38131y2(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super AbstractC80849q<Throwable>, ? extends InterfaceC80854v<?>> interfaceC88525o) {
        super(interfaceC80854v);
        this.f147470e = interfaceC88525o;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        AbstractC78335e<T> abstractC78335eM246071a = C78332b.m246056c().m246071a();
        try {
            InterfaceC80854v<?> interfaceC80854vApply = this.f147470e.apply(abstractC78335eM246071a);
            Objects.requireNonNull(interfaceC80854vApply, "The handler returned a null ObservableSource");
            InterfaceC80854v<?> interfaceC80854v = interfaceC80854vApply;
            a aVar = new a(interfaceC80856x, abstractC78335eM246071a, this.f146232d);
            interfaceC80856x.onSubscribe(aVar);
            interfaceC80854v.subscribe(aVar.f147475h);
            aVar.m114257d();
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
        }
    }
}
