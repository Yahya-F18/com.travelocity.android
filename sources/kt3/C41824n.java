package kt3;

import at3.C5406f;
import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80857y;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import xs3.InterfaceC83962c;

/* compiled from: SingleSubscribeOn.java */
/* renamed from: kt3.n */
/* loaded from: classes11.dex */
public final class C41824n<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final InterfaceC80834b0<? extends T> f166075d;

    /* renamed from: e */
    public final AbstractC80857y f166076e;

    /* compiled from: SingleSubscribeOn.java */
    /* renamed from: kt3.n$a */
    public static final class a<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80832a0<T>, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;

        /* renamed from: d */
        public final InterfaceC80832a0<? super T> f166077d;

        /* renamed from: e */
        public final C5406f f166078e = new C5406f();

        /* renamed from: f */
        public final InterfaceC80834b0<? extends T> f166079f;

        public a(InterfaceC80832a0<? super T> interfaceC80832a0, InterfaceC80834b0<? extends T> interfaceC80834b0) {
            this.f166077d = interfaceC80832a0;
            this.f166079f = interfaceC80834b0;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
            this.f166078e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            this.f166077d.onError(th4);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            this.f166077d.onSuccess(t14);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f166079f.mo255791a(this);
        }
    }

    public C41824n(InterfaceC80834b0<? extends T> interfaceC80834b0, AbstractC80857y abstractC80857y) {
        this.f166075d = interfaceC80834b0;
        this.f166076e = abstractC80857y;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        a aVar = new a(interfaceC80832a0, this.f166075d);
        interfaceC80832a0.onSubscribe(aVar);
        aVar.f166078e.m25122a(this.f166076e.mo166889e(aVar));
    }
}
