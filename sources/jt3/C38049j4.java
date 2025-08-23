package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import lt3.C45310a;
import pt3.C60979c;
import tt3.C74134a;
import vt3.C78336f;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableWindowBoundary.java */
/* renamed from: jt3.j4 */
/* loaded from: classes11.dex */
public final class C38049j4<T, B> extends AbstractC37990a<T, AbstractC80849q<T>> {

    /* renamed from: e */
    public final InterfaceC80854v<B> f146626e;

    /* renamed from: f */
    public final int f146627f;

    /* compiled from: ObservableWindowBoundary.java */
    /* renamed from: jt3.j4$a */
    public static final class a<T, B> extends AbstractC35179c<B> {

        /* renamed from: d */
        public final b<T, B> f146628d;

        /* renamed from: e */
        public boolean f146629e;

        public a(b<T, B> bVar) {
            this.f146628d = bVar;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146629e) {
                return;
            }
            this.f146629e = true;
            this.f146628d.m114053b();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146629e) {
                C74134a.m233755t(th4);
            } else {
                this.f146629e = true;
                this.f146628d.m114054c(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(B b14) {
            if (this.f146629e) {
                return;
            }
            this.f146628d.m114055d();
        }
    }

    /* compiled from: ObservableWindowBoundary.java */
    /* renamed from: jt3.j4$b */
    public static final class b<T, B> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c, Runnable {

        /* renamed from: n */
        public static final Object f146630n = new Object();
        private static final long serialVersionUID = 2233020065421370272L;

        /* renamed from: d */
        public final InterfaceC80856x<? super AbstractC80849q<T>> f146631d;

        /* renamed from: e */
        public final int f146632e;

        /* renamed from: f */
        public final a<T, B> f146633f = new a<>(this);

        /* renamed from: g */
        public final AtomicReference<InterfaceC83962c> f146634g = new AtomicReference<>();

        /* renamed from: h */
        public final AtomicInteger f146635h = new AtomicInteger(1);

        /* renamed from: i */
        public final C45310a<Object> f146636i = new C45310a<>();

        /* renamed from: j */
        public final C60979c f146637j = new C60979c();

        /* renamed from: k */
        public final AtomicBoolean f146638k = new AtomicBoolean();

        /* renamed from: l */
        public volatile boolean f146639l;

        /* renamed from: m */
        public C78336f<T> f146640m;

        public b(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x, int i14) {
            this.f146631d = interfaceC80856x;
            this.f146632e = i14;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void m114052a() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x = this.f146631d;
            C45310a<Object> c45310a = this.f146636i;
            C60979c c60979c = this.f146637j;
            int iAddAndGet = 1;
            while (this.f146635h.get() != 0) {
                C78336f<T> c78336f = this.f146640m;
                boolean z14 = this.f146639l;
                if (z14 && c60979c.get() != null) {
                    c45310a.clear();
                    Throwable thM190435a = c60979c.m190435a();
                    if (c78336f != 0) {
                        this.f146640m = null;
                        c78336f.onError(thM190435a);
                    }
                    interfaceC80856x.onError(thM190435a);
                    return;
                }
                Object objPoll = c45310a.poll();
                boolean z15 = objPoll == null;
                if (z14 && z15) {
                    Throwable thM190435a2 = c60979c.m190435a();
                    if (thM190435a2 == null) {
                        if (c78336f != 0) {
                            this.f146640m = null;
                            c78336f.onComplete();
                        }
                        interfaceC80856x.onComplete();
                        return;
                    }
                    if (c78336f != 0) {
                        this.f146640m = null;
                        c78336f.onError(thM190435a2);
                    }
                    interfaceC80856x.onError(thM190435a2);
                    return;
                }
                if (z15) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != f146630n) {
                    c78336f.onNext(objPoll);
                } else {
                    if (c78336f != 0) {
                        this.f146640m = null;
                        c78336f.onComplete();
                    }
                    if (!this.f146638k.get()) {
                        C78336f<T> c78336fM246073c = C78336f.m246073c(this.f146632e, this);
                        this.f146640m = c78336fM246073c;
                        this.f146635h.getAndIncrement();
                        C38061l4 c38061l4 = new C38061l4(c78336fM246073c);
                        interfaceC80856x.onNext(c38061l4);
                        if (c38061l4.m114076a()) {
                            c78336fM246073c.onComplete();
                        }
                    }
                }
            }
            c45310a.clear();
            this.f146640m = null;
        }

        /* renamed from: b */
        public void m114053b() {
            EnumC5403c.m25104a(this.f146634g);
            this.f146639l = true;
            m114052a();
        }

        /* renamed from: c */
        public void m114054c(Throwable th4) {
            EnumC5403c.m25104a(this.f146634g);
            if (this.f146637j.m190437c(th4)) {
                this.f146639l = true;
                m114052a();
            }
        }

        /* renamed from: d */
        public void m114055d() {
            this.f146636i.offer(f146630n);
            m114052a();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146638k.compareAndSet(false, true)) {
                this.f146633f.dispose();
                if (this.f146635h.decrementAndGet() == 0) {
                    EnumC5403c.m25104a(this.f146634g);
                }
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146638k.get();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146633f.dispose();
            this.f146639l = true;
            m114052a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146633f.dispose();
            if (this.f146637j.m190437c(th4)) {
                this.f146639l = true;
                m114052a();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146636i.offer(t14);
            m114052a();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25109s(this.f146634g, interfaceC83962c)) {
                m114055d();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f146635h.decrementAndGet() == 0) {
                EnumC5403c.m25104a(this.f146634g);
            }
        }
    }

    public C38049j4(InterfaceC80854v<T> interfaceC80854v, InterfaceC80854v<B> interfaceC80854v2, int i14) {
        super(interfaceC80854v);
        this.f146626e = interfaceC80854v2;
        this.f146627f = i14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x) {
        b bVar = new b(interfaceC80856x, this.f146627f);
        interfaceC80856x.onSubscribe(bVar);
        this.f146626e.subscribe(bVar.f146633f);
        this.f146232d.subscribe(bVar);
    }
}
