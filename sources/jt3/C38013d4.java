package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableTimer.java */
/* renamed from: jt3.d4 */
/* loaded from: classes11.dex */
public final class C38013d4 extends AbstractC80849q<Long> {

    /* renamed from: d */
    public final AbstractC80857y f146395d;

    /* renamed from: e */
    public final long f146396e;

    /* renamed from: f */
    public final TimeUnit f146397f;

    /* compiled from: ObservableTimer.java */
    /* renamed from: jt3.d4$a */
    public static final class a extends AtomicReference<InterfaceC83962c> implements InterfaceC83962c, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;

        /* renamed from: d */
        public final InterfaceC80856x<? super Long> f146398d;

        public a(InterfaceC80856x<? super Long> interfaceC80856x) {
            this.f146398d = interfaceC80856x;
        }

        /* renamed from: a */
        public void m114025a(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25110t(this, interfaceC83962c);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get() == EnumC5403c.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (isDisposed()) {
                return;
            }
            this.f146398d.onNext(0L);
            lazySet(EnumC5404d.INSTANCE);
            this.f146398d.onComplete();
        }
    }

    public C38013d4(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        this.f146396e = j14;
        this.f146397f = timeUnit;
        this.f146395d = abstractC80857y;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Long> interfaceC80856x) {
        a aVar = new a(interfaceC80856x);
        interfaceC80856x.onSubscribe(aVar);
        aVar.m114025a(this.f146395d.mo84789f(aVar, this.f146396e, this.f146397f));
    }
}
