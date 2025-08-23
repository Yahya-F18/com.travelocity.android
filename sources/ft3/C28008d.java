package ft3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80833b;
import ws3.AbstractC80857y;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80836d;
import xs3.InterfaceC83962c;

/* compiled from: CompletableObserveOn.java */
/* renamed from: ft3.d */
/* loaded from: classes11.dex */
public final class C28008d extends AbstractC80833b {

    /* renamed from: d */
    public final InterfaceC80836d f103812d;

    /* renamed from: e */
    public final AbstractC80857y f103813e;

    /* compiled from: CompletableObserveOn.java */
    /* renamed from: ft3.d$a */
    public static final class a extends AtomicReference<InterfaceC83962c> implements InterfaceC80835c, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;

        /* renamed from: d */
        public final InterfaceC80835c f103814d;

        /* renamed from: e */
        public final AbstractC80857y f103815e;

        /* renamed from: f */
        public Throwable f103816f;

        public a(InterfaceC80835c interfaceC80835c, AbstractC80857y abstractC80857y) {
            this.f103814d = interfaceC80835c;
            this.f103815e = abstractC80857y;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80835c, ws3.InterfaceC80843k
        public void onComplete() {
            EnumC5403c.m25106p(this, this.f103815e.mo166889e(this));
        }

        @Override // ws3.InterfaceC80835c
        public void onError(Throwable th4) {
            this.f103816f = th4;
            EnumC5403c.m25106p(this, this.f103815e.mo166889e(this));
        }

        @Override // ws3.InterfaceC80835c
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25109s(this, interfaceC83962c)) {
                this.f103814d.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th4 = this.f103816f;
            if (th4 == null) {
                this.f103814d.onComplete();
            } else {
                this.f103816f = null;
                this.f103814d.onError(th4);
            }
        }
    }

    public C28008d(InterfaceC80836d interfaceC80836d, AbstractC80857y abstractC80857y) {
        this.f103812d = interfaceC80836d;
        this.f103813e = abstractC80857y;
    }

    @Override // ws3.AbstractC80833b
    /* renamed from: i */
    public void mo83420i(InterfaceC80835c interfaceC80835c) {
        this.f103812d.mo255785a(new a(interfaceC80835c, this.f103813e));
    }
}
