package jt3;

import at3.EnumC5403c;
import ct3.AbstractC20654a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80836d;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableFromCompletable.java */
/* renamed from: jt3.e1 */
/* loaded from: classes11.dex */
public final class C38016e1<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC80836d f146410d;

    /* compiled from: ObservableFromCompletable.java */
    /* renamed from: jt3.e1$a */
    public static final class a<T> extends AbstractC20654a<T> implements InterfaceC80835c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146411d;

        /* renamed from: e */
        public InterfaceC83962c f146412e;

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146411d = interfaceC80856x;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146412e.dispose();
            this.f146412e = EnumC5403c.DISPOSED;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146412e.isDisposed();
        }

        @Override // ws3.InterfaceC80835c, ws3.InterfaceC80843k
        public void onComplete() {
            this.f146412e = EnumC5403c.DISPOSED;
            this.f146411d.onComplete();
        }

        @Override // ws3.InterfaceC80835c
        public void onError(Throwable th4) {
            this.f146412e = EnumC5403c.DISPOSED;
            this.f146411d.onError(th4);
        }

        @Override // ws3.InterfaceC80835c
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146412e, interfaceC83962c)) {
                this.f146412e = interfaceC83962c;
                this.f146411d.onSubscribe(this);
            }
        }
    }

    public C38016e1(InterfaceC80836d interfaceC80836d) {
        this.f146410d = interfaceC80836d;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146410d.mo255785a(new a(interfaceC80856x));
    }
}
