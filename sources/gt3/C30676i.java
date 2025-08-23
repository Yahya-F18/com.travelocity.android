package gt3;

import io.reactivex.rxjava3.exceptions.QueueOverflowException;
import java.util.concurrent.atomic.AtomicLong;
import ot3.AbstractC58360a;
import ot3.EnumC58361b;
import pt3.C60980d;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import st3.C69717h;
import st3.InterfaceC69710a;
import st3.InterfaceC69713d;
import st3.InterfaceC69716g;
import tt3.C74134a;
import ws3.AbstractC80838f;
import ws3.AbstractC80857y;
import ws3.InterfaceC80841i;
import ys3.C86095a;

/* compiled from: FlowableObserveOn.java */
/* renamed from: gt3.i */
/* loaded from: classes11.dex */
public final class C30676i<T> extends AbstractC30669b<T, T> {

    /* renamed from: f */
    public final AbstractC80857y f114655f;

    /* renamed from: g */
    public final boolean f114656g;

    /* renamed from: h */
    public final int f114657h;

    /* compiled from: FlowableObserveOn.java */
    /* renamed from: gt3.i$a */
    public static abstract class a<T> extends AbstractC58360a<T> implements InterfaceC80841i<T>, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;

        /* renamed from: d */
        public final AbstractC80857y.c f114658d;

        /* renamed from: e */
        public final boolean f114659e;

        /* renamed from: f */
        public final int f114660f;

        /* renamed from: g */
        public final int f114661g;

        /* renamed from: h */
        public final AtomicLong f114662h = new AtomicLong();

        /* renamed from: i */
        public InterfaceC66732c f114663i;

        /* renamed from: j */
        public InterfaceC69716g<T> f114664j;

        /* renamed from: k */
        public volatile boolean f114665k;

        /* renamed from: l */
        public volatile boolean f114666l;

        /* renamed from: m */
        public Throwable f114667m;

        /* renamed from: n */
        public int f114668n;

        /* renamed from: o */
        public long f114669o;

        /* renamed from: p */
        public boolean f114670p;

        public a(AbstractC80857y.c cVar, boolean z14, int i14) {
            this.f114658d = cVar;
            this.f114659e = z14;
            this.f114660f = i14;
            this.f114661g = i14 - (i14 >> 2);
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public final int mo25117b(int i14) {
            if ((i14 & 2) == 0) {
                return 0;
            }
            this.f114670p = true;
            return 2;
        }

        /* renamed from: c */
        public final boolean m91563c(boolean z14, boolean z15, InterfaceC66731b<?> interfaceC66731b) {
            if (this.f114665k) {
                clear();
                return true;
            }
            if (!z14) {
                return false;
            }
            if (this.f114659e) {
                if (!z15) {
                    return false;
                }
                this.f114665k = true;
                Throwable th4 = this.f114667m;
                if (th4 != null) {
                    interfaceC66731b.onError(th4);
                } else {
                    interfaceC66731b.onComplete();
                }
                this.f114658d.dispose();
                return true;
            }
            Throwable th5 = this.f114667m;
            if (th5 != null) {
                this.f114665k = true;
                clear();
                interfaceC66731b.onError(th5);
                this.f114658d.dispose();
                return true;
            }
            if (!z15) {
                return false;
            }
            this.f114665k = true;
            interfaceC66731b.onComplete();
            this.f114658d.dispose();
            return true;
        }

        @Override // rx3.InterfaceC66732c
        public final void cancel() {
            if (this.f114665k) {
                return;
            }
            this.f114665k = true;
            this.f114663i.cancel();
            this.f114658d.dispose();
            if (this.f114670p || getAndIncrement() != 0) {
                return;
            }
            this.f114664j.clear();
        }

        @Override // st3.InterfaceC69716g
        public final void clear() {
            this.f114664j.clear();
        }

        /* renamed from: d */
        public abstract void mo91564d();

        /* renamed from: e */
        public abstract void mo91565e();

        /* renamed from: f */
        public abstract void mo91566f();

        /* renamed from: g */
        public final void m91567g() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.f114658d.mo166886b(this);
        }

        @Override // st3.InterfaceC69716g
        public final boolean isEmpty() {
            return this.f114664j.isEmpty();
        }

