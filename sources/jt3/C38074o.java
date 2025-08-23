package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import et3.AbstractC25679t;
import io.reactivex.rxjava3.observers.C35182f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import lt3.C45310a;
import pt3.C60993q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88528r;

/* compiled from: ObservableBufferTimed.java */
/* renamed from: jt3.o */
/* loaded from: classes11.dex */
public final class C38074o<T, U extends Collection<? super T>> extends AbstractC37990a<T, U> {

    /* renamed from: e */
    public final long f146905e;

    /* renamed from: f */
    public final long f146906f;

    /* renamed from: g */
    public final TimeUnit f146907g;

    /* renamed from: h */
    public final AbstractC80857y f146908h;

    /* renamed from: i */
    public final InterfaceC88528r<U> f146909i;

    /* renamed from: j */
    public final int f146910j;

    /* renamed from: k */
    public final boolean f146911k;

    /* compiled from: ObservableBufferTimed.java */
    /* renamed from: jt3.o$a */
    public static final class a<T, U extends Collection<? super T>> extends AbstractC25679t<T, U, U> implements Runnable, InterfaceC83962c {

        /* renamed from: j */
        public final InterfaceC88528r<U> f146912j;

        /* renamed from: k */
        public final long f146913k;

        /* renamed from: l */
        public final TimeUnit f146914l;

        /* renamed from: m */
        public final int f146915m;

        /* renamed from: n */
        public final boolean f146916n;

        /* renamed from: o */
        public final AbstractC80857y.c f146917o;

        /* renamed from: p */
        public U f146918p;

        /* renamed from: q */
        public InterfaceC83962c f146919q;

        /* renamed from: r */
        public InterfaceC83962c f146920r;

        /* renamed from: s */
        public long f146921s;

        /* renamed from: t */
        public long f146922t;

