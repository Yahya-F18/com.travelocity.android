package ht3;

import at3.EnumC5403c;
import et3.C25671l;
import ws3.AbstractC80849q;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80844l;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: MaybeToObservable.java */
/* renamed from: ht3.c */
/* loaded from: classes11.dex */
public final class C33020c<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC80844l<T> f124502d;

    /* compiled from: MaybeToObservable.java */
    /* renamed from: ht3.c$a */
    public static final class a<T> extends C25671l<T> implements InterfaceC80843k<T> {
        private static final long serialVersionUID = 7603343402964826922L;

        /* renamed from: f */
        public InterfaceC83962c f124503f;

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            super(interfaceC80856x);
        }

        @Override // et3.C25671l, xs3.InterfaceC83962c
        public void dispose() {
            super.dispose();
            this.f124503f.dispose();
        }

        @Override // ws3.InterfaceC80843k
        public void onComplete() {
            m76286a();
        }

        @Override // ws3.InterfaceC80843k
        public void onError(Throwable th4) {
            m76288d(th4);
        }

        @Override // ws3.InterfaceC80843k
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f124503f, interfaceC83962c)) {
                this.f124503f = interfaceC83962c;
                this.f92780d.onSubscribe(this);
            }
        }

        @Override // ws3.InterfaceC80843k
        public void onSuccess(T t14) {
            m76287c(t14);
        }
    }

    public C33020c(InterfaceC80844l<T> interfaceC80844l) {
        this.f124502d = interfaceC80844l;
    }

    /* renamed from: a */
    public static <T> InterfaceC80843k<T> m97939a(InterfaceC80856x<? super T> interfaceC80856x) {
        return new a(interfaceC80856x);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f124502d.mo255813a(m97939a(interfaceC80856x));
    }
}
