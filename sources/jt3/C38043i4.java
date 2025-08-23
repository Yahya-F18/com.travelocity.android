package jt3;

import at3.EnumC5403c;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import vt3.C78336f;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableWindow.java */
/* renamed from: jt3.i4 */
/* loaded from: classes11.dex */
public final class C38043i4<T> extends AbstractC37990a<T, AbstractC80849q<T>> {

    /* renamed from: e */
    public final long f146588e;

    /* renamed from: f */
    public final long f146589f;

    /* renamed from: g */
    public final int f146590g;

    /* compiled from: ObservableWindow.java */
    /* renamed from: jt3.i4$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = -7481782523886138128L;

        /* renamed from: d */
        public final InterfaceC80856x<? super AbstractC80849q<T>> f146591d;

        /* renamed from: e */
        public final long f146592e;

        /* renamed from: f */
        public final int f146593f;

        /* renamed from: g */
        public final AtomicBoolean f146594g = new AtomicBoolean();

        /* renamed from: h */
        public long f146595h;

        /* renamed from: i */
        public InterfaceC83962c f146596i;

        /* renamed from: j */
        public C78336f<T> f146597j;

        public a(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x, long j14, int i14) {
            this.f146591d = interfaceC80856x;
            this.f146592e = j14;
            this.f146593f = i14;
            lazySet(1);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146594g.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146594g.get();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            C78336f<T> c78336f = this.f146597j;
            if (c78336f != null) {
                this.f146597j = null;
                c78336f.onComplete();
            }
            this.f146591d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            C78336f<T> c78336f = this.f146597j;
            if (c78336f != null) {
                this.f146597j = null;
                c78336f.onError(th4);
            }
            this.f146591d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            C38061l4 c38061l4;
            C78336f<T> c78336fM246073c = this.f146597j;
            if (c78336fM246073c != null || this.f146594g.get()) {
                c38061l4 = null;
            } else {
                getAndIncrement();
                c78336fM246073c = C78336f.m246073c(this.f146593f, this);
                this.f146597j = c78336fM246073c;
                c38061l4 = new C38061l4(c78336fM246073c);
                this.f146591d.onNext(c38061l4);
            }
            if (c78336fM246073c != null) {
                c78336fM246073c.onNext(t14);
                long j14 = this.f146595h + 1;
                this.f146595h = j14;
                if (j14 >= this.f146592e) {
                    this.f146595h = 0L;
                    this.f146597j = null;
                    c78336fM246073c.onComplete();
                }
                if (c38061l4 == null || !c38061l4.m114076a()) {
                    return;
                }
                this.f146597j = null;
                c78336fM246073c.onComplete();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146596i, interfaceC83962c)) {
                this.f146596i = interfaceC83962c;
                this.f146591d.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f146596i.dispose();
            }
        }
    }

    /* compiled from: ObservableWindow.java */
    /* renamed from: jt3.i4$b */
    public static final class b<T> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = 3366976432059579510L;

        /* renamed from: d */
        public final InterfaceC80856x<? super AbstractC80849q<T>> f146598d;

        /* renamed from: e */
        public final long f146599e;

        /* renamed from: f */
        public final long f146600f;

        /* renamed from: g */
        public final int f146601g;

        /* renamed from: h */
        public final ArrayDeque<C78336f<T>> f146602h = new ArrayDeque<>();

        /* renamed from: i */
        public final AtomicBoolean f146603i = new AtomicBoolean();

        /* renamed from: j */
        public long f146604j;

        /* renamed from: k */
        public long f146605k;

        /* renamed from: l */
        public InterfaceC83962c f146606l;

        public b(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x, long j14, long j15, int i14) {
            this.f146598d = interfaceC80856x;
            this.f146599e = j14;
            this.f146600f = j15;
            this.f146601g = i14;
            lazySet(1);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146603i.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146603i.get();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            ArrayDeque<C78336f<T>> arrayDeque = this.f146602h;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onComplete();
            }
            this.f146598d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            ArrayDeque<C78336f<T>> arrayDeque = this.f146602h;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onError(th4);
            }
            this.f146598d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            C38061l4 c38061l4;
            ArrayDeque<C78336f<T>> arrayDeque = this.f146602h;
            long j14 = this.f146604j;
            long j15 = this.f146600f;
            if (j14 % j15 != 0 || this.f146603i.get()) {
                c38061l4 = null;
            } else {
                getAndIncrement();
                C78336f<T> c78336fM246073c = C78336f.m246073c(this.f146601g, this);
                c38061l4 = new C38061l4(c78336fM246073c);
                arrayDeque.offer(c78336fM246073c);
                this.f146598d.onNext(c38061l4);
            }
            long j16 = this.f146605k + 1;
            Iterator<C78336f<T>> it = arrayDeque.iterator();
            while (it.hasNext()) {
                it.next().onNext(t14);
            }
            if (j16 >= this.f146599e) {
                arrayDeque.poll().onComplete();
                if (arrayDeque.isEmpty() && this.f146603i.get()) {
                    return;
                } else {
                    this.f146605k = j16 - j15;
                }
            } else {
                this.f146605k = j16;
            }
            this.f146604j = j14 + 1;
            if (c38061l4 == null || !c38061l4.m114076a()) {
                return;
            }
            c38061l4.f146734d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146606l, interfaceC83962c)) {
                this.f146606l = interfaceC83962c;
                this.f146598d.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f146606l.dispose();
            }
        }
    }

    public C38043i4(InterfaceC80854v<T> interfaceC80854v, long j14, long j15, int i14) {
        super(interfaceC80854v);
        this.f146588e = j14;
        this.f146589f = j15;
        this.f146590g = i14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super AbstractC80849q<T>> interfaceC80856x) {
        if (this.f146588e == this.f146589f) {
            this.f146232d.subscribe(new a(interfaceC80856x, this.f146588e, this.f146590g));
        } else {
            this.f146232d.subscribe(new b(interfaceC80856x, this.f146588e, this.f146589f, this.f146590g));
        }
    }
}
