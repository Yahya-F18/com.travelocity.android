package kt3;

import at3.EnumC5403c;
import et3.C25671l;
import ws3.AbstractC80849q;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: SingleToObservable.java */
/* renamed from: kt3.o */
/* loaded from: classes11.dex */
public final class C41825o<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC80834b0<? extends T> f166080d;

    /* compiled from: SingleToObservable.java */
    /* renamed from: kt3.o$a */
    public static final class a<T> extends C25671l<T> implements InterfaceC80832a0<T> {
        private static final long serialVersionUID = 3786543492451018833L;

        /* renamed from: f */
        public InterfaceC83962c f166081f;

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            super(interfaceC80856x);
        }

        @Override // et3.C25671l, xs3.InterfaceC83962c
        public void dispose() {
            super.dispose();
            this.f166081f.dispose();
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            m76288d(th4);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f166081f, interfaceC83962c)) {
                this.f166081f = interfaceC83962c;
                this.f92780d.onSubscribe(this);
            }
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            m76287c(t14);
        }
    }

    public C41825o(InterfaceC80834b0<? extends T> interfaceC80834b0) {
        this.f166080d = interfaceC80834b0;
    }

    /* renamed from: a */
    public static <T> InterfaceC80832a0<T> m131667a(InterfaceC80856x<? super T> interfaceC80856x) {
        return new a(interfaceC80856x);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f166080d.mo255791a(m131667a(interfaceC80856x));
    }
}
