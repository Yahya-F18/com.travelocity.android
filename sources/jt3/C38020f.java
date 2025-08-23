package jt3;

import at3.EnumC5403c;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88527q;

/* compiled from: ObservableAll.java */
/* renamed from: jt3.f */
/* loaded from: classes11.dex */
public final class C38020f<T> extends AbstractC37990a<T, Boolean> {

    /* renamed from: e */
    public final InterfaceC88527q<? super T> f146446e;

    /* compiled from: ObservableAll.java */
    /* renamed from: jt3.f$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super Boolean> f146447d;

        /* renamed from: e */
        public final InterfaceC88527q<? super T> f146448e;

        /* renamed from: f */
        public InterfaceC83962c f146449f;

        /* renamed from: g */
        public boolean f146450g;

        public a(InterfaceC80856x<? super Boolean> interfaceC80856x, InterfaceC88527q<? super T> interfaceC88527q) {
            this.f146447d = interfaceC80856x;
            this.f146448e = interfaceC88527q;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146449f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146449f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146450g) {
                return;
            }
            this.f146450g = true;
            this.f146447d.onNext(Boolean.TRUE);
            this.f146447d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146450g) {
                C74134a.m233755t(th4);
            } else {
                this.f146450g = true;
                this.f146447d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146450g) {
                return;
            }
            try {
                if (this.f146448e.test(t14)) {
                    return;
                }
                this.f146450g = true;
                this.f146449f.dispose();
                this.f146447d.onNext(Boolean.FALSE);
                this.f146447d.onComplete();
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146449f.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146449f, interfaceC83962c)) {
                this.f146449f = interfaceC83962c;
                this.f146447d.onSubscribe(this);
            }
        }
    }

    public C38020f(InterfaceC80854v<T> interfaceC80854v, InterfaceC88527q<? super T> interfaceC88527q) {
        super(interfaceC80854v);
        this.f146446e = interfaceC88527q;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Boolean> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146446e));
    }
}
