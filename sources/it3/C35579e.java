package it3;

import at3.EnumC5403c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60979c;
import tt3.C74134a;
import ws3.AbstractC80833b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80836d;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableSwitchMapCompletable.java */
/* renamed from: it3.e */
/* loaded from: classes11.dex */
public final class C35579e<T> extends AbstractC80833b {

    /* renamed from: d */
    public final AbstractC80849q<T> f135969d;

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80836d> f135970e;

    /* renamed from: f */
    public final boolean f135971f;

    /* compiled from: ObservableSwitchMapCompletable.java */
    /* renamed from: it3.e$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: k */
        public static final C89813a f135972k = new C89813a(null);

        /* renamed from: d */
        public final InterfaceC80835c f135973d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80836d> f135974e;

        /* renamed from: f */
        public final boolean f135975f;

        /* renamed from: g */
        public final C60979c f135976g = new C60979c();

        /* renamed from: h */
        public final AtomicReference<C89813a> f135977h = new AtomicReference<>();

        /* renamed from: i */
        public volatile boolean f135978i;

        /* renamed from: j */
        public InterfaceC83962c f135979j;

        /* compiled from: ObservableSwitchMapCompletable.java */
        /* renamed from: it3.e$a$a, reason: collision with other inner class name */
        public static final class C89813a extends AtomicReference<InterfaceC83962c> implements InterfaceC80835c {
            private static final long serialVersionUID = -8003404460084760287L;

            /* renamed from: d */
            public final a<?> f135980d;

            public C89813a(a<?> aVar) {
                this.f135980d = aVar;
            }

            /* renamed from: a */
            public void m106223a() {
                EnumC5403c.m25104a(this);
            }

            @Override // ws3.InterfaceC80835c, ws3.InterfaceC80843k
            public void onComplete() {
                this.f135980d.m106221b(this);
            }

            @Override // ws3.InterfaceC80835c
            public void onError(Throwable th4) {
                this.f135980d.m106222c(this, th4);
            }

            @Override // ws3.InterfaceC80835c
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }
        }

        public a(InterfaceC80835c interfaceC80835c, InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, boolean z14) {
            this.f135973d = interfaceC80835c;
            this.f135974e = interfaceC88525o;
            this.f135975f = z14;
        }

        /* renamed from: a */
        public void m106220a() {
            AtomicReference<C89813a> atomicReference = this.f135977h;
            C89813a c89813a = f135972k;
            C89813a andSet = atomicReference.getAndSet(c89813a);
            if (andSet == null || andSet == c89813a) {
                return;
            }
            andSet.m106223a();
        }

        /* renamed from: b */
        public void m106221b(C89813a c89813a) {
            if (C76896e1.m240924a(this.f135977h, c89813a, null) && this.f135978i) {
                this.f135976g.m190440f(this.f135973d);
            }
        }

        /* renamed from: c */
        public void m106222c(C89813a c89813a, Throwable th4) {
            if (!C76896e1.m240924a(this.f135977h, c89813a, null)) {
                C74134a.m233755t(th4);
                return;
            }
            if (this.f135976g.m190437c(th4)) {
                if (this.f135975f) {
                    if (this.f135978i) {
                        this.f135976g.m190440f(this.f135973d);
                    }
                } else {
                    this.f135979j.dispose();
                    m106220a();
                    this.f135976g.m190440f(this.f135973d);
                }
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f135979j.dispose();
            m106220a();
            this.f135976g.m190438d();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f135977h.get() == f135972k;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f135978i = true;
            if (this.f135977h.get() == null) {
                this.f135976g.m190440f(this.f135973d);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f135976g.m190437c(th4)) {
                if (this.f135975f) {
                    onComplete();
                } else {
                    m106220a();
                    this.f135976g.m190440f(this.f135973d);
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            C89813a c89813a;
            try {
                InterfaceC80836d interfaceC80836dApply = this.f135974e.apply(t14);
                Objects.requireNonNull(interfaceC80836dApply, "The mapper returned a null CompletableSource");
                InterfaceC80836d interfaceC80836d = interfaceC80836dApply;
                C89813a c89813a2 = new C89813a(this);
                do {
                    c89813a = this.f135977h.get();
                    if (c89813a == f135972k) {
                        return;
                    }
                } while (!C76896e1.m240924a(this.f135977h, c89813a, c89813a2));
                if (c89813a != null) {
                    c89813a.m106223a();
                }
                interfaceC80836d.mo255785a(c89813a2);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f135979j.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f135979j, interfaceC83962c)) {
                this.f135979j = interfaceC83962c;
                this.f135973d.onSubscribe(this);
            }
        }
    }

    public C35579e(AbstractC80849q<T> abstractC80849q, InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, boolean z14) {
        this.f135969d = abstractC80849q;
        this.f135970e = interfaceC88525o;
        this.f135971f = z14;
    }

    @Override // ws3.AbstractC80833b
    /* renamed from: i */
    public void mo83420i(InterfaceC80835c interfaceC80835c) {
        if (C35582h.m106233a(this.f135969d, this.f135970e, interfaceC80835c)) {
            return;
        }
        this.f135969d.subscribe(new a(interfaceC80835c, this.f135970e, this.f135971f));
    }
}
