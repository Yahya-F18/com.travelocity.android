package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import rt3.AbstractC65980b;
import st3.C69718i;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableGroupBy.java */
/* renamed from: jt3.m1 */
/* loaded from: classes11.dex */
public final class C38064m1<T, K, V> extends AbstractC37990a<T, AbstractC65980b<K, V>> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends K> f146760e;

    /* renamed from: f */
    public final InterfaceC88525o<? super T, ? extends V> f146761f;

    /* renamed from: g */
    public final int f146762g;

    /* renamed from: h */
    public final boolean f146763h;

    /* compiled from: ObservableGroupBy.java */
    /* renamed from: jt3.m1$a */
    public static final class a<T, K, V> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: l */
        public static final Object f146764l = new Object();
        private static final long serialVersionUID = -3688291656102519502L;

        /* renamed from: d */
        public final InterfaceC80856x<? super AbstractC65980b<K, V>> f146765d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends K> f146766e;

        /* renamed from: f */
        public final InterfaceC88525o<? super T, ? extends V> f146767f;

        /* renamed from: g */
        public final int f146768g;

        /* renamed from: h */
        public final boolean f146769h;

        /* renamed from: j */
        public InterfaceC83962c f146771j;

        /* renamed from: k */
        public final AtomicBoolean f146772k = new AtomicBoolean();

        /* renamed from: i */
        public final Map<Object, b<K, V>> f146770i = new ConcurrentHashMap();

        public a(InterfaceC80856x<? super AbstractC65980b<K, V>> interfaceC80856x, InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2, int i14, boolean z14) {
            this.f146765d = interfaceC80856x;
            this.f146766e = interfaceC88525o;
            this.f146767f = interfaceC88525o2;
            this.f146768g = i14;
            this.f146769h = z14;
            lazySet(1);
        }

        /* renamed from: a */
        public void m114083a(K k14) {
            if (k14 == null) {
                k14 = (K) f146764l;
            }
            this.f146770i.remove(k14);
            if (decrementAndGet() == 0) {
                this.f146771j.dispose();
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146772k.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.f146771j.dispose();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146772k.get();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            ArrayList arrayList = new ArrayList(this.f146770i.values());
            this.f146770i.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onComplete();
            }
            this.f146765d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            ArrayList arrayList = new ArrayList(this.f146770i.values());
            this.f146770i.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onError(th4);
            }
            this.f146765d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            boolean z14;
            try {
                K kApply = this.f146766e.apply(t14);
                Object obj = kApply != null ? kApply : f146764l;
                b<K, V> bVarM114084a = this.f146770i.get(obj);
                if (bVarM114084a != null) {
                    z14 = false;
                } else {
                    if (this.f146772k.get()) {
                        return;
                    }
                    bVarM114084a = b.m114084a(kApply, this.f146768g, this, this.f146769h);
                    this.f146770i.put(obj, bVarM114084a);
                    getAndIncrement();
                    z14 = true;
                }
                try {
                    V vApply = this.f146767f.apply(t14);
                    Objects.requireNonNull(vApply, "The value supplied is null");
                    bVarM114084a.onNext(vApply);
                    if (z14) {
                        this.f146765d.onNext(bVarM114084a);
                        if (bVarM114084a.f146773e.m114091g()) {
                            m114083a(kApply);
                            bVarM114084a.onComplete();
                        }
                    }
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    this.f146771j.dispose();
                    if (z14) {
                        this.f146765d.onNext(bVarM114084a);
                    }
                    onError(th4);
                }
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                this.f146771j.dispose();
                onError(th5);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146771j, interfaceC83962c)) {
                this.f146771j = interfaceC83962c;
                this.f146765d.onSubscribe(this);
            }
        }
    }

    /* compiled from: ObservableGroupBy.java */
    /* renamed from: jt3.m1$b */
    public static final class b<K, T> extends AbstractC65980b<K, T> {

        /* renamed from: e */
        public final c<T, K> f146773e;

        public b(K k14, c<T, K> cVar) {
            super(k14);
            this.f146773e = cVar;
        }

        /* renamed from: a */
        public static <T, K> b<K, T> m114084a(K k14, int i14, a<?, K, T> aVar, boolean z14) {
            return new b<>(k14, new c(i14, aVar, k14, z14));
        }

        public void onComplete() {
            this.f146773e.m114088d();
        }

        public void onError(Throwable th4) {
            this.f146773e.m114089e(th4);
        }

        public void onNext(T t14) {
            this.f146773e.m114090f(t14);
        }

        @Override // ws3.AbstractC80849q
        public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146773e.subscribe(interfaceC80856x);
        }
    }

    /* compiled from: ObservableGroupBy.java */
    /* renamed from: jt3.m1$c */
    public static final class c<T, K> extends AtomicInteger implements InterfaceC83962c, InterfaceC80854v<T> {
        private static final long serialVersionUID = -3852313036005250360L;

        /* renamed from: d */
        public final K f146774d;

        /* renamed from: e */
        public final C69718i<T> f146775e;

        /* renamed from: f */
        public final a<?, K, T> f146776f;

        /* renamed from: g */
        public final boolean f146777g;

        /* renamed from: h */
        public volatile boolean f146778h;

        /* renamed from: i */
        public Throwable f146779i;

        /* renamed from: j */
        public final AtomicBoolean f146780j = new AtomicBoolean();

        /* renamed from: k */
        public final AtomicReference<InterfaceC80856x<? super T>> f146781k = new AtomicReference<>();

        /* renamed from: l */
        public final AtomicInteger f146782l = new AtomicInteger();

        public c(int i14, a<?, K, T> aVar, K k14, boolean z14) {
            this.f146775e = new C69718i<>(i14);
            this.f146776f = aVar;
            this.f146774d = k14;
            this.f146777g = z14;
        }

        /* renamed from: a */
        public void m114085a() {
            if ((this.f146782l.get() & 2) == 0) {
                this.f146776f.m114083a(this.f146774d);
            }
        }

        /* renamed from: b */
        public boolean m114086b(boolean z14, boolean z15, InterfaceC80856x<? super T> interfaceC80856x, boolean z16) {
            if (this.f146780j.get()) {
                this.f146775e.clear();
                this.f146781k.lazySet(null);
                m114085a();
                return true;
            }
            if (!z14) {
                return false;
            }
            if (z16) {
                if (!z15) {
                    return false;
                }
                Throwable th4 = this.f146779i;
                this.f146781k.lazySet(null);
                if (th4 != null) {
                    interfaceC80856x.onError(th4);
                } else {
                    interfaceC80856x.onComplete();
                }
                return true;
            }
            Throwable th5 = this.f146779i;
            if (th5 != null) {
                this.f146775e.clear();
                this.f146781k.lazySet(null);
                interfaceC80856x.onError(th5);
                return true;
            }
            if (!z15) {
                return false;
            }
            this.f146781k.lazySet(null);
            interfaceC80856x.onComplete();
            return true;
        }

        /* renamed from: c */
        public void m114087c() {
            if (getAndIncrement() != 0) {
                return;
            }
            C69718i<T> c69718i = this.f146775e;
            boolean z14 = this.f146777g;
            InterfaceC80856x<? super T> interfaceC80856x = this.f146781k.get();
            int iAddAndGet = 1;
            while (true) {
                if (interfaceC80856x != null) {
                    while (true) {
                        boolean z15 = this.f146778h;
                        T tPoll = c69718i.poll();
                        boolean z16 = tPoll == null;
                        if (m114086b(z15, z16, interfaceC80856x, z14)) {
                            return;
                        }
                        if (z16) {
                            break;
                        } else {
                            interfaceC80856x.onNext(tPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (interfaceC80856x == null) {
                    interfaceC80856x = this.f146781k.get();
                }
            }
        }

        /* renamed from: d */
        public void m114088d() {
            this.f146778h = true;
            m114087c();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146780j.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.f146781k.lazySet(null);
                m114085a();
            }
        }

        /* renamed from: e */
        public void m114089e(Throwable th4) {
            this.f146779i = th4;
            this.f146778h = true;
            m114087c();
        }

        /* renamed from: f */
        public void m114090f(T t14) {
            this.f146775e.offer(t14);
            m114087c();
        }

        /* renamed from: g */
        public boolean m114091g() {
            return this.f146782l.get() == 0 && this.f146782l.compareAndSet(0, 2);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146780j.get();
        }

        @Override // ws3.InterfaceC80854v
        public void subscribe(InterfaceC80856x<? super T> interfaceC80856x) {
            int i14;
            do {
                i14 = this.f146782l.get();
                if ((i14 & 1) != 0) {
                    EnumC5404d.m25115r(new IllegalStateException("Only one Observer allowed!"), interfaceC80856x);
                    return;
                }
            } while (!this.f146782l.compareAndSet(i14, i14 | 1));
            interfaceC80856x.onSubscribe(this);
            this.f146781k.lazySet(interfaceC80856x);
            if (this.f146780j.get()) {
                this.f146781k.lazySet(null);
            } else {
                m114087c();
            }
        }
    }

    public C38064m1(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2, int i14, boolean z14) {
        super(interfaceC80854v);
        this.f146760e = interfaceC88525o;
        this.f146761f = interfaceC88525o2;
        this.f146762g = i14;
        this.f146763h = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super AbstractC65980b<K, V>> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146760e, this.f146761f, this.f146762g, this.f146763h));
    }
}
