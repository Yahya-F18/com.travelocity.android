package it3;

import at3.EnumC5403c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60979c;
import pt3.EnumC60985i;
import st3.InterfaceC69716g;
import ws3.AbstractC80833b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80836d;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableConcatMapCompletable.java */
/* renamed from: it3.b */
/* loaded from: classes11.dex */
public final class C35576b<T> extends AbstractC80833b {

    /* renamed from: d */
    public final AbstractC80849q<T> f135940d;

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80836d> f135941e;

    /* renamed from: f */
    public final EnumC60985i f135942f;

    /* renamed from: g */
    public final int f135943g;

    /* compiled from: ObservableConcatMapCompletable.java */
    /* renamed from: it3.b$a */
    public static final class a<T> extends AbstractC35575a<T> {
        private static final long serialVersionUID = 3610901111000061034L;

        /* renamed from: k */
        public final InterfaceC80835c f135944k;

        /* renamed from: l */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80836d> f135945l;

        /* renamed from: m */
        public final C89810a f135946m;

        /* renamed from: n */
        public volatile boolean f135947n;

        /* compiled from: ObservableConcatMapCompletable.java */
        /* renamed from: it3.b$a$a, reason: collision with other inner class name */
        public static final class C89810a extends AtomicReference<InterfaceC83962c> implements InterfaceC80835c {
            private static final long serialVersionUID = 5638352172918776687L;

            /* renamed from: d */
            public final a<?> f135948d;

            public C89810a(a<?> aVar) {
                this.f135948d = aVar;
            }

            /* renamed from: a */
            public void m106212a() {
                EnumC5403c.m25104a(this);
            }

            @Override // ws3.InterfaceC80835c, ws3.InterfaceC80843k
            public void onComplete() {
                this.f135948d.m106210e();
            }

            @Override // ws3.InterfaceC80835c
            public void onError(Throwable th4) {
                this.f135948d.m106211f(th4);
            }

            @Override // ws3.InterfaceC80835c
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25106p(this, interfaceC83962c);
            }
        }

        public a(InterfaceC80835c interfaceC80835c, InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, EnumC60985i enumC60985i, int i14) {
            super(i14, enumC60985i);
            this.f135944k = interfaceC80835c;
            this.f135945l = interfaceC88525o;
            this.f135946m = new C89810a(this);
        }

        @Override // it3.AbstractC35575a
        /* renamed from: b */
        public void mo106207b() {
            this.f135946m.m106212a();
        }

        @Override // it3.AbstractC35575a
        /* renamed from: c */
        public void mo106208c() {
            InterfaceC80836d interfaceC80836d;
            boolean z14;
            if (getAndIncrement() != 0) {
                return;
            }
            C60979c c60979c = this.f135933d;
            EnumC60985i enumC60985i = this.f135935f;
            InterfaceC69716g<T> interfaceC69716g = this.f135936g;
            while (!this.f135939j) {
                if (c60979c.get() != null && (enumC60985i == EnumC60985i.IMMEDIATE || (enumC60985i == EnumC60985i.BOUNDARY && !this.f135947n))) {
                    this.f135939j = true;
                    interfaceC69716g.clear();
                    c60979c.m190440f(this.f135944k);
                    return;
                }
                if (!this.f135947n) {
                    boolean z15 = this.f135938i;
                    try {
                        T tPoll = interfaceC69716g.poll();
                        if (tPoll != null) {
                            InterfaceC80836d interfaceC80836dApply = this.f135945l.apply(tPoll);
                            Objects.requireNonNull(interfaceC80836dApply, "The mapper returned a null CompletableSource");
                            interfaceC80836d = interfaceC80836dApply;
                            z14 = false;
                        } else {
                            interfaceC80836d = null;
                            z14 = true;
                        }
                        if (z15 && z14) {
                            this.f135939j = true;
                            c60979c.m190440f(this.f135944k);
                            return;
                        } else if (!z14) {
                            this.f135947n = true;
                            interfaceC80836d.mo255785a(this.f135946m);
                        }
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        this.f135939j = true;
                        interfaceC69716g.clear();
                        this.f135937h.dispose();
                        c60979c.m190437c(th4);
                        c60979c.m190440f(this.f135944k);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            interfaceC69716g.clear();
        }

        @Override // it3.AbstractC35575a
        /* renamed from: d */
        public void mo106209d() {
            this.f135944k.onSubscribe(this);
        }

        /* renamed from: e */
        public void m106210e() {
            this.f135947n = false;
            mo106208c();
        }

        /* renamed from: f */
        public void m106211f(Throwable th4) {
            if (this.f135933d.m190437c(th4)) {
                if (this.f135935f != EnumC60985i.END) {
                    this.f135937h.dispose();
                }
                this.f135947n = false;
                mo106208c();
            }
        }
    }

    public C35576b(AbstractC80849q<T> abstractC80849q, InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, EnumC60985i enumC60985i, int i14) {
        this.f135940d = abstractC80849q;
        this.f135941e = interfaceC88525o;
        this.f135942f = enumC60985i;
        this.f135943g = i14;
    }

    @Override // ws3.AbstractC80833b
    /* renamed from: i */
    public void mo83420i(InterfaceC80835c interfaceC80835c) {
        if (C35582h.m106233a(this.f135940d, this.f135941e, interfaceC80835c)) {
            return;
        }
        this.f135940d.subscribe(new a(interfaceC80835c, this.f135941e, this.f135942f, this.f135943g));
    }
}
