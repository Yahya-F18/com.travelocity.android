package jt3;

import at3.EnumC5403c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import st3.C69718i;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableSkipLastTimed.java */
/* renamed from: jt3.l3 */
/* loaded from: classes11.dex */
public final class C38060l3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final long f146719e;

    /* renamed from: f */
    public final TimeUnit f146720f;

    /* renamed from: g */
    public final AbstractC80857y f146721g;

    /* renamed from: h */
    public final int f146722h;

    /* renamed from: i */
    public final boolean f146723i;

    /* compiled from: ObservableSkipLastTimed.java */
    /* renamed from: jt3.l3$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -5677354903406201275L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146724d;

        /* renamed from: e */
        public final long f146725e;

        /* renamed from: f */
        public final TimeUnit f146726f;

        /* renamed from: g */
        public final AbstractC80857y f146727g;

        /* renamed from: h */
        public final C69718i<Object> f146728h;

        /* renamed from: i */
        public final boolean f146729i;

        /* renamed from: j */
        public InterfaceC83962c f146730j;

        /* renamed from: k */
        public volatile boolean f146731k;

        /* renamed from: l */
        public volatile boolean f146732l;

        /* renamed from: m */
        public Throwable f146733m;

        public a(InterfaceC80856x<? super T> interfaceC80856x, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, int i14, boolean z14) {
            this.f146724d = interfaceC80856x;
            this.f146725e = j14;
            this.f146726f = timeUnit;
            this.f146727g = abstractC80857y;
            this.f146728h = new C69718i<>(i14);
            this.f146729i = z14;
        }

        /* renamed from: a */
        public void m114075a() {
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC80856x<? super T> interfaceC80856x = this.f146724d;
            C69718i<Object> c69718i = this.f146728h;
            boolean z14 = this.f146729i;
            TimeUnit timeUnit = this.f146726f;
            AbstractC80857y abstractC80857y = this.f146727g;
            long j14 = this.f146725e;
            int iAddAndGet = 1;
            while (!this.f146731k) {
                boolean z15 = this.f146732l;
                Long l14 = (Long) c69718i.m217691n();
                boolean z16 = l14 == null;
                long jM255829d = abstractC80857y.m255829d(timeUnit);
                if (!z16 && l14.longValue() > jM255829d - j14) {
                    z16 = true;
                }
                if (z15) {
                    if (!z14) {
                        Throwable th4 = this.f146733m;
                        if (th4 != null) {
                            this.f146728h.clear();
                            interfaceC80856x.onError(th4);
                            return;
                        } else if (z16) {
                            interfaceC80856x.onComplete();
                            return;
                        }
                    } else if (z16) {
                        Throwable th5 = this.f146733m;
                        if (th5 != null) {
                            interfaceC80856x.onError(th5);
                            return;
                        } else {
                            interfaceC80856x.onComplete();
                            return;
                        }
                    }
                }
                if (z16) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    c69718i.poll();
                    interfaceC80856x.onNext(c69718i.poll());
                }
            }
            this.f146728h.clear();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146731k) {
                return;
            }
            this.f146731k = true;
            this.f146730j.dispose();
            if (getAndIncrement() == 0) {
                this.f146728h.clear();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146731k;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146732l = true;
            m114075a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146733m = th4;
            this.f146732l = true;
            m114075a();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146728h.m217690m(Long.valueOf(this.f146727g.m255829d(this.f146726f)), t14);
            m114075a();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146730j, interfaceC83962c)) {
                this.f146730j = interfaceC83962c;
                this.f146724d.onSubscribe(this);
            }
        }
    }

    public C38060l3(InterfaceC80854v<T> interfaceC80854v, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, int i14, boolean z14) {
        super(interfaceC80854v);
        this.f146719e = j14;
        this.f146720f = timeUnit;
        this.f146721g = abstractC80857y;
        this.f146722h = i14;
        this.f146723i = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146719e, this.f146720f, this.f146721g, this.f146722h, this.f146723i));
    }
}