        public a(InterfaceC80856x<? super U> interfaceC80856x, InterfaceC88528r<U> interfaceC88528r, long j14, TimeUnit timeUnit, int i14, boolean z14, AbstractC80857y.c cVar) {
            super(interfaceC80856x, new C45310a());
            this.f146912j = interfaceC88528r;
            this.f146913k = j14;
            this.f146914l = timeUnit;
            this.f146915m = i14;
            this.f146916n = z14;
            this.f146917o = cVar;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f92805g) {
                return;
            }
            this.f92805g = true;
            this.f146920r.dispose();
            this.f146917o.dispose();
            synchronized (this) {
                this.f146918p = null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // et3.AbstractC25679t, pt3.InterfaceC60990n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo76296a(InterfaceC80856x<? super U> interfaceC80856x, U u14) {
            interfaceC80856x.onNext(u14);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f92805g;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            U u14;
            this.f146917o.dispose();
            synchronized (this) {
                u14 = this.f146918p;
                this.f146918p = null;
            }
            if (u14 != null) {
                this.f92804f.offer(u14);
                this.f92806h = true;
                if (m76300e()) {
                    C60993q.m190488c(this.f92804f, this.f92803e, false, this, this);
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            synchronized (this) {
                this.f146918p = null;
            }
            this.f92803e.onError(th4);
            this.f146917o.dispose();
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:43:0x0074
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        @Override // ws3.InterfaceC80856x
        public void onNext(T r8) {
            /*
                r7 = this;
                monitor-enter(r7)
                U extends java.util.Collection<? super T> r0 = r7.f146918p     // Catch: java.lang.Throwable -> L6f
                if (r0 != 0) goto Lb
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L7
                return
            L7:
                r0 = move-exception
                r8 = r0
                r1 = r7
                goto L72
            Lb:
                r0.add(r8)     // Catch: java.lang.Throwable -> L6f
                int r8 = r0.size()     // Catch: java.lang.Throwable -> L6f
                int r1 = r7.f146915m     // Catch: java.lang.Throwable -> L6f
                if (r8 >= r1) goto L18
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L7
                return
            L18:
                r8 = 0
                r7.f146918p = r8     // Catch: java.lang.Throwable -> L6f
                long r1 = r7.f146921s     // Catch: java.lang.Throwable -> L6f
                r3 = 1
                long r1 = r1 + r3
                r7.f146921s = r1     // Catch: java.lang.Throwable -> L6f
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L6f
                boolean r8 = r7.f146916n
                if (r8 == 0) goto L2c
                xs3.c r8 = r7.f146919q
                r8.dispose()
            L2c:
                r8 = 0
                r7.m76302g(r0, r8, r7)
                zs3.r<U extends java.util.Collection<? super T>> r8 = r7.f146912j     // Catch: java.lang.Throwable -> L60
                java.lang.Object r8 = r8.get()     // Catch: java.lang.Throwable -> L60
                java.lang.String r0 = "The buffer supplied is null"
                java.util.Objects.requireNonNull(r8, r0)     // Catch: java.lang.Throwable -> L60
                java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> L60
                monitor-enter(r7)
                r7.f146918p = r8     // Catch: java.lang.Throwable -> L59
                long r0 = r7.f146922t     // Catch: java.lang.Throwable -> L59
                long r0 = r0 + r3
                r7.f146922t = r0     // Catch: java.lang.Throwable -> L59
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L59
                boolean r8 = r7.f146916n
                if (r8 == 0) goto L58
                ws3.y$c r0 = r7.f146917o
                long r2 = r7.f146913k
                java.util.concurrent.TimeUnit r6 = r7.f146914l
                r4 = r2
                r1 = r7
                xs3.c r7 = r0.m255831d(r1, r2, r4, r6)
                r1.f146919q = r7
            L58:
                return
            L59:
                r0 = move-exception
                r1 = r7
            L5b:
                r7 = r0
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L5e
                throw r7
            L5e:
                r0 = move-exception
                goto L5b
            L60:
                r0 = move-exception
                r1 = r7
                r7 = r0
                ys3.C86095a.m270326b(r7)
                ws3.x<? super V> r8 = r1.f92803e
                r8.onError(r7)
                r1.dispose()
                return
            L6f:
                r0 = move-exception
                r1 = r7
            L71:
                r8 = r0
            L72:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L74
                throw r8
            L74:
                r0 = move-exception
                goto L71
            */
            throw new UnsupportedOperationException("Method not decompiled: jt3.C38074o.a.onNext(java.lang.Object):void");
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146920r, interfaceC83962c)) {
                this.f146920r = interfaceC83962c;
                try {
                    U u14 = this.f146912j.get();
                    Objects.requireNonNull(u14, "The buffer supplied is null");
                    this.f146918p = u14;
                    this.f92803e.onSubscribe(this);
                    AbstractC80857y.c cVar = this.f146917o;
                    long j14 = this.f146913k;
                    this.f146919q = cVar.m255831d(this, j14, j14, this.f146914l);
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    interfaceC83962c.dispose();
                    EnumC5404d.m25115r(th4, this.f92803e);
                    this.f146917o.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U u14 = this.f146912j.get();
                Objects.requireNonNull(u14, "The bufferSupplier returned a null buffer");
                U u15 = u14;
                synchronized (this) {
                    U u16 = this.f146918p;
                    if (u16 != null && this.f146921s == this.f146922t) {
                        this.f146918p = u15;
                        m76302g(u16, false, this);
                    }
                }
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                dispose();
                this.f92803e.onError(th4);
            }
        }
    }

    /* compiled from: ObservableBufferTimed.java */
    /* renamed from: jt3.o$b */
    public static final class b<T, U extends Collection<? super T>> extends AbstractC25679t<T, U, U> implements Runnable, InterfaceC83962c {

        /* renamed from: j */
        public final InterfaceC88528r<U> f146923j;

        /* renamed from: k */
        public final long f146924k;

        /* renamed from: l */
        public final TimeUnit f146925l;

        /* renamed from: m */
        public final AbstractC80857y f146926m;

        /* renamed from: n */
        public InterfaceC83962c f146927n;

        /* renamed from: o */
        public U f146928o;

        /* renamed from: p */
        public final AtomicReference<InterfaceC83962c> f146929p;

        public b(InterfaceC80856x<? super U> interfaceC80856x, InterfaceC88528r<U> interfaceC88528r, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
            super(interfaceC80856x, new C45310a());
            this.f146929p = new AtomicReference<>();
            this.f146923j = interfaceC88528r;
            this.f146924k = j14;
            this.f146925l = timeUnit;
            this.f146926m = abstractC80857y;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f146929p);
            this.f146927n.dispose();
        }

        @Override // et3.AbstractC25679t, pt3.InterfaceC60990n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo76296a(InterfaceC80856x<? super U> interfaceC80856x, U u14) {
            this.f92803e.onNext(u14);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146929p.get() == EnumC5403c.DISPOSED;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            U u14;
            synchronized (this) {
                u14 = this.f146928o;
                this.f146928o = null;
            }
            if (u14 != null) {
                this.f92804f.offer(u14);
                this.f92806h = true;
                if (m76300e()) {
                    C60993q.m190488c(this.f92804f, this.f92803e, false, null, this);
                }
            }
            EnumC5403c.m25104a(this.f146929p);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            synchronized (this) {
                this.f146928o = null;
            }
            this.f92803e.onError(th4);
            EnumC5403c.m25104a(this.f146929p);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            synchronized (this) {
                try {
                    U u14 = this.f146928o;
                    if (u14 == null) {
                        return;
                    }
                    u14.add(t14);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146927n, interfaceC83962c)) {
                this.f146927n = interfaceC83962c;
                try {
                    U u14 = this.f146923j.get();
                    Objects.requireNonNull(u14, "The buffer supplied is null");
                    this.f146928o = u14;
                    this.f92803e.onSubscribe(this);
                    if (EnumC5403c.m25105b(this.f146929p.get())) {
                        return;
                    }
                    AbstractC80857y abstractC80857y = this.f146926m;
                    long j14 = this.f146924k;
                    EnumC5403c.m25108r(this.f146929p, abstractC80857y.mo166884g(this, j14, j14, this.f146925l));
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    dispose();
                    EnumC5404d.m25115r(th4, this.f92803e);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            U u14;
            try {
                U u15 = this.f146923j.get();
                Objects.requireNonNull(u15, "The bufferSupplier returned a null buffer");
                U u16 = u15;
                synchronized (this) {
                    try {
                        u14 = this.f146928o;
                        if (u14 != null) {
                            this.f146928o = u16;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (u14 == null) {
                    EnumC5403c.m25104a(this.f146929p);
                } else {
                    m76301f(u14, false, this);
                }
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                this.f92803e.onError(th5);
                dispose();
            }
        }
    }

    /* compiled from: ObservableBufferTimed.java */
    /* renamed from: jt3.o$c */
    public static final class c<T, U extends Collection<? super T>> extends AbstractC25679t<T, U, U> implements Runnable, InterfaceC83962c {

        /* renamed from: j */
        public final InterfaceC88528r<U> f146930j;

        /* renamed from: k */
        public final long f146931k;

        /* renamed from: l */
        public final long f146932l;

        /* renamed from: m */
        public final TimeUnit f146933m;

        /* renamed from: n */
        public final AbstractC80857y.c f146934n;

        /* renamed from: o */
        public final List<U> f146935o;

        /* renamed from: p */
        public InterfaceC83962c f146936p;

        /* compiled from: ObservableBufferTimed.java */
        /* renamed from: jt3.o$c$a */
        public final class a implements Runnable {

            /* renamed from: d */
            public final U f146937d;

            public a(U u14) {
                this.f146937d = u14;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.f146935o.remove(this.f146937d);
                }
                c cVar = c.this;
                cVar.m76302g(this.f146937d, false, cVar.f146934n);
            }
        }

        /* compiled from: ObservableBufferTimed.java */
        /* renamed from: jt3.o$c$b */
        public final class b implements Runnable {

            /* renamed from: d */
            public final U f146939d;

            public b(U u14) {
                this.f146939d = u14;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.f146935o.remove(this.f146939d);
                }
                c cVar = c.this;
                cVar.m76302g(this.f146939d, false, cVar.f146934n);
            }
        }

        public c(InterfaceC80856x<? super U> interfaceC80856x, InterfaceC88528r<U> interfaceC88528r, long j14, long j15, TimeUnit timeUnit, AbstractC80857y.c cVar) {
            super(interfaceC80856x, new C45310a());
            this.f146930j = interfaceC88528r;
            this.f146931k = j14;
            this.f146932l = j15;
            this.f146933m = timeUnit;
            this.f146934n = cVar;
            this.f146935o = new LinkedList();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f92805g) {
                return;
            }
            this.f92805g = true;
            m114119o();
            this.f146936p.dispose();
            this.f146934n.dispose();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // et3.AbstractC25679t, pt3.InterfaceC60990n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo76296a(InterfaceC80856x<? super U> interfaceC80856x, U u14) {
            interfaceC80856x.onNext(u14);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f92805g;
        }

        /* renamed from: o */
        public void m114119o() {
            synchronized (this) {
                this.f146935o.clear();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f146935o);
                this.f146935o.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f92804f.offer((Collection) it.next());
            }
            this.f92806h = true;
            if (m76300e()) {
                C60993q.m190488c(this.f92804f, this.f92803e, false, this.f146934n, this);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f92806h = true;
            m114119o();
            this.f92803e.onError(th4);
            this.f146934n.dispose();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            synchronized (this) {
                try {
                    Iterator<U> it = this.f146935o.iterator();
                    while (it.hasNext()) {
                        it.next().add(t14);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146936p, interfaceC83962c)) {
                this.f146936p = interfaceC83962c;
                try {
                    U u14 = this.f146930j.get();
                    Objects.requireNonNull(u14, "The buffer supplied is null");
                    U u15 = u14;
                    this.f146935o.add(u15);
                    this.f92803e.onSubscribe(this);
                    AbstractC80857y.c cVar = this.f146934n;
                    long j14 = this.f146932l;
                    cVar.m255831d(this, j14, j14, this.f146933m);
                    this.f146934n.mo84793c(new b(u15), this.f146931k, this.f146933m);
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    interfaceC83962c.dispose();
                    EnumC5404d.m25115r(th4, this.f92803e);
                    this.f146934n.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f92805g) {
                return;
            }
            try {
                U u14 = this.f146930j.get();
                Objects.requireNonNull(u14, "The bufferSupplier returned a null buffer");
                U u15 = u14;
                synchronized (this) {
                    try {
                        if (this.f92805g) {
                            return;
                        }
                        this.f146935o.add(u15);
                        this.f146934n.mo84793c(new a(u15), this.f146931k, this.f146933m);
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                this.f92803e.onError(th5);
                dispose();
            }
        }
    }

    public C38074o(InterfaceC80854v<T> interfaceC80854v, long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC88528r<U> interfaceC88528r, int i14, boolean z14) {
        super(interfaceC80854v);
        this.f146905e = j14;
        this.f146906f = j15;
        this.f146907g = timeUnit;
        this.f146908h = abstractC80857y;
        this.f146909i = interfaceC88528r;
        this.f146910j = i14;
        this.f146911k = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super U> interfaceC80856x) {
        if (this.f146905e == this.f146906f && this.f146910j == Integer.MAX_VALUE) {
            this.f146232d.subscribe(new b(new C35182f(interfaceC80856x), this.f146909i, this.f146905e, this.f146907g, this.f146908h));
            return;
        }
        AbstractC80857y.c cVarMo84788c = this.f146908h.mo84788c();
        if (this.f146905e == this.f146906f) {
            this.f146232d.subscribe(new a(new C35182f(interfaceC80856x), this.f146909i, this.f146905e, this.f146907g, this.f146910j, this.f146911k, cVarMo84788c));
        } else {
            this.f146232d.subscribe(new c(new C35182f(interfaceC80856x), this.f146909i, this.f146905e, this.f146906f, this.f146907g, cVarMo84788c));
        }
    }
}
