package jt3;

import at3.EnumC5403c;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60979c;
import st3.C69718i;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ObservableBufferBoundary.java */
/* renamed from: jt3.m */
/* loaded from: classes11.dex */
public final class C38062m<T, U extends Collection<? super T>, Open, Close> extends AbstractC37990a<T, U> {

    /* renamed from: e */
    public final InterfaceC88528r<U> f146736e;

    /* renamed from: f */
    public final InterfaceC80854v<? extends Open> f146737f;

    /* renamed from: g */
    public final InterfaceC88525o<? super Open, ? extends InterfaceC80854v<? extends Close>> f146738g;

    /* compiled from: ObservableBufferBoundary.java */
    /* renamed from: jt3.m$a */
    public static final class a<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -8466418554264089604L;

        /* renamed from: d */
        public final InterfaceC80856x<? super C> f146739d;

        /* renamed from: e */
        public final InterfaceC88528r<C> f146740e;

        /* renamed from: f */
        public final InterfaceC80854v<? extends Open> f146741f;

        /* renamed from: g */
        public final InterfaceC88525o<? super Open, ? extends InterfaceC80854v<? extends Close>> f146742g;

        /* renamed from: k */
        public volatile boolean f146746k;

        /* renamed from: m */
        public volatile boolean f146748m;

        /* renamed from: n */
        public long f146749n;

        /* renamed from: l */
        public final C69718i<C> f146747l = new C69718i<>(AbstractC80849q.bufferSize());

        /* renamed from: h */
        public final C83961b f146743h = new C83961b();

        /* renamed from: i */
        public final AtomicReference<InterfaceC83962c> f146744i = new AtomicReference<>();

        /* renamed from: o */
        public Map<Long, C> f146750o = new LinkedHashMap();

        /* renamed from: j */
        public final C60979c f146745j = new C60979c();

        /* compiled from: ObservableBufferBoundary.java */
        /* renamed from: jt3.m$a$a, reason: collision with other inner class name */
        public static final class C89861a<Open> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<Open>, InterfaceC83962c {
            private static final long serialVersionUID = -8498650778633225126L;

            /* renamed from: d */
            public final a<?, ?, Open, ?> f146751d;

            public C89861a(a<?, ?, Open, ?> aVar) {
                this.f146751d = aVar;
            }

            @Override // xs3.InterfaceC83962c
            public void dispose() {
                EnumC5403c.m25104a(this);
            }

            @Override // xs3.InterfaceC83962c
            public boolean isDisposed() {
                return get() == EnumC5403c.DISPOSED;
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                lazySet(EnumC5403c.DISPOSED);
                this.f146751d.m114081e(this);
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
                lazySet(EnumC5403c.DISPOSED);
                this.f146751d.m114077a(this, th4);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Open open) {
                this.f146751d.m114080d(open);
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }
        }

        public a(InterfaceC80856x<? super C> interfaceC80856x, InterfaceC80854v<? extends Open> interfaceC80854v, InterfaceC88525o<? super Open, ? extends InterfaceC80854v<? extends Close>> interfaceC88525o, InterfaceC88528r<C> interfaceC88528r) {
            this.f146739d = interfaceC80856x;
            this.f146740e = interfaceC88528r;
            this.f146741f = interfaceC80854v;
            this.f146742g = interfaceC88525o;
        }

        /* renamed from: a */
        public void m114077a(InterfaceC83962c interfaceC83962c, Throwable th4) {
            EnumC5403c.m25104a(this.f146744i);
            this.f146743h.mo25120c(interfaceC83962c);
            onError(th4);
        }

