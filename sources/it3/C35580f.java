package it3;

import at3.EnumC5403c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60979c;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80844l;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableSwitchMapMaybe.java */
/* renamed from: it3.f */
/* loaded from: classes11.dex */
public final class C35580f<T, R> extends AbstractC80849q<R> {

    /* renamed from: d */
    public final AbstractC80849q<T> f135981d;

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> f135982e;

    /* renamed from: f */
    public final boolean f135983f;

    /* compiled from: ObservableSwitchMapMaybe.java */
    /* renamed from: it3.f$a */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: l */
        public static final C89814a<Object> f135984l = new C89814a<>(null);
        private static final long serialVersionUID = -5402190102429853762L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f135985d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> f135986e;

        /* renamed from: f */
        public final boolean f135987f;

        /* renamed from: g */
        public final C60979c f135988g = new C60979c();

        /* renamed from: h */
        public final AtomicReference<C89814a<R>> f135989h = new AtomicReference<>();

        /* renamed from: i */
        public InterfaceC83962c f135990i;

        /* renamed from: j */
        public volatile boolean f135991j;

        /* renamed from: k */
        public volatile boolean f135992k;

        /* compiled from: ObservableSwitchMapMaybe.java */
        /* renamed from: it3.f$a$a, reason: collision with other inner class name */
        public static final class C89814a<R> extends AtomicReference<InterfaceC83962c> implements InterfaceC80843k<R> {
            private static final long serialVersionUID = 8042919737683345351L;

            /* renamed from: d */
            public final a<?, R> f135993d;

            /* renamed from: e */
            public volatile R f135994e;

            public C89814a(a<?, R> aVar) {
                this.f135993d = aVar;
            }

            /* renamed from: a */
            public void m106228a() {
                EnumC5403c.m25104a(this);
            }

            @Override // ws3.InterfaceC80843k
            public void onComplete() {
                this.f135993d.m106226c(this);
            }

            @Override // ws3.InterfaceC80843k
            public void onError(Throwable th4) {
                this.f135993d.m106227d(this, th4);
            }

            @Override // ws3.InterfaceC80843k
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }

            @Override // ws3.InterfaceC80843k
            public void onSuccess(R r14) {
                this.f135994e = r14;
                this.f135993d.m106225b();
            }
        }

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, boolean z14) {
            this.f135985d = interfaceC80856x;
            this.f135986e = interfaceC88525o;
            this.f135987f = z14;
        }

        /* renamed from: a */
        public void m106224a() {
            AtomicReference<C89814a<R>> atomicReference = this.f135989h;
            C89814a<Object> c89814a = f135984l;
            C89814a<Object> c89814a2 = (C89814a) atomicReference.getAndSet(c89814a);
            if (c89814a2 == null || c89814a2 == c89814a) {
                return;
            }
            c89814a2.m106228a();
        }

        /* renamed from: b */
        public void m106225b() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC80856x<? super R> interfaceC80856x = this.f135985d;
            C60979c c60979c = this.f135988g;
            AtomicReference<C89814a<R>> atomicReference = this.f135989h;
            int iAddAndGet = 1;
            while (!this.f135992k) {
                if (c60979c.get() != null && !this.f135987f) {
                    c60979c.m190441g(interfaceC80856x);
                    return;
                }
                boolean z14 = this.f135991j;
                C89814a<R> c89814a = atomicReference.get();
                boolean z15 = c89814a == null;
                if (z14 && z15) {
                    c60979c.m190441g(interfaceC80856x);
                    return;
                } else if (z15 || c89814a.f135994e == null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    C76896e1.m240924a(atomicReference, c89814a, null);
                    interfaceC80856x.onNext(c89814a.f135994e);
                }
            }
        }

        /* renamed from: c */
        public void m106226c(C89814a<R> c89814a) {
            if (C76896e1.m240924a(this.f135989h, c89814a, null)) {
                m106225b();
            }
        }

        /* renamed from: d */
        public void m106227d(C89814a<R> c89814a, Throwable th4) {
            if (!C76896e1.m240924a(this.f135989h, c89814a, null)) {
                C74134a.m233755t(th4);
            } else if (this.f135988g.m190437c(th4)) {
                if (!this.f135987f) {
                    this.f135990i.dispose();
                    m106224a();
                }
                m106225b();
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f135992k = true;
            this.f135990i.dispose();
            m106224a();
            this.f135988g.m190438d();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f135992k;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f135991j = true;
            m106225b();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f135988g.m190437c(th4)) {
                if (!this.f135987f) {
                    m106224a();
                }
                this.f135991j = true;
                m106225b();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            C89814a<R> c89814a;
            C89814a<R> c89814a2 = this.f135989h.get();
            if (c89814a2 != null) {
                c89814a2.m106228a();
            }
            try {
                InterfaceC80844l<? extends R> interfaceC80844lApply = this.f135986e.apply(t14);
                Objects.requireNonNull(interfaceC80844lApply, "The mapper returned a null MaybeSource");
                InterfaceC80844l<? extends R> interfaceC80844l = interfaceC80844lApply;
                C89814a c89814a3 = new C89814a(this);
                do {
                    c89814a = this.f135989h.get();
                    if (c89814a == f135984l) {
                        return;
                    }
                } while (!C76896e1.m240924a(this.f135989h, c89814a, c89814a3));
                interfaceC80844l.mo255813a(c89814a3);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f135990i.dispose();
                this.f135989h.getAndSet(f135984l);
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f135990i, interfaceC83962c)) {
                this.f135990i = interfaceC83962c;
                this.f135985d.onSubscribe(this);
            }
        }
    }

    public C35580f(AbstractC80849q<T> abstractC80849q, InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, boolean z14) {
        this.f135981d = abstractC80849q;
        this.f135982e = interfaceC88525o;
        this.f135983f = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        if (C35582h.m106234b(this.f135981d, this.f135982e, interfaceC80856x)) {
            return;
        }
        this.f135981d.subscribe(new a(interfaceC80856x, this.f135982e, this.f135983f));
    }
}
