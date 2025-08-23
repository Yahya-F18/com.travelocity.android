package jt3;

import at3.C5406f;
import at3.EnumC5403c;
import com.expedia.bookings.account.AccountSyncAdapter;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import lt3.C45310a;
import st3.InterfaceC69715f;
import vt3.C78336f;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableWindowTimed.java */
/* renamed from: jt3.m4 */
/* loaded from: classes11.dex */
public final class C38067m4<T> extends AbstractC37990a<T, AbstractC80849q<T>> {

    /* renamed from: e */
    public final long f146800e;

    /* renamed from: f */
    public final long f146801f;

    /* renamed from: g */
    public final TimeUnit f146802g;

    /* renamed from: h */
    public final AbstractC80857y f146803h;

    /* renamed from: i */
    public final long f146804i;

    /* renamed from: j */
    public final int f146805j;

    /* renamed from: k */
    public final boolean f146806k;

    /* compiled from: ObservableWindowTimed.java */
    /* renamed from: jt3.m4$a */
    public static abstract class a<T> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = 5724293814035355511L;

        /* renamed from: d */
        public final InterfaceC80856x<? super AbstractC80849q<T>> f146807d;

        /* renamed from: f */
        public final long f146809f;

        /* renamed from: g */
        public final TimeUnit f146810g;

        /* renamed from: h */
        public final int f146811h;

        /* renamed from: i */
        public long f146812i;

        /* renamed from: j */
        public volatile boolean f146813j;

        /* renamed from: k */
        public Throwable f146814k;

        /* renamed from: l */
        public InterfaceC83962c f146815l;

        /* renamed from: n */
        public volatile boolean f146817n;

        /* renamed from: e */
        public final InterfaceC69715f<Object> f146808e = new C45310a();

        /* renamed from: m */
        public final AtomicBoolean f146816m = new AtomicBoolean();

        /* renamed from: o */
        public final AtomicInteger f146818o = new AtomicInteger(1);

        public a(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x, long j14, TimeUnit timeUnit, int i14) {
            this.f146807d = interfaceC80856x;
            this.f146809f = j14;
            this.f146810g = timeUnit;
            this.f146811h = i14;
        }

        /* renamed from: a */
        public abstract void mo114093a();

        /* renamed from: b */
        public abstract void mo114094b();

        /* renamed from: c */
        public abstract void mo114095c();

        /* renamed from: d */
        public final void m114096d() {
            if (this.f146818o.decrementAndGet() == 0) {
                mo114093a();
                this.f146815l.dispose();
                this.f146817n = true;
                mo114095c();
            }
        }

        @Override // xs3.InterfaceC83962c
        public final void dispose() {
            if (this.f146816m.compareAndSet(false, true)) {
                m114096d();
            }
        }

        @Override // xs3.InterfaceC83962c
        public final boolean isDisposed() {
            return this.f146816m.get();
        }

        @Override // ws3.InterfaceC80856x
        public final void onComplete() {
            this.f146813j = true;
            mo114095c();
        }

        @Override // ws3.InterfaceC80856x
        public final void onError(Throwable th4) {
            this.f146814k = th4;
            this.f146813j = true;
            mo114095c();
        }

        @Override // ws3.InterfaceC80856x
        public final void onNext(T t14) {
            this.f146808e.offer(t14);
            mo114095c();
        }

