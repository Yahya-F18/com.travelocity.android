package gt3;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;
import ot3.EnumC58361b;
import pt3.C60980d;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import tt3.C74134a;
import ws3.AbstractC80838f;
import ws3.InterfaceC80841i;

/* compiled from: FlowableOnBackpressureError.java */
/* renamed from: gt3.l */
/* loaded from: classes11.dex */
public final class C30679l<T> extends AbstractC30669b<T, T> {

    /* compiled from: FlowableOnBackpressureError.java */
    /* renamed from: gt3.l$a */
    public static final class a<T> extends AtomicLong implements InterfaceC80841i<T>, InterfaceC66732c {
        private static final long serialVersionUID = -3176480756392482682L;

        /* renamed from: d */
        public final InterfaceC66731b<? super T> f114693d;

        /* renamed from: e */
        public InterfaceC66732c f114694e;

        /* renamed from: f */
        public boolean f114695f;

        public a(InterfaceC66731b<? super T> interfaceC66731b) {
            this.f114693d = interfaceC66731b;
        }

        @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
        /* renamed from: a */
        public void mo91540a(InterfaceC66732c interfaceC66732c) {
            if (EnumC58361b.m182629q(this.f114694e, interfaceC66732c)) {
                this.f114694e = interfaceC66732c;
                this.f114693d.mo91540a(this);
                interfaceC66732c.request(Long.MAX_VALUE);
            }
        }

        @Override // rx3.InterfaceC66732c
        public void cancel() {
            this.f114694e.cancel();
        }

        @Override // rx3.InterfaceC66731b
        public void onComplete() {
            if (this.f114695f) {
                return;
            }
            this.f114695f = true;
            this.f114693d.onComplete();
        }

        @Override // rx3.InterfaceC66731b
        public void onError(Throwable th4) {
            if (this.f114695f) {
                C74134a.m233755t(th4);
            } else {
                this.f114695f = true;
                this.f114693d.onError(th4);
            }
        }

        @Override // rx3.InterfaceC66731b
        public void onNext(T t14) {
            if (this.f114695f) {
                return;
            }
            if (get() != 0) {
                this.f114693d.onNext(t14);
                C60980d.m190444c(this, 1L);
            } else {
                this.f114694e.cancel();
                onError(MissingBackpressureException.m105287a());
            }
        }

        @Override // rx3.InterfaceC66732c
        public void request(long j14) {
            if (EnumC58361b.m182628p(j14)) {
                C60980d.m190442a(this, j14);
            }
        }
    }

    public C30679l(AbstractC80838f<T> abstractC80838f) {
        super(abstractC80838f);
    }

    @Override // ws3.AbstractC80838f
    /* renamed from: q */
    public void mo91543q(InterfaceC66731b<? super T> interfaceC66731b) {
        this.f114617e.m255806p(new a(interfaceC66731b));
    }
}
