package jt3;

import at3.EnumC5403c;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88527q;

/* compiled from: ObservableAny.java */
/* renamed from: jt3.i */
/* loaded from: classes11.dex */
public final class C38038i<T> extends AbstractC37990a<T, Boolean> {

    /* renamed from: e */
    public final InterfaceC88527q<? super T> f146567e;

    /* compiled from: ObservableAny.java */
    /* renamed from: jt3.i$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super Boolean> f146568d;

        /* renamed from: e */
        public final InterfaceC88527q<? super T> f146569e;

        /* renamed from: f */
        public InterfaceC83962c f146570f;

        /* renamed from: g */
        public boolean f146571g;

        public a(InterfaceC80856x<? super Boolean> interfaceC80856x, InterfaceC88527q<? super T> interfaceC88527q) {
            this.f146568d = interfaceC80856x;
            this.f146569e = interfaceC88527q;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146570f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146570f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146571g) {
                return;
            }
            this.f146571g = true;
            this.f146568d.onNext(Boolean.FALSE);
            this.f146568d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146571g) {
                C74134a.m233755t(th4);
            } else {
                this.f146571g = true;
                this.f146568d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146571g) {
                return;
            }
            try {
                if (this.f146569e.test(t14)) {
                    this.f146571g = true;
                    this.f146570f.dispose();
                    this.f146568d.onNext(Boolean.TRUE);
                    this.f146568d.onComplete();
                }
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146570f.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146570f, interfaceC83962c)) {
                this.f146570f = interfaceC83962c;
                this.f146568d.onSubscribe(this);
            }
        }
    }

    public C38038i(InterfaceC80854v<T> interfaceC80854v, InterfaceC88527q<? super T> interfaceC88527q) {
        super(interfaceC80854v);
        this.f146567e = interfaceC88527q;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Boolean> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146567e));
    }
}
