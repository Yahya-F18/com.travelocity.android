package ft3;

import at3.C5406f;
import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80833b;
import ws3.AbstractC80857y;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80836d;
import xs3.InterfaceC83962c;

/* compiled from: CompletableSubscribeOn.java */
/* renamed from: ft3.e */
/* loaded from: classes11.dex */
public final class C28009e extends AbstractC80833b {

    /* renamed from: d */
    public final InterfaceC80836d f103817d;

    /* renamed from: e */
    public final AbstractC80857y f103818e;

    /* compiled from: CompletableSubscribeOn.java */
    /* renamed from: ft3.e$a */
    public static final class a extends AtomicReference<InterfaceC83962c> implements InterfaceC80835c, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;

        /* renamed from: d */
        public final InterfaceC80835c f103819d;

        /* renamed from: e */
        public final C5406f f103820e = new C5406f();

        /* renamed from: f */
        public final InterfaceC80836d f103821f;

        public a(InterfaceC80835c interfaceC80835c, InterfaceC80836d interfaceC80836d) {
            this.f103819d = interfaceC80835c;
            this.f103821f = interfaceC80836d;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
            this.f103820e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80835c, ws3.InterfaceC80843k
        public void onComplete() {
            this.f103819d.onComplete();
        }

        @Override // ws3.InterfaceC80835c
        public void onError(Throwable th4) {
            this.f103819d.onError(th4);
        }

        @Override // ws3.InterfaceC80835c
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103821f.mo255785a(this);
        }
    }

    public C28009e(InterfaceC80836d interfaceC80836d, AbstractC80857y abstractC80857y) {
        this.f103817d = interfaceC80836d;
        this.f103818e = abstractC80857y;
    }

    @Override // ws3.AbstractC80833b
    /* renamed from: i */
    public void mo83420i(InterfaceC80835c interfaceC80835c) {
        a aVar = new a(interfaceC80835c, this.f103817d);
        interfaceC80835c.onSubscribe(aVar);
        aVar.f103820e.m25122a(this.f103818e.mo166889e(aVar));
    }
}
