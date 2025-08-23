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

/* compiled from: ObservableAnySingle.java */
/* renamed from: jt3.j */
/* loaded from: classes11.dex */
public final class C38044j<T> extends AbstractC80858z<Boolean> implements InterfaceC20656c<Boolean> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f146607d;

    /* renamed from: e */
    public final InterfaceC88527q<? super T> f146608e;

    /* compiled from: ObservableAnySingle.java */
    /* renamed from: jt3.j$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80832a0<? super Boolean> f146609d;

        /* renamed from: e */
        public final InterfaceC88527q<? super T> f146610e;

        /* renamed from: f */
        public InterfaceC83962c f146611f;

        /* renamed from: g */
        public boolean f146612g;

        public a(InterfaceC80832a0<? super Boolean> interfaceC80832a0, InterfaceC88527q<? super T> interfaceC88527q) {
            this.f146609d = interfaceC80832a0;
            this.f146610e = interfaceC88527q;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146611f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146611f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146612g) {
                return;
            }
            this.f146612g = true;
            this.f146609d.onSuccess(Boolean.FALSE);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146612g) {
                C74134a.m233755t(th4);
            } else {
                this.f146612g = true;
                this.f146609d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146612g) {
                return;
            }
            try {
                if (this.f146610e.test(t14)) {
                    this.f146612g = true;
                    this.f146611f.dispose();
                    this.f146609d.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146611f.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146611f, interfaceC83962c)) {
                this.f146611f = interfaceC83962c;
                this.f146609d.onSubscribe(this);
            }
        }
    }

    public C38044j(InterfaceC80854v<T> interfaceC80854v, InterfaceC88527q<? super T> interfaceC88527q) {
        this.f146607d = interfaceC80854v;
        this.f146608e = interfaceC88527q;
    }

    @Override // ct3.InterfaceC20656c
    /* renamed from: b */
    public AbstractC80849q<Boolean> mo60559b() {
        return C74134a.m233751p(new C38038i(this.f146607d, this.f146608e));
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super Boolean> interfaceC80832a0) {
        this.f146607d.subscribe(new a(interfaceC80832a0, this.f146608e));
    }
}
