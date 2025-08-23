package qs3;

import java.util.concurrent.atomic.AtomicReference;
import js3.AbstractC37964d;
import js3.AbstractC37965e;
import js3.InterfaceC37967g;
import js3.InterfaceC37969i;
import ks3.InterfaceC41706b;
import ns3.C56005e;
import ns3.EnumC56002b;

/* compiled from: SingleSubscribeOn.java */
/* renamed from: qs3.c */
/* loaded from: classes11.dex */
public final class C63022c<T> extends AbstractC37965e<T> {

    /* renamed from: a */
    public final InterfaceC37969i<? extends T> f251452a;

    /* renamed from: b */
    public final AbstractC37964d f251453b;

    /* compiled from: SingleSubscribeOn.java */
    /* renamed from: qs3.c$a */
    public static final class a<T> extends AtomicReference<InterfaceC41706b> implements InterfaceC37967g<T>, InterfaceC41706b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;

        /* renamed from: d */
        public final InterfaceC37967g<? super T> f251454d;

        /* renamed from: e */
        public final C56005e f251455e = new C56005e();

        /* renamed from: f */
        public final InterfaceC37969i<? extends T> f251456f;

        public a(InterfaceC37967g<? super T> interfaceC37967g, InterfaceC37969i<? extends T> interfaceC37969i) {
            this.f251454d = interfaceC37967g;
            this.f251456f = interfaceC37969i;
        }

        @Override // ks3.InterfaceC41706b
        public void dispose() {
            EnumC56002b.m174789a(this);
            this.f251455e.dispose();
        }

        @Override // ks3.InterfaceC41706b
        public boolean isDisposed() {
            return EnumC56002b.m174790b(get());
        }

        @Override // js3.InterfaceC37967g
        public void onError(Throwable th4) {
            this.f251454d.onError(th4);
        }

        @Override // js3.InterfaceC37967g
        public void onSubscribe(InterfaceC41706b interfaceC41706b) {
            EnumC56002b.m174793m(this, interfaceC41706b);
        }

        @Override // js3.InterfaceC37967g
        public void onSuccess(T t14) {
            this.f251454d.onSuccess(t14);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f251456f.mo113801a(this);
        }
    }

    public C63022c(InterfaceC37969i<? extends T> interfaceC37969i, AbstractC37964d abstractC37964d) {
        this.f251452a = interfaceC37969i;
        this.f251453b = abstractC37964d;
    }

    @Override // js3.AbstractC37965e
    /* renamed from: d */
    public void mo113803d(InterfaceC37967g<? super T> interfaceC37967g) {
        a aVar = new a(interfaceC37967g, this.f251452a);
        interfaceC37967g.onSubscribe(aVar);
        aVar.f251455e.m174795a(this.f251453b.mo113796b(aVar));
    }
}
