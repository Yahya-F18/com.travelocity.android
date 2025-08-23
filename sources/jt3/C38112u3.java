package jt3;

import at3.EnumC5403c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import st3.C69718i;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableTakeLastTimed.java */
/* renamed from: jt3.u3 */
/* loaded from: classes11.dex */
public final class C38112u3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final long f147273e;

    /* renamed from: f */
    public final long f147274f;

    /* renamed from: g */
    public final TimeUnit f147275g;

    /* renamed from: h */
    public final AbstractC80857y f147276h;

    /* renamed from: i */
    public final int f147277i;

    /* renamed from: j */
    public final boolean f147278j;

    /* compiled from: ObservableTakeLastTimed.java */
    /* renamed from: jt3.u3$a */
    public static final class a<T> extends AtomicBoolean implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -5677354903406201275L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147279d;

        /* renamed from: e */
        public final long f147280e;

        /* renamed from: f */
        public final long f147281f;

        /* renamed from: g */
        public final TimeUnit f147282g;

        /* renamed from: h */
        public final AbstractC80857y f147283h;

        /* renamed from: i */
        public final C69718i<Object> f147284i;

        /* renamed from: j */
        public final boolean f147285j;

        /* renamed from: k */
        public InterfaceC83962c f147286k;

        /* renamed from: l */
        public volatile boolean f147287l;

        /* renamed from: m */
        public Throwable f147288m;

        public a(InterfaceC80856x<? super T> interfaceC80856x, long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y, int i14, boolean z14) {
            this.f147279d = interfaceC80856x;
            this.f147280e = j14;
            this.f147281f = j15;
            this.f147282g = timeUnit;
            this.f147283h = abstractC80857y;
            this.f147284i = new C69718i<>(i14);
            this.f147285j = z14;
        }

        /* renamed from: a */
        public void m114197a() {
            Throwable th4;
            if (compareAndSet(false, true)) {
                InterfaceC80856x<? super T> interfaceC80856x = this.f147279d;
                C69718i<Object> c69718i = this.f147284i;
                boolean z14 = this.f147285j;
                long jM255829d = this.f147283h.m255829d(this.f147282g) - this.f147281f;
                while (!this.f147287l) {
                    if (!z14 && (th4 = this.f147288m) != null) {
                        c69718i.clear();
                        interfaceC80856x.onError(th4);
                        return;
                    }
                    Object objPoll = c69718i.poll();
                    if (objPoll == null) {
                        Throwable th5 = this.f147288m;
                        if (th5 != null) {
                            interfaceC80856x.onError(th5);
                            return;
                        } else {
                            interfaceC80856x.onComplete();
                            return;
                        }
                    }
                    Object objPoll2 = c69718i.poll();
                    if (((Long) objPoll).longValue() >= jM255829d) {
                        interfaceC80856x.onNext(objPoll2);
                    }
                }
                c69718i.clear();
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f147287l) {
                return;
            }
            this.f147287l = true;
            this.f147286k.dispose();
            if (compareAndSet(false, true)) {
                this.f147284i.clear();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147287l;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            m114197a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147288m = th4;
            m114197a();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            C69718i<Object> c69718i = this.f147284i;
            long jM255829d = this.f147283h.m255829d(this.f147282g);
            long j14 = this.f147281f;
            long j15 = this.f147280e;
            boolean z14 = j15 == Long.MAX_VALUE;
            c69718i.m217690m(Long.valueOf(jM255829d), t14);
            while (!c69718i.isEmpty()) {
                if (((Long) c69718i.m217691n()).longValue() > jM255829d - j14 && (z14 || (c69718i.m217693p() >> 1) <= j15)) {
                    return;
                }
                c69718i.poll();
                c69718i.poll();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147286k, interfaceC83962c)) {
                this.f147286k = interfaceC83962c;
                this.f147279d.onSubscribe(this);
            }
        }
    }

    public C38112u3(InterfaceC80854v<T> interfaceC80854v, long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y, int i14, boolean z14) {
        super(interfaceC80854v);
        this.f147273e = j14;
        this.f147274f = j15;
        this.f147275g = timeUnit;
        this.f147276h = abstractC80857y;
        this.f147277i = i14;
        this.f147278j = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147273e, this.f147274f, this.f147275g, this.f147276h, this.f147277i, this.f147278j));
    }
}
