package gt3;

import java.util.concurrent.atomic.AtomicLong;
import ot3.EnumC58361b;
import pt3.C60980d;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import tt3.C74134a;
import ws3.AbstractC80838f;
import ws3.InterfaceC80841i;
import ys3.C86095a;
import zs3.InterfaceC88517g;

/* compiled from: FlowableOnBackpressureDrop.java */
/* renamed from: gt3.k */
/* loaded from: classes11.dex */
public final class C30678k<T> extends AbstractC30669b<T, T> implements InterfaceC88517g<T> {

    /* renamed from: f */
    public final InterfaceC88517g<? super T> f114688f;

    /* compiled from: FlowableOnBackpressureDrop.java */
    /* renamed from: gt3.k$a */
    public static final class a<T> extends AtomicLong implements InterfaceC80841i<T>, InterfaceC66732c {
        private static final long serialVersionUID = -6246093802440953054L;

        /* renamed from: d */
        public final InterfaceC66731b<? super T> f114689d;

        /* renamed from: e */
        public final InterfaceC88517g<? super T> f114690e;

        /* renamed from: f */
        public InterfaceC66732c f114691f;

        /* renamed from: g */
        public boolean f114692g;

        public a(InterfaceC66731b<? super T> interfaceC66731b, InterfaceC88517g<? super T> interfaceC88517g) {
            this.f114689d = interfaceC66731b;
            this.f114690e = interfaceC88517g;
        }

        @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
        /* renamed from: a */
        public void mo91540a(InterfaceC66732c interfaceC66732c) {
            if (EnumC58361b.m182629q(this.f114691f, interfaceC66732c)) {
                this.f114691f = interfaceC66732c;
                this.f114689d.mo91540a(this);
                interfaceC66732c.request(Long.MAX_VALUE);
            }
        }

        @Override // rx3.InterfaceC66732c
        public void cancel() {
            this.f114691f.cancel();
        }

        @Override // rx3.InterfaceC66731b
        public void onComplete() {
            if (this.f114692g) {
                return;
            }
            this.f114692g = true;
            this.f114689d.onComplete();
        }

        @Override // rx3.InterfaceC66731b
        public void onError(Throwable th4) {
            if (this.f114692g) {
                C74134a.m233755t(th4);
            } else {
                this.f114692g = true;
                this.f114689d.onError(th4);
            }
        }

        @Override // rx3.InterfaceC66731b
        public void onNext(T t14) {
            if (this.f114692g) {
                return;
            }
            if (get() != 0) {
                this.f114689d.onNext(t14);
                C60980d.m190444c(this, 1L);
                return;
            }
            try {
                this.f114690e.accept(t14);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                cancel();
                onError(th4);
            }
        }

        @Override // rx3.InterfaceC66732c
        public void request(long j14) {
            if (EnumC58361b.m182628p(j14)) {
                C60980d.m190442a(this, j14);
            }
        }
    }

    public C30678k(AbstractC80838f<T> abstractC80838f) {
        super(abstractC80838f);
        this.f114688f = this;
    }

    @Override // ws3.AbstractC80838f
    /* renamed from: q */
    public void mo91543q(InterfaceC66731b<? super T> interfaceC66731b) {
        this.f114617e.m255806p(new a(interfaceC66731b, this.f114688f));
    }

    @Override // zs3.InterfaceC88517g
    public void accept(T t14) {
    }
}
