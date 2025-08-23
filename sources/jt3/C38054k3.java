package jt3;

import at3.EnumC5403c;
import java.util.ArrayDeque;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableSkipLast.java */
/* renamed from: jt3.k3 */
/* loaded from: classes11.dex */
public final class C38054k3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final int f146657e;

    /* compiled from: ObservableSkipLast.java */
    /* renamed from: jt3.k3$a */
    public static final class a<T> extends ArrayDeque<T> implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -3807491841935125653L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146658d;

        /* renamed from: e */
        public final int f146659e;

        /* renamed from: f */
        public InterfaceC83962c f146660f;

        public a(InterfaceC80856x<? super T> interfaceC80856x, int i14) {
            super(i14);
            this.f146658d = interfaceC80856x;
            this.f146659e = i14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146660f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146660f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146658d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146658d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146659e == size()) {
                this.f146658d.onNext(poll());
            }
            offer(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146660f, interfaceC83962c)) {
                this.f146660f = interfaceC83962c;
                this.f146658d.onSubscribe(this);
            }
        }
    }

    public C38054k3(InterfaceC80854v<T> interfaceC80854v, int i14) {
        super(interfaceC80854v);
        this.f146657e = i14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146657e));
    }
}
