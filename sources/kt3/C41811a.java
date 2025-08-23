package kt3;

import at3.EnumC5403c;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import xs3.InterfaceC83962c;

/* compiled from: SingleDetach.java */
/* renamed from: kt3.a */
/* loaded from: classes11.dex */
public final class C41811a<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final InterfaceC80834b0<T> f166029d;

    /* compiled from: SingleDetach.java */
    /* renamed from: kt3.a$a */
    public static final class a<T> implements InterfaceC80832a0<T>, InterfaceC83962c {

        /* renamed from: d */
        public InterfaceC80832a0<? super T> f166030d;

        /* renamed from: e */
        public InterfaceC83962c f166031e;

        public a(InterfaceC80832a0<? super T> interfaceC80832a0) {
            this.f166030d = interfaceC80832a0;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f166030d = null;
            this.f166031e.dispose();
            this.f166031e = EnumC5403c.DISPOSED;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f166031e.isDisposed();
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            this.f166031e = EnumC5403c.DISPOSED;
            InterfaceC80832a0<? super T> interfaceC80832a0 = this.f166030d;
            if (interfaceC80832a0 != null) {
                this.f166030d = null;
                interfaceC80832a0.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f166031e, interfaceC83962c)) {
                this.f166031e = interfaceC83962c;
                this.f166030d.onSubscribe(this);
            }
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            this.f166031e = EnumC5403c.DISPOSED;
            InterfaceC80832a0<? super T> interfaceC80832a0 = this.f166030d;
            if (interfaceC80832a0 != null) {
                this.f166030d = null;
                interfaceC80832a0.onSuccess(t14);
            }
        }
    }

    public C41811a(InterfaceC80834b0<T> interfaceC80834b0) {
        this.f166029d = interfaceC80834b0;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        this.f166029d.mo255791a(new a(interfaceC80832a0));
    }
}
