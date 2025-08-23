package jt3;

import at3.EnumC5403c;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88527q;

/* compiled from: ObservableSkipWhile.java */
/* renamed from: jt3.n3 */
/* loaded from: classes11.dex */
public final class C38072n3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88527q<? super T> f146892e;

    /* compiled from: ObservableSkipWhile.java */
    /* renamed from: jt3.n3$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146893d;

        /* renamed from: e */
        public final InterfaceC88527q<? super T> f146894e;

        /* renamed from: f */
        public InterfaceC83962c f146895f;

        /* renamed from: g */
        public boolean f146896g;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88527q<? super T> interfaceC88527q) {
            this.f146893d = interfaceC80856x;
            this.f146894e = interfaceC88527q;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146895f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146895f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146893d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146893d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146896g) {
                this.f146893d.onNext(t14);
                return;
            }
            try {
                if (this.f146894e.test(t14)) {
                    return;
                }
                this.f146896g = true;
                this.f146893d.onNext(t14);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146895f.dispose();
                this.f146893d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146895f, interfaceC83962c)) {
                this.f146895f = interfaceC83962c;
                this.f146893d.onSubscribe(this);
            }
        }
    }

    public C38072n3(InterfaceC80854v<T> interfaceC80854v, InterfaceC88527q<? super T> interfaceC88527q) {
        super(interfaceC80854v);
        this.f146892e = interfaceC88527q;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146892e));
    }
}
