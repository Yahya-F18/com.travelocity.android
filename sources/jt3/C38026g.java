package jt3;

import at3.EnumC5403c;
import ct3.InterfaceC20656c;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88527q;

/* compiled from: ObservableAllSingle.java */
/* renamed from: jt3.g */
/* loaded from: classes11.dex */
public final class C38026g<T> extends AbstractC80858z<Boolean> implements InterfaceC20656c<Boolean> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f146493d;

    /* renamed from: e */
    public final InterfaceC88527q<? super T> f146494e;

    /* compiled from: ObservableAllSingle.java */
    /* renamed from: jt3.g$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80832a0<? super Boolean> f146495d;

        /* renamed from: e */
        public final InterfaceC88527q<? super T> f146496e;

        /* renamed from: f */
        public InterfaceC83962c f146497f;

        /* renamed from: g */
        public boolean f146498g;

        public a(InterfaceC80832a0<? super Boolean> interfaceC80832a0, InterfaceC88527q<? super T> interfaceC88527q) {
            this.f146495d = interfaceC80832a0;
            this.f146496e = interfaceC88527q;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146497f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146497f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146498g) {
                return;
            }
            this.f146498g = true;
            this.f146495d.onSuccess(Boolean.TRUE);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146498g) {
                C74134a.m233755t(th4);
            } else {
                this.f146498g = true;
                this.f146495d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146498g) {
                return;
            }
            try {
                if (this.f146496e.test(t14)) {
                    return;
                }
                this.f146498g = true;
                this.f146497f.dispose();
                this.f146495d.onSuccess(Boolean.FALSE);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146497f.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146497f, interfaceC83962c)) {
                this.f146497f = interfaceC83962c;
                this.f146495d.onSubscribe(this);
            }
        }
    }

    public C38026g(InterfaceC80854v<T> interfaceC80854v, InterfaceC88527q<? super T> interfaceC88527q) {
        this.f146493d = interfaceC80854v;
        this.f146494e = interfaceC88527q;
    }

    @Override // ct3.InterfaceC20656c
    /* renamed from: b */
    public AbstractC80849q<Boolean> mo60559b() {
        return C74134a.m233751p(new C38020f(this.f146493d, this.f146494e));
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super Boolean> interfaceC80832a0) {
        this.f146493d.subscribe(new a(interfaceC80832a0, this.f146494e));
    }
}
