package gt3;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;
import ot3.AbstractC58360a;
import ot3.EnumC58361b;
import pt3.C60980d;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import st3.C69717h;
import st3.C69718i;
import st3.InterfaceC69715f;
import ws3.AbstractC80838f;
import ws3.InterfaceC80841i;
import ys3.C86095a;
import zs3.InterfaceC88511a;

/* compiled from: FlowableOnBackpressureBuffer.java */
/* renamed from: gt3.j */
/* loaded from: classes11.dex */
public final class C30677j<T> extends AbstractC30669b<T, T> {

    /* renamed from: f */
    public final int f114674f;

    /* renamed from: g */
    public final boolean f114675g;

    /* renamed from: h */
    public final boolean f114676h;

    /* renamed from: i */
    public final InterfaceC88511a f114677i;

    /* compiled from: FlowableOnBackpressureBuffer.java */
    /* renamed from: gt3.j$a */
    public static final class a<T> extends AbstractC58360a<T> implements InterfaceC80841i<T> {
        private static final long serialVersionUID = -2514538129242366402L;

        /* renamed from: d */
        public final InterfaceC66731b<? super T> f114678d;

        /* renamed from: e */
        public final InterfaceC69715f<T> f114679e;

        /* renamed from: f */
        public final boolean f114680f;

        /* renamed from: g */
        public final InterfaceC88511a f114681g;

        /* renamed from: h */
        public InterfaceC66732c f114682h;

        /* renamed from: i */
        public volatile boolean f114683i;

        /* renamed from: j */
        public volatile boolean f114684j;

        /* renamed from: k */
        public Throwable f114685k;

        /* renamed from: l */
        public final AtomicLong f114686l = new AtomicLong();

        /* renamed from: m */
        public boolean f114687m;

        public a(InterfaceC66731b<? super T> interfaceC66731b, int i14, boolean z14, boolean z15, InterfaceC88511a interfaceC88511a) {
            this.f114678d = interfaceC66731b;
            this.f114681g = interfaceC88511a;
            this.f114680f = z15;
            this.f114679e = z14 ? new C69718i<>(i14) : new C69717h<>(i14);
        }

        @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
        /* renamed from: a */
        public void mo91540a(InterfaceC66732c interfaceC66732c) {
            if (EnumC58361b.m182629q(this.f114682h, interfaceC66732c)) {
                this.f114682h = interfaceC66732c;
                this.f114678d.mo91540a(this);
                interfaceC66732c.request(Long.MAX_VALUE);
            }
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            if ((i14 & 2) == 0) {
                return 0;
            }
            this.f114687m = true;
            return 2;
        }

        /* renamed from: c */
        public boolean m91568c(boolean z14, boolean z15, InterfaceC66731b<? super T> interfaceC66731b) {
            if (this.f114683i) {
                this.f114679e.clear();
                return true;
            }
            if (!z14) {
                return false;
            }
            if (this.f114680f) {
                if (!z15) {
                    return false;
                }
                Throwable th4 = this.f114685k;
                if (th4 != null) {
                    interfaceC66731b.onError(th4);
                } else {
                    interfaceC66731b.onComplete();
                }
                return true;
            }
            Throwable th5 = this.f114685k;
            if (th5 != null) {
                this.f114679e.clear();
                interfaceC66731b.onError(th5);
                return true;
            }
            if (!z15) {
                return false;
            }
            interfaceC66731b.onComplete();
            return true;
        }

        @Override // rx3.InterfaceC66732c
        public void cancel() {
            if (this.f114683i) {
                return;
            }
            this.f114683i = true;
            this.f114682h.cancel();
            if (this.f114687m || getAndIncrement() != 0) {
                return;
            }
            this.f114679e.clear();
        }

        @Override // st3.InterfaceC69716g
        public void clear() {
            this.f114679e.clear();
        }

        /* renamed from: d */
        public void m91569d() {
            if (getAndIncrement() == 0) {
                InterfaceC69715f<T> interfaceC69715f = this.f114679e;
                InterfaceC66731b<? super T> interfaceC66731b = this.f114678d;
                int iAddAndGet = 1;
                while (!m91568c(this.f114684j, interfaceC69715f.isEmpty(), interfaceC66731b)) {
                    long j14 = this.f114686l.get();
                    long j15 = 0;
                    while (j15 != j14) {
                        boolean z14 = this.f114684j;
                        T tPoll = interfaceC69715f.poll();
                        boolean z15 = tPoll == null;
                        if (m91568c(z14, z15, interfaceC66731b)) {
                            return;
                        }
                        if (z15) {
                            break;
                        }
                        interfaceC66731b.onNext(tPoll);
                        j15++;
                    }
                    if (j15 == j14 && m91568c(this.f114684j, interfaceC69715f.isEmpty(), interfaceC66731b)) {
                        return;
                    }
                    if (j15 != 0 && j14 != Long.MAX_VALUE) {
                        this.f114686l.addAndGet(-j15);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // st3.InterfaceC69716g
        public boolean isEmpty() {
            return this.f114679e.isEmpty();
        }

        @Override // rx3.InterfaceC66731b
        public void onComplete() {
            this.f114684j = true;
            if (this.f114687m) {
                this.f114678d.onComplete();
            } else {
                m91569d();
            }
        }

        @Override // rx3.InterfaceC66731b
        public void onError(Throwable th4) {
            this.f114685k = th4;
            this.f114684j = true;
            if (this.f114687m) {
                this.f114678d.onError(th4);
            } else {
                m91569d();
            }
        }

        @Override // rx3.InterfaceC66731b
        public void onNext(T t14) {
            if (this.f114679e.offer(t14)) {
                if (this.f114687m) {
                    this.f114678d.onNext(null);
                    return;
                } else {
                    m91569d();
                    return;
                }
            }
            this.f114682h.cancel();
            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
            try {
                this.f114681g.run();
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                missingBackpressureException.initCause(th4);
            }
            onError(missingBackpressureException);
        }

        @Override // st3.InterfaceC69716g
        public T poll() {
            return this.f114679e.poll();
        }

        @Override // rx3.InterfaceC66732c
        public void request(long j14) {
            if (this.f114687m || !EnumC58361b.m182628p(j14)) {
                return;
            }
            C60980d.m190442a(this.f114686l, j14);
            m91569d();
        }
    }

    public C30677j(AbstractC80838f<T> abstractC80838f, int i14, boolean z14, boolean z15, InterfaceC88511a interfaceC88511a) {
        super(abstractC80838f);
        this.f114674f = i14;
        this.f114675g = z14;
        this.f114676h = z15;
        this.f114677i = interfaceC88511a;
    }

    @Override // ws3.AbstractC80838f
    /* renamed from: q */
    public void mo91543q(InterfaceC66731b<? super T> interfaceC66731b) {
        this.f114617e.m255806p(new a(interfaceC66731b, this.f114674f, this.f114675g, this.f114676h, this.f114677i));
    }
}