        /* renamed from: b */
        public void m114078b(b<T, C> bVar, long j14) {
            boolean z14;
            this.f146743h.mo25120c(bVar);
            if (this.f146743h.m264284g() == 0) {
                EnumC5403c.m25104a(this.f146744i);
                z14 = true;
            } else {
                z14 = false;
            }
            synchronized (this) {
                try {
                    Map<Long, C> map = this.f146750o;
                    if (map == null) {
                        return;
                    }
                    this.f146747l.offer(map.remove(Long.valueOf(j14)));
                    if (z14) {
                        this.f146746k = true;
                    }
                    m114079c();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        /* renamed from: c */
        public void m114079c() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC80856x<? super C> interfaceC80856x = this.f146739d;
            C69718i<C> c69718i = this.f146747l;
            int iAddAndGet = 1;
            while (!this.f146748m) {
                boolean z14 = this.f146746k;
                if (z14 && this.f146745j.get() != null) {
                    c69718i.clear();
                    this.f146745j.m190441g(interfaceC80856x);
                    return;
                }
                C cPoll = c69718i.poll();
                boolean z15 = cPoll == null;
                if (z14 && z15) {
                    interfaceC80856x.onComplete();
                    return;
                } else if (z15) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    interfaceC80856x.onNext(cPoll);
                }
            }
            c69718i.clear();
        }

        /* renamed from: d */
        public void m114080d(Open open) {
            try {
                C c14 = this.f146740e.get();
                Objects.requireNonNull(c14, "The bufferSupplier returned a null Collection");
                C c15 = c14;
                InterfaceC80854v<? extends Close> interfaceC80854vApply = this.f146742g.apply(open);
                Objects.requireNonNull(interfaceC80854vApply, "The bufferClose returned a null ObservableSource");
                InterfaceC80854v<? extends Close> interfaceC80854v = interfaceC80854vApply;
                long j14 = this.f146749n;
                this.f146749n = 1 + j14;
                synchronized (this) {
                    try {
                        Map<Long, C> map = this.f146750o;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j14), c15);
                        b bVar = new b(this, j14);
                        this.f146743h.mo25118a(bVar);
                        interfaceC80854v.subscribe(bVar);
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                EnumC5403c.m25104a(this.f146744i);
                onError(th5);
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (EnumC5403c.m25104a(this.f146744i)) {
                this.f146748m = true;
                this.f146743h.dispose();
                synchronized (this) {
                    this.f146750o = null;
                }
                if (getAndIncrement() != 0) {
                    this.f146747l.clear();
                }
            }
        }

        /* renamed from: e */
        public void m114081e(C89861a<Open> c89861a) {
            this.f146743h.mo25120c(c89861a);
            if (this.f146743h.m264284g() == 0) {
                EnumC5403c.m25104a(this.f146744i);
                this.f146746k = true;
                m114079c();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(this.f146744i.get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146743h.dispose();
            synchronized (this) {
                try {
                    Map<Long, C> map = this.f146750o;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
                    while (it.hasNext()) {
                        this.f146747l.offer(it.next());
                    }
                    this.f146750o = null;
                    this.f146746k = true;
                    m114079c();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146745j.m190437c(th4)) {
                this.f146743h.dispose();
                synchronized (this) {
                    this.f146750o = null;
                }
                this.f146746k = true;
                m114079c();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            synchronized (this) {
                try {
                    Map<Long, C> map = this.f146750o;
                    if (map == null) {
                        return;
                    }
                    Iterator<C> it = map.values().iterator();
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
            if (EnumC5403c.m25109s(this.f146744i, interfaceC83962c)) {
                C89861a c89861a = new C89861a(this);
                this.f146743h.mo25118a(c89861a);
                this.f146741f.subscribe(c89861a);
            }
        }
    }

    /* compiled from: ObservableBufferBoundary.java */
    /* renamed from: jt3.m$b */
    public static final class b<T, C extends Collection<? super T>> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<Object>, InterfaceC83962c {
        private static final long serialVersionUID = -8498650778633225126L;

        /* renamed from: d */
        public final a<T, C, ?, ?> f146752d;

        /* renamed from: e */
        public final long f146753e;

        public b(a<T, C, ?, ?> aVar, long j14) {
            this.f146752d = aVar;
            this.f146753e = j14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get() == EnumC5403c.DISPOSED;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            InterfaceC83962c interfaceC83962c = get();
            EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
            if (interfaceC83962c != enumC5403c) {
                lazySet(enumC5403c);
                this.f146752d.m114078b(this, this.f146753e);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            InterfaceC83962c interfaceC83962c = get();
            EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
            if (interfaceC83962c == enumC5403c) {
                C74134a.m233755t(th4);
            } else {
                lazySet(enumC5403c);
                this.f146752d.m114077a(this, th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Object obj) {
            InterfaceC83962c interfaceC83962c = get();
            EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
            if (interfaceC83962c != enumC5403c) {
                lazySet(enumC5403c);
                interfaceC83962c.dispose();
                this.f146752d.m114078b(this, this.f146753e);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }
    }

    public C38062m(InterfaceC80854v<T> interfaceC80854v, InterfaceC80854v<? extends Open> interfaceC80854v2, InterfaceC88525o<? super Open, ? extends InterfaceC80854v<? extends Close>> interfaceC88525o, InterfaceC88528r<U> interfaceC88528r) {
        super(interfaceC80854v);
        this.f146737f = interfaceC80854v2;
        this.f146738g = interfaceC88525o;
        this.f146736e = interfaceC88528r;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super U> interfaceC80856x) {
        a aVar = new a(interfaceC80856x, this.f146737f, this.f146738g, this.f146736e);
        interfaceC80856x.onSubscribe(aVar);
        this.f146232d.subscribe(aVar);
    }
}
