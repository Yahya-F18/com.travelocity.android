package kt3;

import at3.EnumC5403c;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: SingleFlatMap.java */
/* renamed from: kt3.g */
/* loaded from: classes11.dex */
public final class C41817g<T, R> extends AbstractC80858z<R> {

    /* renamed from: d */
    public final InterfaceC80834b0<? extends T> f166051d;

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> f166052e;

    /* compiled from: SingleFlatMap.java */
    /* renamed from: kt3.g$a */
    public static final class a<T, R> extends AtomicReference<InterfaceC83962c> implements InterfaceC80832a0<T>, InterfaceC83962c {
        private static final long serialVersionUID = 3258103020495908596L;

        /* renamed from: d */
        public final InterfaceC80832a0<? super R> f166053d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> f166054e;

        /* compiled from: SingleFlatMap.java */
        /* renamed from: kt3.g$a$a, reason: collision with other inner class name */
        public static final class C89892a<R> implements InterfaceC80832a0<R> {

            /* renamed from: d */
            public final AtomicReference<InterfaceC83962c> f166055d;

            /* renamed from: e */
            public final InterfaceC80832a0<? super R> f166056e;

            public C89892a(AtomicReference<InterfaceC83962c> atomicReference, InterfaceC80832a0<? super R> interfaceC80832a0) {
                this.f166055d = atomicReference;
                this.f166056e = interfaceC80832a0;
            }

            @Override // ws3.InterfaceC80832a0
            public void onError(Throwable th4) {
                this.f166056e.onError(th4);
            }

            @Override // ws3.InterfaceC80832a0
            public void onSubscribe(InterfaceC83962c interfaceC83962c) {
                EnumC5403c.m25106p(this.f166055d, interfaceC83962c);
            }

            @Override // ws3.InterfaceC80832a0
            public void onSuccess(R r14) {
                this.f166056e.onSuccess(r14);
            }
        }

        public a(InterfaceC80832a0<? super R> interfaceC80832a0, InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o) {
            this.f166053d = interfaceC80832a0;
            this.f166054e = interfaceC88525o;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            this.f166053d.onError(th4);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25109s(this, interfaceC83962c)) {
                this.f166053d.onSubscribe(this);
            }
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            try {
                InterfaceC80834b0<? extends R> interfaceC80834b0Apply = this.f166054e.apply(t14);
                Objects.requireNonNull(interfaceC80834b0Apply, "The single returned by the mapper is null");
                InterfaceC80834b0<? extends R> interfaceC80834b0 = interfaceC80834b0Apply;
                if (isDisposed()) {
                    return;
                }
                interfaceC80834b0.mo255791a(new C89892a(this, this.f166053d));
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f166053d.onError(th4);
            }
        }
    }

    public C41817g(InterfaceC80834b0<? extends T> interfaceC80834b0, InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o) {
        this.f166052e = interfaceC88525o;
        this.f166051d = interfaceC80834b0;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super R> interfaceC80832a0) {
        this.f166051d.mo255791a(new a(interfaceC80832a0, this.f166052e));
    }
}
