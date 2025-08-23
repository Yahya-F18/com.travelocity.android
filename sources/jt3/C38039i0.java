package jt3;

import at3.EnumC5403c;
import pt3.EnumC60983g;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableDetach.java */
/* renamed from: jt3.i0 */
/* loaded from: classes11.dex */
public final class C38039i0<T> extends AbstractC37990a<T, T> {

    /* compiled from: ObservableDetach.java */
    /* renamed from: jt3.i0$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public InterfaceC80856x<? super T> f146572d;

        /* renamed from: e */
        public InterfaceC83962c f146573e;

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146572d = interfaceC80856x;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            InterfaceC83962c interfaceC83962c = this.f146573e;
            this.f146573e = EnumC60983g.INSTANCE;
            this.f146572d = EnumC60983g.m190448b();
            interfaceC83962c.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146573e.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            InterfaceC80856x<? super T> interfaceC80856x = this.f146572d;
            this.f146573e = EnumC60983g.INSTANCE;
            this.f146572d = EnumC60983g.m190448b();
            interfaceC80856x.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            InterfaceC80856x<? super T> interfaceC80856x = this.f146572d;
            this.f146573e = EnumC60983g.INSTANCE;
            this.f146572d = EnumC60983g.m190448b();
            interfaceC80856x.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146572d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146573e, interfaceC83962c)) {
                this.f146573e = interfaceC83962c;
                this.f146572d.onSubscribe(this);
            }
        }
    }

    public C38039i0(InterfaceC80854v<T> interfaceC80854v) {
        super(interfaceC80854v);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x));
    }
}
