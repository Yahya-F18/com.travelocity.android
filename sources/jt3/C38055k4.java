package jt3;

import at3.EnumC5403c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import lt3.C45310a;
import pt3.C60979c;
import pt3.C60986j;
import st3.InterfaceC69715f;
import tt3.C74134a;
import vt3.C78336f;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableWindowBoundarySelector.java */
/* renamed from: jt3.k4 */
/* loaded from: classes11.dex */
public final class C38055k4<T, B, V> extends AbstractC37990a<T, AbstractC80849q<T>> {

    /* renamed from: e */
    public final InterfaceC80854v<B> f146661e;

    /* renamed from: f */
    public final InterfaceC88525o<? super B, ? extends InterfaceC80854v<V>> f146662f;

    /* renamed from: g */
    public final int f146663g;

    /* compiled from: ObservableWindowBoundarySelector.java */
    /* renamed from: jt3.k4$a */
    public static final class a<T, B, V> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = 8646217640096099753L;

        /* renamed from: d */
        public final InterfaceC80856x<? super AbstractC80849q<T>> f146664d;

        /* renamed from: e */
        public final InterfaceC80854v<B> f146665e;

        /* renamed from: f */
        public final InterfaceC88525o<? super B, ? extends InterfaceC80854v<V>> f146666f;

        /* renamed from: g */
        public final int f146667g;

        /* renamed from: o */
        public volatile boolean f146675o;

        /* renamed from: p */
        public volatile boolean f146676p;

        /* renamed from: q */
        public volatile boolean f146677q;

        /* renamed from: s */
        public InterfaceC83962c f146679s;

        /* renamed from: k */
        public final InterfaceC69715f<Object> f146671k = new C45310a();

        /* renamed from: h */
        public final C83961b f146668h = new C83961b();

        /* renamed from: j */
        public final List<C78336f<T>> f146670j = new ArrayList();

        /* renamed from: l */
        public final AtomicLong f146672l = new AtomicLong(1);

        /* renamed from: m */
        public final AtomicBoolean f146673m = new AtomicBoolean();

        /* renamed from: r */
        public final C60979c f146678r = new C60979c();

        /* renamed from: i */
        public final c<B> f146669i = new c<>(this);

        /* renamed from: n */
        public final AtomicLong f146674n = new AtomicLong();

        /* compiled from: ObservableWindowBoundarySelector.java */
        /* renamed from: jt3.k4$a$a, reason: collision with other inner class name */
        public static final class C89860a<T, V> extends AbstractC80849q<T> implements InterfaceC80856x<V>, InterfaceC83962c {

            /* renamed from: d */
            public final a<T, ?, V> f146680d;

            /* renamed from: e */
            public final C78336f<T> f146681e;

            /* renamed from: f */
            public final AtomicReference<InterfaceC83962c> f146682f = new AtomicReference<>();

            /* renamed from: g */
            public final AtomicBoolean f146683g = new AtomicBoolean();

            public C89860a(a<T, ?, V> aVar, C78336f<T> c78336f) {
                this.f146680d = aVar;
                this.f146681e = c78336f;
            }

            /* renamed from: a */
            public boolean m114070a() {
                return !this.f146683g.get() && this.f146683g.compareAndSet(false, true);
            }

            @Override // xs3.InterfaceC83962c
            public void dispose() {
                EnumC5403c.m25104a(this.f146682f);
            }

            @Override // xs3.InterfaceC83962c
            public boolean isDisposed() {
                return this.f146682f.get() == EnumC5403c.DISPOSED;
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                this.f146680d.m114063a(this);
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
                if (isDisposed()) {
                    C74134a.m233755t(th4);
                } else {
                    this.f146680d.m114064b(th4);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(V v14) {
                if (EnumC5403c.m25104a(this.f146682f)) {
                    this.f146680d.m114063a(this);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this.f146682f, interfaceC83962c);
            }

            @Override // ws3.AbstractC80849q
            public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
                this.f146681e.subscribe(interfaceC80856x);
                this.f146683g.set(true);
            }
        }

        /* compiled from: ObservableWindowBoundarySelector.java */
        /* renamed from: jt3.k4$a$b */
        public static final class b<B> {

            /* renamed from: a */
            public final B f146684a;

            public b(B b14) {
                this.f146684a = b14;
            }
        }

        /* compiled from: ObservableWindowBoundarySelector.java */
        /* renamed from: jt3.k4$a$c */
        public static final class c<B> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<B> {
            private static final long serialVersionUID = -3326496781427702834L;

            /* renamed from: d */
            public final a<?, B, ?> f146685d;

            public c(a<?, B, ?> aVar) {
                this.f146685d = aVar;
            }

            /* renamed from: a */
            public void m114071a() {
                EnumC5403c.m25104a(this);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                this.f146685d.m114067e();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
                this.f146685d.m114068f(th4);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(B b14) {
                this.f146685d.m114066d(b14);
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25109s(this, interfaceC83962c);
            }
        }

        public a(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x, InterfaceC80854v<B> interfaceC80854v, InterfaceC88525o<? super B, ? extends InterfaceC80854v<V>> interfaceC88525o, int i14) {
            this.f146664d = interfaceC80856x;
            this.f146665e = interfaceC80854v;
            this.f146666f = interfaceC88525o;
            this.f146667g = i14;
        }

        /* renamed from: a */
        public void m114063a(C89860a<T, V> c89860a) {
            this.f146671k.offer(c89860a);
            m114065c();
        }

