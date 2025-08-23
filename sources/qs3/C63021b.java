package qs3;

import java.util.concurrent.atomic.AtomicReference;
import js3.AbstractC37964d;
import js3.AbstractC37965e;
import js3.InterfaceC37967g;
import js3.InterfaceC37969i;
import ks3.InterfaceC41706b;
import ns3.EnumC56002b;

/* compiled from: SingleObserveOn.java */
/* renamed from: qs3.b */
/* loaded from: classes11.dex */
public final class C63021b<T> extends AbstractC37965e<T> {

    /* renamed from: a */
    public final InterfaceC37969i<T> f251446a;

    /* renamed from: b */
    public final AbstractC37964d f251447b;

    /* compiled from: SingleObserveOn.java */
    /* renamed from: qs3.b$a */
    public static final class a<T> extends AtomicReference<InterfaceC41706b> implements InterfaceC37967g<T>, InterfaceC41706b, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;

        /* renamed from: d */
        public final InterfaceC37967g<? super T> f251448d;

        /* renamed from: e */
        public final AbstractC37964d f251449e;

        /* renamed from: f */
        public T f251450f;

        /* renamed from: g */
        public Throwable f251451g;

        public a(InterfaceC37967g<? super T> interfaceC37967g, AbstractC37964d abstractC37964d) {
            this.f251448d = interfaceC37967g;
            this.f251449e = abstractC37964d;
        }

        @Override // ks3.InterfaceC41706b
        public void dispose() {
            EnumC56002b.m174789a(this);
        }

        @Override // ks3.InterfaceC41706b
        public boolean isDisposed() {
            return EnumC56002b.m174790b(get());
        }

        @Override // js3.InterfaceC37967g
        public void onError(Throwable th4) {
            this.f251451g = th4;
            EnumC56002b.m174791i(this, this.f251449e.mo113796b(this));
        }

        @Override // js3.InterfaceC37967g
        public void onSubscribe(InterfaceC41706b interfaceC41706b) {
            if (EnumC56002b.m174793m(this, interfaceC41706b)) {
                this.f251448d.onSubscribe(this);
            }
        }

        @Override // js3.InterfaceC37967g
        public void onSuccess(T t14) {
            this.f251450f = t14;
            EnumC56002b.m174791i(this, this.f251449e.mo113796b(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th4 = this.f251451g;
            if (th4 != null) {
                this.f251448d.onError(th4);
            } else {
                this.f251448d.onSuccess(this.f251450f);
            }
        }
    }

    public C63021b(InterfaceC37969i<T> interfaceC37969i, AbstractC37964d abstractC37964d) {
        this.f251446a = interfaceC37969i;
        this.f251447b = abstractC37964d;
    }

    @Override // js3.AbstractC37965e
    /* renamed from: d */
    public void mo113803d(InterfaceC37967g<? super T> interfaceC37967g) {
        this.f251446a.mo113801a(new a(interfaceC37967g, this.f251447b));
    }
}
