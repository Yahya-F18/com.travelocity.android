package it3;

import at3.EnumC5403c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60979c;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableSwitchMapSingle.java */
/* renamed from: it3.g */
/* loaded from: classes11.dex */
public final class C35581g<T, R> extends AbstractC80849q<R> {

    /* renamed from: d */
    public final AbstractC80849q<T> f135995d;

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> f135996e;

    /* renamed from: f */
    public final boolean f135997f;

    /* compiled from: ObservableSwitchMapSingle.java */
    /* renamed from: it3.g$a */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: l */
        public static final C89815a<Object> f135998l = new C89815a<>(null);
        private static final long serialVersionUID = -5402190102429853762L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f135999d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> f136000e;

        /* renamed from: f */
        public final boolean f136001f;

        /* renamed from: g */
        public final C60979c f136002g = new C60979c();

        /* renamed from: h */
        public final AtomicReference<C89815a<R>> f136003h = new AtomicReference<>();

        /* renamed from: i */
        public InterfaceC83962c f136004i;

        /* renamed from: j */
        public volatile boolean f136005j;

        /* renamed from: k */
        public volatile boolean f136006k;

        /* compiled from: ObservableSwitchMapSingle.java */
        /* renamed from: it3.g$a$a, reason: collision with other inner class name */
        public static final class C89815a<R> extends AtomicReference<InterfaceC83962c> implements InterfaceC80832a0<R> {
            private static final long serialVersionUID = 8042919737683345351L;

            /* renamed from: d */
            public final a<?, R> f136007d;

            /* renamed from: e */
            public volatile R f136008e;

            public C89815a(a<?, R> aVar) {
                this.f136007d = aVar;
            }

            /* renamed from: a */
            public void m106232a() {
                EnumC5403c.m25104a(this);
            }

            @Override // ws3.InterfaceC80832a0
            public void onError(Throwable th4) {
                this.f136007d.m106231c(this, th4);
            }

            @Override // ws3.InterfaceC80832a0
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }

            @Override // ws3.InterfaceC80832a0
            public void onSuccess(R r14) {
                this.f136008e = r14;
                this.f136007d.m106230b();
            }
        }

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o, boolean z14) {
            this.f135999d = interfaceC80856x;
            this.f136000e = interfaceC88525o;
            this.f136001f = z14;
        }

        /* renamed from: a */
        public void m106229a() {
            AtomicReference<C89815a<R>> atomicReference = this.f136003h;
            C89815a<Object> c89815a = f135998l;
            C89815a<Object> c89815a2 = (C89815a) atomicReference.getAndSet(c89815a);
            if (c89815a2 == null || c89815a2 == c89815a) {
                return;
            }
            c89815a2.m106232a();
        }

        /* renamed from: b */
        public void m106230b() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC80856x<? super R> interfaceC80856x = this.f135999d;
            C60979c c60979c = this.f136002g;
            AtomicReference<C89815a<R>> atomicReference = this.f136003h;
            int iAddAndGet = 1;
            while (!this.f136006k) {
                if (c60979c.get() != null && !this.f136001f) {
                    c60979c.m190441g(interfaceC80856x);
                    return;
                }
                boolean z14 = this.f136005j;
                C89815a<R> c89815a = atomicReference.get();
                boolean z15 = c89815a == null;
                if (z14 && z15) {
                    c60979c.m190441g(interfaceC80856x);
                    return;
                } else if (z15 || c89815a.f136008e == null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    C76896e1.m240924a(atomicReference, c89815a, null);
                    interfaceC80856x.onNext(c89815a.f136008e);
                }
            }
        }

        /* renamed from: c */
        public void m106231c(C89815a<R> c89815a, Throwable th4) {
            if (!C76896e1.m240924a(this.f136003h, c89815a, null)) {
                C74134a.m233755t(th4);
            } else if (this.f136002g.m190437c(th4)) {
                if (!this.f136001f) {
                    this.f136004i.dispose();
                    m106229a();
                }
                m106230b();
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f136006k = true;
            this.f136004i.dispose();
            m106229a();
            this.f136002g.m190438d();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f136006k;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f136005j = true;
            m106230b();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f136002g.m190437c(th4)) {
                if (!this.f136001f) {
                    m106229a();
                }
                this.f136005j = true;
                m106230b();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            C89815a<R> c89815a;
            C89815a<R> c89815a2 = this.f136003h.get();
            if (c89815a2 != null) {
                c89815a2.m106232a();
            }
            try {
                InterfaceC80834b0<? extends R> interfaceC80834b0Apply = this.f136000e.apply(t14);
                Objects.requireNonNull(interfaceC80834b0Apply, "The mapper returned a null SingleSource");
                InterfaceC80834b0<? extends R> interfaceC80834b0 = interfaceC80834b0Apply;
                C89815a c89815a3 = new C89815a(this);
                do {
                    c89815a = this.f136003h.get();
                    if (c89815a == f135998l) {
                        return;
                    }
                } while (!C76896e1.m240924a(this.f136003h, c89815a, c89815a3));
                interfaceC80834b0.mo255791a(c89815a3);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f136004i.dispose();
                this.f136003h.getAndSet(f135998l);
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f136004i, interfaceC83962c)) {
                this.f136004i = interfaceC83962c;
                this.f135999d.onSubscribe(this);
            }
        }
    }

    public C35581g(AbstractC80849q<T> abstractC80849q, InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o, boolean z14) {
        this.f135995d = abstractC80849q;
        this.f135996e = interfaceC88525o;
        this.f135997f = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        if (C35582h.m106235c(this.f135995d, this.f135996e, interfaceC80856x)) {
            return;
        }
        this.f135995d.subscribe(new a(interfaceC80856x, this.f135996e, this.f135997f));
    }
}
