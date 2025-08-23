package jt3;

import at3.EnumC5403c;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableHide.java */
/* renamed from: jt3.o1 */
/* loaded from: classes11.dex */
public final class C38076o1<T> extends AbstractC37990a<T, T> {

    /* compiled from: ObservableHide.java */
    /* renamed from: jt3.o1$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146943d;

        /* renamed from: e */
        public InterfaceC83962c f146944e;

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146943d = interfaceC80856x;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146944e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146944e.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146943d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146943d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146943d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146944e, interfaceC83962c)) {
                this.f146944e = interfaceC83962c;
                this.f146943d.onSubscribe(this);
            }
        }
    }

    public C38076o1(InterfaceC80854v<T> interfaceC80854v) {
        super(interfaceC80854v);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x));
    }
}
