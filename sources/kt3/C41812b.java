package kt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicInteger;
import tt3.C74134a;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;

/* compiled from: SingleDoFinally.java */
/* renamed from: kt3.b */
/* loaded from: classes11.dex */
public final class C41812b<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final InterfaceC80834b0<T> f166032d;

    /* renamed from: e */
    public final InterfaceC88511a f166033e;

    /* compiled from: SingleDoFinally.java */
    /* renamed from: kt3.b$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC80832a0<T>, InterfaceC83962c {
        private static final long serialVersionUID = 4109457741734051389L;

        /* renamed from: d */
        public final InterfaceC80832a0<? super T> f166034d;

        /* renamed from: e */
        public final InterfaceC88511a f166035e;

        /* renamed from: f */
        public InterfaceC83962c f166036f;

        public a(InterfaceC80832a0<? super T> interfaceC80832a0, InterfaceC88511a interfaceC88511a) {
            this.f166034d = interfaceC80832a0;
            this.f166035e = interfaceC88511a;
        }

        /* renamed from: a */
        public void m131666a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f166035e.run();
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    C74134a.m233755t(th4);
                }
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f166036f.dispose();
            m131666a();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f166036f.isDisposed();
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            this.f166034d.onError(th4);
            m131666a();
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f166036f, interfaceC83962c)) {
                this.f166036f = interfaceC83962c;
                this.f166034d.onSubscribe(this);
            }
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            this.f166034d.onSuccess(t14);
            m131666a();
        }
    }

    public C41812b(InterfaceC80834b0<T> interfaceC80834b0, InterfaceC88511a interfaceC88511a) {
        this.f166032d = interfaceC80834b0;
        this.f166033e = interfaceC88511a;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        this.f166032d.mo255791a(new a(interfaceC80832a0, this.f166033e));
    }
}
