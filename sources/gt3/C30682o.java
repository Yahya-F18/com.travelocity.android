package gt3;

import java.util.concurrent.atomic.AtomicBoolean;
import ot3.EnumC58361b;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import tt3.C74134a;
import ws3.AbstractC80838f;
import ws3.AbstractC80857y;
import ws3.InterfaceC80841i;

/* compiled from: FlowableUnsubscribeOn.java */
/* renamed from: gt3.o */
/* loaded from: classes11.dex */
public final class C30682o<T> extends AbstractC30669b<T, T> {

    /* renamed from: f */
    public final AbstractC80857y f114706f;

    /* compiled from: FlowableUnsubscribeOn.java */
    /* renamed from: gt3.o$a */
    public static final class a<T> extends AtomicBoolean implements InterfaceC80841i<T>, InterfaceC66732c {
        private static final long serialVersionUID = 1015244841293359600L;

        /* renamed from: d */
        public final InterfaceC66731b<? super T> f114707d;

        /* renamed from: e */
        public final AbstractC80857y f114708e;

        /* renamed from: f */
        public InterfaceC66732c f114709f;

        /* compiled from: FlowableUnsubscribeOn.java */
        /* renamed from: gt3.o$a$a, reason: collision with other inner class name */
        public final class RunnableC89733a implements Runnable {
            public RunnableC89733a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f114709f.cancel();
            }
        }

        public a(InterfaceC66731b<? super T> interfaceC66731b, AbstractC80857y abstractC80857y) {
            this.f114707d = interfaceC66731b;
            this.f114708e = abstractC80857y;
        }

        @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
        /* renamed from: a */
        public void mo91540a(InterfaceC66732c interfaceC66732c) {
            if (EnumC58361b.m182629q(this.f114709f, interfaceC66732c)) {
                this.f114709f = interfaceC66732c;
                this.f114707d.mo91540a(this);
            }
        }

        @Override // rx3.InterfaceC66732c
        public void cancel() {
            if (compareAndSet(false, true)) {
                this.f114708e.mo166889e(new RunnableC89733a());
            }
        }

        @Override // rx3.InterfaceC66731b
        public void onComplete() {
            if (get()) {
                return;
            }
            this.f114707d.onComplete();
        }

        @Override // rx3.InterfaceC66731b
        public void onError(Throwable th4) {
            if (get()) {
                C74134a.m233755t(th4);
            } else {
                this.f114707d.onError(th4);
            }
        }

        @Override // rx3.InterfaceC66731b
        public void onNext(T t14) {
            if (get()) {
                return;
            }
            this.f114707d.onNext(t14);
        }

        @Override // rx3.InterfaceC66732c
        public void request(long j14) {
            this.f114709f.request(j14);
        }
    }

    public C30682o(AbstractC80838f<T> abstractC80838f, AbstractC80857y abstractC80857y) {
        super(abstractC80838f);
        this.f114706f = abstractC80857y;
    }

    @Override // ws3.AbstractC80838f
    /* renamed from: q */
    public void mo91543q(InterfaceC66731b<? super T> interfaceC66731b) {
        this.f114617e.m255806p(new a(interfaceC66731b, this.f114706f));
    }
}
