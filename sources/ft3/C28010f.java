package ft3;

import at3.EnumC5403c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80833b;
import ws3.AbstractC80857y;
import ws3.InterfaceC80835c;
import xs3.InterfaceC83962c;

/* compiled from: CompletableTimer.java */
/* renamed from: ft3.f */
/* loaded from: classes11.dex */
public final class C28010f extends AbstractC80833b {

    /* renamed from: d */
    public final long f103822d;

    /* renamed from: e */
    public final TimeUnit f103823e;

    /* renamed from: f */
    public final AbstractC80857y f103824f;

    /* compiled from: CompletableTimer.java */
    /* renamed from: ft3.f$a */
    public static final class a extends AtomicReference<InterfaceC83962c> implements InterfaceC83962c, Runnable {
        private static final long serialVersionUID = 3167244060586201109L;

        /* renamed from: d */
        public final InterfaceC80835c f103825d;

        public a(InterfaceC80835c interfaceC80835c) {
            this.f103825d = interfaceC80835c;
        }

        /* renamed from: a */
        public void m83421a(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25106p(this, interfaceC83962c);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f103825d.onComplete();
        }
    }

    public C28010f(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        this.f103822d = j14;
        this.f103823e = timeUnit;
        this.f103824f = abstractC80857y;
    }

    @Override // ws3.AbstractC80833b
    /* renamed from: i */
    public void mo83420i(InterfaceC80835c interfaceC80835c) {
        a aVar = new a(interfaceC80835c);
        interfaceC80835c.onSubscribe(aVar);
        aVar.m83421a(this.f103824f.mo84789f(aVar, this.f103822d, this.f103823e));
    }
}