        /* renamed from: b */
        public void m114064b(Throwable th4) {
            this.f146679s.dispose();
            this.f146669i.m114071a();
            this.f146668h.dispose();
            if (this.f146678r.m190437c(th4)) {
                this.f146676p = true;
                m114065c();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public void m114065c() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x = this.f146664d;
            InterfaceC69715f<Object> interfaceC69715f = this.f146671k;
            List<C78336f<T>> list = this.f146670j;
            int iAddAndGet = 1;
            while (true) {
                if (this.f146675o) {
                    interfaceC69715f.clear();
                    list.clear();
                } else {
                    boolean z14 = this.f146676p;
                    Object objPoll = interfaceC69715f.poll();
                    boolean z15 = objPoll == null;
                    if (z14 && (z15 || this.f146678r.get() != null)) {
                        m114069g(interfaceC80856x);
                        this.f146675o = true;
                    } else if (z15) {
                        if (this.f146677q && list.size() == 0) {
                            this.f146679s.dispose();
                            this.f146669i.m114071a();
                            this.f146668h.dispose();
                            m114069g(interfaceC80856x);
                            this.f146675o = true;
                        }
                    } else if (objPoll instanceof b) {
                        if (!this.f146673m.get()) {
                            try {
                                InterfaceC80854v<V> interfaceC80854vApply = this.f146666f.apply(((b) objPoll).f146684a);
                                Objects.requireNonNull(interfaceC80854vApply, "The closingIndicator returned a null ObservableSource");
                                InterfaceC80854v<V> interfaceC80854v = interfaceC80854vApply;
                                this.f146672l.getAndIncrement();
                                C78336f<T> c78336fM246073c = C78336f.m246073c(this.f146667g, this);
                                C89860a c89860a = new C89860a(this, c78336fM246073c);
                                interfaceC80856x.onNext(c89860a);
                                if (c89860a.m114070a()) {
                                    c78336fM246073c.onComplete();
                                } else {
                                    list.add(c78336fM246073c);
                                    this.f146668h.mo25118a(c89860a);
                                    interfaceC80854v.subscribe(c89860a);
                                }
                            } catch (Throwable th4) {
                                C86095a.m270326b(th4);
                                this.f146679s.dispose();
                                this.f146669i.m114071a();
                                this.f146668h.dispose();
                                C86095a.m270326b(th4);
                                this.f146678r.m190437c(th4);
                                this.f146676p = true;
                            }
                        }
                    } else if (objPoll instanceof C89860a) {
                        C78336f<T> c78336f = ((C89860a) objPoll).f146681e;
                        list.remove(c78336f);
                        this.f146668h.mo25120c((InterfaceC83962c) objPoll);
                        c78336f.onComplete();
                    } else {
                        Iterator<C78336f<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onNext(objPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* renamed from: d */
        public void m114066d(B b14) {
            this.f146671k.offer(new b(b14));
            m114065c();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146673m.compareAndSet(false, true)) {
                if (this.f146672l.decrementAndGet() != 0) {
                    this.f146669i.m114071a();
                    return;
                }
                this.f146679s.dispose();
                this.f146669i.m114071a();
                this.f146668h.dispose();
                this.f146678r.m190438d();
                this.f146675o = true;
                m114065c();
            }
        }

        /* renamed from: e */
        public void m114067e() {
            this.f146677q = true;
            m114065c();
        }

        /* renamed from: f */
        public void m114068f(Throwable th4) {
            this.f146679s.dispose();
            this.f146668h.dispose();
            if (this.f146678r.m190437c(th4)) {
                this.f146676p = true;
                m114065c();
            }
        }

        /* renamed from: g */
        public void m114069g(InterfaceC80856x<?> interfaceC80856x) {
            Throwable thM190435a = this.f146678r.m190435a();
            if (thM190435a == null) {
                Iterator<C78336f<T>> it = this.f146670j.iterator();
                while (it.hasNext()) {
                    it.next().onComplete();
                }
                interfaceC80856x.onComplete();
                return;
            }
            if (thM190435a != C60986j.f242643a) {
                Iterator<C78336f<T>> it4 = this.f146670j.iterator();
                while (it4.hasNext()) {
                    it4.next().onError(thM190435a);
                }
                interfaceC80856x.onError(thM190435a);
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146673m.get();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146669i.m114071a();
            this.f146668h.dispose();
            this.f146676p = true;
            m114065c();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146669i.m114071a();
            this.f146668h.dispose();
            if (this.f146678r.m190437c(th4)) {
                this.f146676p = true;
                m114065c();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146671k.offer(t14);
            m114065c();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146679s, interfaceC83962c)) {
                this.f146679s = interfaceC83962c;
                this.f146664d.onSubscribe(this);
                this.f146665e.subscribe(this.f146669i);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f146672l.decrementAndGet() == 0) {
                this.f146679s.dispose();
                this.f146669i.m114071a();
                this.f146668h.dispose();
                this.f146678r.m190438d();
                this.f146675o = true;
                m114065c();
            }
        }
    }

    public C38055k4(InterfaceC80854v<T> interfaceC80854v, InterfaceC80854v<B> interfaceC80854v2, InterfaceC88525o<? super B, ? extends InterfaceC80854v<V>> interfaceC88525o, int i14) {
        super(interfaceC80854v);
        this.f146661e = interfaceC80854v2;
        this.f146662f = interfaceC88525o;
        this.f146663g = i14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146661e, this.f146662f, this.f146663g));
    }
}