        @Override // ws3.InterfaceC80856x
        public final void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146815l, interfaceC83962c)) {
                this.f146815l = interfaceC83962c;
                this.f146807d.onSubscribe(this);
                mo114094b();
            }
        }
    }

    /* compiled from: ObservableWindowTimed.java */
    /* renamed from: jt3.m4$b */
    public static final class b<T> extends a<T> implements Runnable {
        private static final long serialVersionUID = -6130475889925953722L;

        /* renamed from: p */
        public final AbstractC80857y f146819p;

        /* renamed from: q */
        public final boolean f146820q;

        /* renamed from: r */
        public final long f146821r;

        /* renamed from: s */
        public final AbstractC80857y.c f146822s;

        /* renamed from: t */
        public long f146823t;

        /* renamed from: u */
        public C78336f<T> f146824u;

        /* renamed from: v */
        public final C5406f f146825v;

        /* compiled from: ObservableWindowTimed.java */
        /* renamed from: jt3.m4$b$a */
        public static final class a implements Runnable {

            /* renamed from: d */
            public final b<?> f146826d;

            /* renamed from: e */
            public final long f146827e;

            public a(b<?> bVar, long j14) {
                this.f146826d = bVar;
                this.f146827e = j14;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f146826d.m114097e(this);
            }
        }

        public b(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, int i14, long j15, boolean z14) {
            super(interfaceC80856x, j14, timeUnit, i14);
            this.f146819p = abstractC80857y;
            this.f146821r = j15;
            this.f146820q = z14;
            if (z14) {
                this.f146822s = abstractC80857y.mo84788c();
            } else {
                this.f146822s = null;
            }
            this.f146825v = new C5406f();
        }

        @Override // jt3.C38067m4.a
        /* renamed from: a */
        public void mo114093a() {
            this.f146825v.dispose();
            AbstractC80857y.c cVar = this.f146822s;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        @Override // jt3.C38067m4.a
        /* renamed from: b */
        public void mo114094b() {
            if (this.f146816m.get()) {
                return;
            }
            this.f146812i = 1L;
            this.f146818o.getAndIncrement();
            C78336f<T> c78336fM246073c = C78336f.m246073c(this.f146811h, this);
            this.f146824u = c78336fM246073c;
            C38061l4 c38061l4 = new C38061l4(c78336fM246073c);
            this.f146807d.onNext(c38061l4);
            a aVar = new a(this, 1L);
            if (this.f146820q) {
                C5406f c5406f = this.f146825v;
                AbstractC80857y.c cVar = this.f146822s;
                long j14 = this.f146809f;
                c5406f.m25122a(cVar.m255831d(aVar, j14, j14, this.f146810g));
            } else {
                C5406f c5406f2 = this.f146825v;
                AbstractC80857y abstractC80857y = this.f146819p;
                long j15 = this.f146809f;
                c5406f2.m25122a(abstractC80857y.mo166884g(aVar, j15, j15, this.f146810g));
            }
            if (c38061l4.m114076a()) {
                this.f146824u.onComplete();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // jt3.C38067m4.a
        /* renamed from: c */
        public void mo114095c() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC69715f<Object> interfaceC69715f = this.f146808e;
            InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x = this.f146807d;
            C78336f<T> c78336fM114098f = this.f146824u;
            int iAddAndGet = 1;
            while (true) {
                if (this.f146817n) {
                    interfaceC69715f.clear();
                    c78336fM114098f = 0;
                    this.f146824u = null;
                } else {
                    boolean z14 = this.f146813j;
                    Object objPoll = interfaceC69715f.poll();
                    boolean z15 = objPoll == null;
                    if (z14 && z15) {
                        Throwable th4 = this.f146814k;
                        if (th4 != null) {
                            if (c78336fM114098f != 0) {
                                c78336fM114098f.onError(th4);
                            }
                            interfaceC80856x.onError(th4);
                        } else {
                            if (c78336fM114098f != 0) {
                                c78336fM114098f.onComplete();
                            }
                            interfaceC80856x.onComplete();
                        }
                        mo114093a();
                        this.f146817n = true;
                    } else if (!z15) {
                        if (objPoll instanceof a) {
                            if (((a) objPoll).f146827e == this.f146812i || !this.f146820q) {
                                this.f146823t = 0L;
                                c78336fM114098f = m114098f(c78336fM114098f);
                            }
                        } else if (c78336fM114098f != 0) {
                            c78336fM114098f.onNext((AccountSyncAdapter.C98711) objPoll);
                            long j14 = this.f146823t + 1;
                            if (j14 == this.f146821r) {
                                this.f146823t = 0L;
                                c78336fM114098f = m114098f(c78336fM114098f);
                            } else {
                                this.f146823t = j14;
                            }
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* renamed from: e */
        public void m114097e(a aVar) {
            this.f146808e.offer(aVar);
            mo114095c();
        }

        /* renamed from: f */
        public C78336f<T> m114098f(C78336f<T> c78336f) {
            if (c78336f != null) {
                c78336f.onComplete();
                c78336f = null;
            }
            if (this.f146816m.get()) {
                mo114093a();
                return c78336f;
            }
            long j14 = this.f146812i + 1;
            this.f146812i = j14;
            this.f146818o.getAndIncrement();
            C78336f<T> c78336fM246073c = C78336f.m246073c(this.f146811h, this);
            this.f146824u = c78336fM246073c;
            C38061l4 c38061l4 = new C38061l4(c78336fM246073c);
            this.f146807d.onNext(c38061l4);
            if (this.f146820q) {
                C5406f c5406f = this.f146825v;
                AbstractC80857y.c cVar = this.f146822s;
                a aVar = new a(this, j14);
                long j15 = this.f146809f;
                c5406f.m25123b(cVar.m255831d(aVar, j15, j15, this.f146810g));
            }
            if (c38061l4.m114076a()) {
                c78336fM246073c.onComplete();
            }
            return c78336fM246073c;
        }

        @Override // java.lang.Runnable
        public void run() {
            m114096d();
        }
    }

    /* compiled from: ObservableWindowTimed.java */
    /* renamed from: jt3.m4$c */
    public static final class c<T> extends a<T> implements Runnable {
        private static final long serialVersionUID = 1155822639622580836L;

        /* renamed from: t */
        public static final Object f146828t = new Object();

        /* renamed from: p */
        public final AbstractC80857y f146829p;

        /* renamed from: q */
        public C78336f<T> f146830q;

        /* renamed from: r */
        public final C5406f f146831r;

        /* renamed from: s */
        public final Runnable f146832s;

        /* compiled from: ObservableWindowTimed.java */
        /* renamed from: jt3.m4$c$a */
        public final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.m114096d();
            }
        }

        public c(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, int i14) {
            super(interfaceC80856x, j14, timeUnit, i14);
            this.f146829p = abstractC80857y;
            this.f146831r = new C5406f();
            this.f146832s = new a();
        }

        @Override // jt3.C38067m4.a
        /* renamed from: a */
        public void mo114093a() {
            this.f146831r.dispose();
        }

        @Override // jt3.C38067m4.a
        /* renamed from: b */
        public void mo114094b() {
            if (this.f146816m.get()) {
                return;
            }
            this.f146818o.getAndIncrement();
            C78336f<T> c78336fM246073c = C78336f.m246073c(this.f146811h, this.f146832s);
            this.f146830q = c78336fM246073c;
            this.f146812i = 1L;
            C38061l4 c38061l4 = new C38061l4(c78336fM246073c);
            this.f146807d.onNext(c38061l4);
            C5406f c5406f = this.f146831r;
            AbstractC80857y abstractC80857y = this.f146829p;
            long j14 = this.f146809f;
            c5406f.m25122a(abstractC80857y.mo166884g(this, j14, j14, this.f146810g));
            if (c38061l4.m114076a()) {
                this.f146830q.onComplete();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v12, types: [vt3.f] */
        @Override // jt3.C38067m4.a
        /* renamed from: c */
        public void mo114095c() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC69715f<Object> interfaceC69715f = this.f146808e;
            InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x = this.f146807d;
            C78336f c78336f = (C78336f<T>) this.f146830q;
            int iAddAndGet = 1;
            while (true) {
                if (this.f146817n) {
                    interfaceC69715f.clear();
                    this.f146830q = null;
                    c78336f = (C78336f<T>) null;
                } else {
                    boolean z14 = this.f146813j;
                    Object objPoll = interfaceC69715f.poll();
                    boolean z15 = objPoll == null;
                    if (z14 && z15) {
                        Throwable th4 = this.f146814k;
                        if (th4 != null) {
                            if (c78336f != null) {
                                c78336f.onError(th4);
                            }
                            interfaceC80856x.onError(th4);
                        } else {
                            if (c78336f != null) {
                                c78336f.onComplete();
                            }
                            interfaceC80856x.onComplete();
                        }
                        mo114093a();
                        this.f146817n = true;
                    } else if (!z15) {
                        if (objPoll == f146828t) {
                            if (c78336f != null) {
                                c78336f.onComplete();
                                this.f146830q = null;
                                c78336f = (C78336f<T>) null;
                            }
                            if (this.f146816m.get()) {
                                this.f146831r.dispose();
                            } else {
                                this.f146812i++;
                                this.f146818o.getAndIncrement();
                                c78336f = (C78336f<T>) C78336f.m246073c(this.f146811h, this.f146832s);
                                this.f146830q = c78336f;
                                C38061l4 c38061l4 = new C38061l4(c78336f);
                                interfaceC80856x.onNext(c38061l4);
                                if (c38061l4.m114076a()) {
                                    c78336f.onComplete();
                                }
                            }
                        } else if (c78336f != null) {
                            c78336f.onNext(objPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f146808e.offer(f146828t);
            mo114095c();
        }
    }

    /* compiled from: ObservableWindowTimed.java */
    /* renamed from: jt3.m4$d */
    public static final class d<T> extends a<T> implements Runnable {
        private static final long serialVersionUID = -7852870764194095894L;

        /* renamed from: p */
        public final long f146836p;

        /* renamed from: q */
        public final AbstractC80857y.c f146837q;

        /* renamed from: r */
        public final List<C78336f<T>> f146838r;

        /* renamed from: s */
        public static final Object f146834s = new Object();

        /* renamed from: t */
        public static final Object f146835t = new Object();

        /* compiled from: ObservableWindowTimed.java */
        /* renamed from: jt3.m4$d$a */
        public static final class a implements Runnable {

            /* renamed from: d */
            public final d<?> f146839d;

            /* renamed from: e */
            public final boolean f146840e;

            public a(d<?> dVar, boolean z14) {
                this.f146839d = dVar;
                this.f146840e = z14;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f146839d.m114099e(this.f146840e);
            }
        }

        public d(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x, long j14, long j15, TimeUnit timeUnit, AbstractC80857y.c cVar, int i14) {
            super(interfaceC80856x, j14, timeUnit, i14);
            this.f146836p = j15;
            this.f146837q = cVar;
            this.f146838r = new LinkedList();
        }

        @Override // jt3.C38067m4.a
        /* renamed from: a */
        public void mo114093a() {
            this.f146837q.dispose();
        }

        @Override // jt3.C38067m4.a
        /* renamed from: b */
        public void mo114094b() {
            if (this.f146816m.get()) {
                return;
            }
            this.f146812i = 1L;
            this.f146818o.getAndIncrement();
            C78336f<T> c78336fM246073c = C78336f.m246073c(this.f146811h, this);
            this.f146838r.add(c78336fM246073c);
            C38061l4 c38061l4 = new C38061l4(c78336fM246073c);
            this.f146807d.onNext(c38061l4);
            this.f146837q.mo84793c(new a(this, false), this.f146809f, this.f146810g);
            AbstractC80857y.c cVar = this.f146837q;
            a aVar = new a(this, true);
            long j14 = this.f146836p;
            cVar.m255831d(aVar, j14, j14, this.f146810g);
            if (c38061l4.m114076a()) {
                c78336fM246073c.onComplete();
                this.f146838r.remove(c78336fM246073c);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // jt3.C38067m4.a
        /* renamed from: c */
        public void mo114095c() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC69715f<Object> interfaceC69715f = this.f146808e;
            InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x = this.f146807d;
            List<C78336f<T>> list = this.f146838r;
            int iAddAndGet = 1;
            while (true) {
                if (this.f146817n) {
                    interfaceC69715f.clear();
                    list.clear();
                } else {
                    boolean z14 = this.f146813j;
                    Object objPoll = interfaceC69715f.poll();
                    boolean z15 = objPoll == null;
                    if (z14 && z15) {
                        Throwable th4 = this.f146814k;
                        if (th4 != null) {
                            Iterator<C78336f<T>> it = list.iterator();
                            while (it.hasNext()) {
                                it.next().onError(th4);
                            }
                            interfaceC80856x.onError(th4);
                        } else {
                            Iterator<C78336f<T>> it4 = list.iterator();
                            while (it4.hasNext()) {
                                it4.next().onComplete();
                            }
                            interfaceC80856x.onComplete();
                        }
                        mo114093a();
                        this.f146817n = true;
                    } else if (!z15) {
                        if (objPoll == f146834s) {
                            if (!this.f146816m.get()) {
                                this.f146812i++;
                                this.f146818o.getAndIncrement();
                                C78336f<T> c78336fM246073c = C78336f.m246073c(this.f146811h, this);
                                list.add(c78336fM246073c);
                                C38061l4 c38061l4 = new C38061l4(c78336fM246073c);
                                interfaceC80856x.onNext(c38061l4);
                                this.f146837q.mo84793c(new a(this, false), this.f146809f, this.f146810g);
                                if (c38061l4.m114076a()) {
                                    c78336fM246073c.onComplete();
                                }
                            }
                        } else if (objPoll != f146835t) {
                            Iterator<C78336f<T>> it5 = list.iterator();
                            while (it5.hasNext()) {
                                it5.next().onNext(objPoll);
                            }
                        } else if (!list.isEmpty()) {
                            list.remove(0).onComplete();
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* renamed from: e */
        public void m114099e(boolean z14) {
            this.f146808e.offer(z14 ? f146834s : f146835t);
            mo114095c();
        }

        @Override // java.lang.Runnable
        public void run() {
            m114096d();
        }
    }

    public C38067m4(AbstractC80849q<T> abstractC80849q, long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y, long j16, int i14, boolean z14) {
        super(abstractC80849q);
        this.f146800e = j14;
        this.f146801f = j15;
        this.f146802g = timeUnit;
        this.f146803h = abstractC80857y;
        this.f146804i = j16;
        this.f146805j = i14;
        this.f146806k = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x) {
        if (this.f146800e != this.f146801f) {
            this.f146232d.subscribe(new d(interfaceC80856x, this.f146800e, this.f146801f, this.f146802g, this.f146803h.mo84788c(), this.f146805j));
        } else if (this.f146804i == Long.MAX_VALUE) {
            this.f146232d.subscribe(new c(interfaceC80856x, this.f146800e, this.f146802g, this.f146803h, this.f146805j));
        } else {
            this.f146232d.subscribe(new b(interfaceC80856x, this.f146800e, this.f146802g, this.f146803h, this.f146805j, this.f146804i, this.f146806k));
        }
    }
}
