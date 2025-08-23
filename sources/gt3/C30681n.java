package gt3;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ot3.EnumC58361b;
import pt3.C60980d;
import rx3.InterfaceC66730a;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import ws3.AbstractC80838f;
import ws3.AbstractC80857y;
import ws3.InterfaceC80841i;

/* compiled from: FlowableSubscribeOn.java */
/* renamed from: gt3.n */
/* loaded from: classes11.dex */
public final class C30681n<T> extends AbstractC30669b<T, T> {

    /* renamed from: f */
    public final AbstractC80857y f114696f;

    /* renamed from: g */
    public final boolean f114697g;

    /* compiled from: FlowableSubscribeOn.java */
    /* renamed from: gt3.n$a */
    public static final class a<T> extends AtomicReference<Thread> implements InterfaceC80841i<T>, InterfaceC66732c, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;

        /* renamed from: d */
        public final InterfaceC66731b<? super T> f114698d;

        /* renamed from: e */
        public final AbstractC80857y.c f114699e;

        /* renamed from: f */
        public final AtomicReference<InterfaceC66732c> f114700f = new AtomicReference<>();

        /* renamed from: g */
        public final AtomicLong f114701g = new AtomicLong();

        /* renamed from: h */
        public final boolean f114702h;

        /* renamed from: i */
        public InterfaceC66730a<T> f114703i;

        /* compiled from: FlowableSubscribeOn.java */
        /* renamed from: gt3.n$a$a, reason: collision with other inner class name */
        public static final class RunnableC89732a implements Runnable {

            /* renamed from: d */
            public final InterfaceC66732c f114704d;

            /* renamed from: e */
            public final long f114705e;

            public RunnableC89732a(InterfaceC66732c interfaceC66732c, long j14) {
                this.f114704d = interfaceC66732c;
                this.f114705e = j14;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f114704d.request(this.f114705e);
            }
        }

        public a(InterfaceC66731b<? super T> interfaceC66731b, AbstractC80857y.c cVar, InterfaceC66730a<T> interfaceC66730a, boolean z14) {
            this.f114698d = interfaceC66731b;
            this.f114699e = cVar;
            this.f114703i = interfaceC66730a;
            this.f114702h = !z14;
        }

        @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
        /* renamed from: a */
        public void mo91540a(InterfaceC66732c interfaceC66732c) {
            if (EnumC58361b.m182627m(this.f114700f, interfaceC66732c)) {
                long andSet = this.f114701g.getAndSet(0L);
                if (andSet != 0) {
                    m91570b(andSet, interfaceC66732c);
                }
            }
        }

        /* renamed from: b */
        public void m91570b(long j14, InterfaceC66732c interfaceC66732c) {
            if (this.f114702h || Thread.currentThread() == get()) {
                interfaceC66732c.request(j14);
            } else {
                this.f114699e.mo166886b(new RunnableC89732a(interfaceC66732c, j14));
            }
        }

        @Override // rx3.InterfaceC66732c
        public void cancel() {
            EnumC58361b.m182623a(this.f114700f);
            this.f114699e.dispose();
        }

        @Override // rx3.InterfaceC66731b
        public void onComplete() {
            this.f114698d.onComplete();
            this.f114699e.dispose();
        }

        @Override // rx3.InterfaceC66731b
        public void onError(Throwable th4) {
            this.f114698d.onError(th4);
            this.f114699e.dispose();
        }

        @Override // rx3.InterfaceC66731b
        public void onNext(T t14) {
            this.f114698d.onNext(t14);
        }

        @Override // rx3.InterfaceC66732c
        public void request(long j14) {
            if (EnumC58361b.m182628p(j14)) {
                InterfaceC66732c interfaceC66732c = this.f114700f.get();
                if (interfaceC66732c != null) {
                    m91570b(j14, interfaceC66732c);
                    return;
                }
                C60980d.m190442a(this.f114701g, j14);
                InterfaceC66732c interfaceC66732c2 = this.f114700f.get();
                if (interfaceC66732c2 != null) {
                    long andSet = this.f114701g.getAndSet(0L);
                    if (andSet != 0) {
                        m91570b(andSet, interfaceC66732c2);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            InterfaceC66730a<T> interfaceC66730a = this.f114703i;
            this.f114703i = null;
            interfaceC66730a.mo76686a(this);
        }
    }

    public C30681n(AbstractC80838f<T> abstractC80838f, AbstractC80857y abstractC80857y, boolean z14) {
        super(abstractC80838f);
        this.f114696f = abstractC80857y;
        this.f114697g = z14;
    }

    @Override // ws3.AbstractC80838f
    /* renamed from: q */
    public void mo91543q(InterfaceC66731b<? super T> interfaceC66731b) {
        AbstractC80857y.c cVarMo84788c = this.f114696f.mo84788c();
        a aVar = new a(interfaceC66731b, cVarMo84788c, this.f114617e, this.f114697g);
        interfaceC66731b.mo91540a(aVar);
        cVarMo84788c.mo166886b(aVar);
    }
}