        @Override // rx3.InterfaceC66731b
        public final void onComplete() {
            if (this.f114666l) {
                return;
            }
            this.f114666l = true;
            m91567g();
        }

        @Override // rx3.InterfaceC66731b
        public final void onError(Throwable th4) {
            if (this.f114666l) {
                C74134a.m233755t(th4);
                return;
            }
            this.f114667m = th4;
            this.f114666l = true;
            m91567g();
        }

        @Override // rx3.InterfaceC66731b
        public final void onNext(T t14) {
            if (this.f114666l) {
                return;
            }
            if (this.f114668n == 2) {
                m91567g();
                return;
            }
            if (!this.f114664j.offer(t14)) {
                this.f114663i.cancel();
                this.f114667m = new QueueOverflowException();
                this.f114666l = true;
            }
            m91567g();
        }

        @Override // rx3.InterfaceC66732c
        public final void request(long j14) {
            if (EnumC58361b.m182628p(j14)) {
                C60980d.m190442a(this.f114662h, j14);
                m91567g();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f114670p) {
                mo91565e();
            } else if (this.f114668n == 1) {
                mo91566f();
            } else {
                mo91564d();
            }
        }
    }

    /* compiled from: FlowableObserveOn.java */
    /* renamed from: gt3.i$b */
    public static final class b<T> extends a<T> {
        private static final long serialVersionUID = 644624475404284533L;

        /* renamed from: q */
        public final InterfaceC69710a<? super T> f114671q;

        /* renamed from: r */
        public long f114672r;

        public b(InterfaceC69710a<? super T> interfaceC69710a, AbstractC80857y.c cVar, boolean z14, int i14) {
            super(cVar, z14, i14);
            this.f114671q = interfaceC69710a;
        }

        @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
        /* renamed from: a */
        public void mo91540a(InterfaceC66732c interfaceC66732c) {
            if (EnumC58361b.m182629q(this.f114663i, interfaceC66732c)) {
                this.f114663i = interfaceC66732c;
                if (interfaceC66732c instanceof InterfaceC69713d) {
                    InterfaceC69713d interfaceC69713d = (InterfaceC69713d) interfaceC66732c;
                    int iMo25117b = interfaceC69713d.mo25117b(7);
                    if (iMo25117b == 1) {
                        this.f114668n = 1;
                        this.f114664j = interfaceC69713d;
                        this.f114666l = true;
                        this.f114671q.mo91540a(this);
                        return;
                    }
                    if (iMo25117b == 2) {
                        this.f114668n = 2;
                        this.f114664j = interfaceC69713d;
                        this.f114671q.mo91540a(this);
                        interfaceC66732c.request(this.f114660f);
                        return;
                    }
                }
                this.f114664j = new C69717h(this.f114660f);
                this.f114671q.mo91540a(this);
                interfaceC66732c.request(this.f114660f);
            }
        }

        @Override // gt3.C30676i.a
        /* renamed from: d */
        public void mo91564d() {
            InterfaceC69710a<? super T> interfaceC69710a = this.f114671q;
            InterfaceC69716g<T> interfaceC69716g = this.f114664j;
            long j14 = this.f114669o;
            long j15 = this.f114672r;
            int iAddAndGet = 1;
            do {
                long j16 = this.f114662h.get();
                while (j14 != j16) {
                    boolean z14 = this.f114666l;
                    try {
                        T tPoll = interfaceC69716g.poll();
                        boolean z15 = tPoll == null;
                        if (m91563c(z14, z15, interfaceC69710a)) {
                            return;
                        }
                        if (z15) {
                            break;
                        }
                        if (interfaceC69710a.mo91562p(tPoll)) {
                            j14++;
                        }
                        j15++;
                        if (j15 == this.f114661g) {
                            this.f114663i.request(j15);
                            j15 = 0;
                        }
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        this.f114665k = true;
                        this.f114663i.cancel();
                        interfaceC69716g.clear();
                        interfaceC69710a.onError(th4);
                        this.f114658d.dispose();
                        return;
                    }
                }
                if (j14 == j16 && m91563c(this.f114666l, interfaceC69716g.isEmpty(), interfaceC69710a)) {
                    return;
                }
                this.f114669o = j14;
                this.f114672r = j15;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // gt3.C30676i.a
        /* renamed from: e */
        public void mo91565e() {
            int iAddAndGet = 1;
            while (!this.f114665k) {
                boolean z14 = this.f114666l;
                this.f114671q.onNext(null);
                if (z14) {
                    this.f114665k = true;
                    Throwable th4 = this.f114667m;
                    if (th4 != null) {
                        this.f114671q.onError(th4);
                    } else {
                        this.f114671q.onComplete();
                    }
                    this.f114658d.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // gt3.C30676i.a
        /* renamed from: f */
        public void mo91566f() {
            InterfaceC69710a<? super T> interfaceC69710a = this.f114671q;
            InterfaceC69716g<T> interfaceC69716g = this.f114664j;
            long j14 = this.f114669o;
            int iAddAndGet = 1;
            do {
                long j15 = this.f114662h.get();
                while (j14 != j15) {
                    try {
                        T tPoll = interfaceC69716g.poll();
                        if (this.f114665k) {
                            return;
                        }
                        if (tPoll == null) {
                            this.f114665k = true;
                            interfaceC69710a.onComplete();
                            this.f114658d.dispose();
                            return;
                        } else if (interfaceC69710a.mo91562p(tPoll)) {
                            j14++;
                        }
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        this.f114665k = true;
                        this.f114663i.cancel();
                        interfaceC69710a.onError(th4);
                        this.f114658d.dispose();
                        return;
                    }
                }
                if (this.f114665k) {
                    return;
                }
                if (interfaceC69716g.isEmpty()) {
                    this.f114665k = true;
                    interfaceC69710a.onComplete();
                    this.f114658d.dispose();
                    return;
                }
                this.f114669o = j14;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // st3.InterfaceC69716g
        public T poll() throws Throwable {
            T tPoll = this.f114664j.poll();
            if (tPoll != null && this.f114668n != 1) {
                long j14 = this.f114672r + 1;
                if (j14 == this.f114661g) {
                    this.f114672r = 0L;
                    this.f114663i.request(j14);
                    return tPoll;
                }
                this.f114672r = j14;
            }
            return tPoll;
        }
    }

    /* compiled from: FlowableObserveOn.java */
    /* renamed from: gt3.i$c */
    public static final class c<T> extends a<T> {
        private static final long serialVersionUID = -4547113800637756442L;

        /* renamed from: q */
        public final InterfaceC66731b<? super T> f114673q;

        public c(InterfaceC66731b<? super T> interfaceC66731b, AbstractC80857y.c cVar, boolean z14, int i14) {
            super(cVar, z14, i14);
            this.f114673q = interfaceC66731b;
        }

        @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
        /* renamed from: a */
        public void mo91540a(InterfaceC66732c interfaceC66732c) {
            if (EnumC58361b.m182629q(this.f114663i, interfaceC66732c)) {
                this.f114663i = interfaceC66732c;
                if (interfaceC66732c instanceof InterfaceC69713d) {
                    InterfaceC69713d interfaceC69713d = (InterfaceC69713d) interfaceC66732c;
                    int iMo25117b = interfaceC69713d.mo25117b(7);
                    if (iMo25117b == 1) {
                        this.f114668n = 1;
                        this.f114664j = interfaceC69713d;
                        this.f114666l = true;
                        this.f114673q.mo91540a(this);
                        return;
                    }
                    if (iMo25117b == 2) {
                        this.f114668n = 2;
                        this.f114664j = interfaceC69713d;
                        this.f114673q.mo91540a(this);
                        interfaceC66732c.request(this.f114660f);
                        return;
                    }
                }
                this.f114664j = new C69717h(this.f114660f);
                this.f114673q.mo91540a(this);
                interfaceC66732c.request(this.f114660f);
            }
        }

        @Override // gt3.C30676i.a
        /* renamed from: d */
        public void mo91564d() {
            InterfaceC66731b<? super T> interfaceC66731b = this.f114673q;
            InterfaceC69716g<T> interfaceC69716g = this.f114664j;
            long j14 = this.f114669o;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.f114662h.get();
                while (j14 != jAddAndGet) {
                    boolean z14 = this.f114666l;
                    try {
                        T tPoll = interfaceC69716g.poll();
                        boolean z15 = tPoll == null;
                        if (m91563c(z14, z15, interfaceC66731b)) {
                            return;
                        }
                        if (z15) {
                            break;
                        }
                        interfaceC66731b.onNext(tPoll);
                        j14++;
                        if (j14 == this.f114661g) {
                            if (jAddAndGet != Long.MAX_VALUE) {
                                jAddAndGet = this.f114662h.addAndGet(-j14);
                            }
                            this.f114663i.request(j14);
                            j14 = 0;
                        }
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        this.f114665k = true;
                        this.f114663i.cancel();
                        interfaceC69716g.clear();
                        interfaceC66731b.onError(th4);
                        this.f114658d.dispose();
                        return;
                    }
                }
                if (j14 == jAddAndGet && m91563c(this.f114666l, interfaceC69716g.isEmpty(), interfaceC66731b)) {
                    return;
                }
                int i14 = get();
                if (iAddAndGet == i14) {
                    this.f114669o = j14;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i14;
                }
            }
        }

        @Override // gt3.C30676i.a
        /* renamed from: e */
        public void mo91565e() {
            int iAddAndGet = 1;
            while (!this.f114665k) {
                boolean z14 = this.f114666l;
                this.f114673q.onNext(null);
                if (z14) {
                    this.f114665k = true;
                    Throwable th4 = this.f114667m;
                    if (th4 != null) {
                        this.f114673q.onError(th4);
                    } else {
                        this.f114673q.onComplete();
                    }
                    this.f114658d.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // gt3.C30676i.a
        /* renamed from: f */
        public void mo91566f() {
            InterfaceC66731b<? super T> interfaceC66731b = this.f114673q;
            InterfaceC69716g<T> interfaceC69716g = this.f114664j;
            long j14 = this.f114669o;
            int iAddAndGet = 1;
            do {
                long j15 = this.f114662h.get();
                while (j14 != j15) {
                    try {
                        T tPoll = interfaceC69716g.poll();
                        if (this.f114665k) {
                            return;
                        }
                        if (tPoll == null) {
                            this.f114665k = true;
                            interfaceC66731b.onComplete();
                            this.f114658d.dispose();
                            return;
                        }
                        interfaceC66731b.onNext(tPoll);
                        j14++;
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        this.f114665k = true;
                        this.f114663i.cancel();
                        interfaceC66731b.onError(th4);
                        this.f114658d.dispose();
                        return;
                    }
                }
                if (this.f114665k) {
                    return;
                }
                if (interfaceC69716g.isEmpty()) {
                    this.f114665k = true;
                    interfaceC66731b.onComplete();
                    this.f114658d.dispose();
                    return;
                }
                this.f114669o = j14;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // st3.InterfaceC69716g
        public T poll() throws Throwable {
            T tPoll = this.f114664j.poll();
            if (tPoll != null && this.f114668n != 1) {
                long j14 = this.f114669o + 1;
                if (j14 == this.f114661g) {
                    this.f114669o = 0L;
                    this.f114663i.request(j14);
                    return tPoll;
                }
                this.f114669o = j14;
            }
            return tPoll;
        }
    }

    public C30676i(AbstractC80838f<T> abstractC80838f, AbstractC80857y abstractC80857y, boolean z14, int i14) {
        super(abstractC80838f);
        this.f114655f = abstractC80857y;
        this.f114656g = z14;
        this.f114657h = i14;
    }

    @Override // ws3.AbstractC80838f
    /* renamed from: q */
    public void mo91543q(InterfaceC66731b<? super T> interfaceC66731b) {
        AbstractC80857y.c cVarMo84788c = this.f114655f.mo84788c();
        if (interfaceC66731b instanceof InterfaceC69710a) {
            this.f114617e.m255806p(new b((InterfaceC69710a) interfaceC66731b, cVarMo84788c, this.f114656g, this.f114657h));
        } else {
            this.f114617e.m255806p(new c(interfaceC66731b, cVarMo84788c, this.f114656g, this.f114657h));
        }
    }
}
