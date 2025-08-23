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

/* compiled from: ObservableCountSingle.java */
/* renamed from: jt3.a0 */
/* loaded from: classes11.dex */
public final class C37991a0<T> extends AbstractC80858z<Long> implements InterfaceC20656c<Long> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f146233d;

    /* compiled from: ObservableCountSingle.java */
    /* renamed from: jt3.a0$a */
    public static final class a implements InterfaceC80856x<Object>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80832a0<? super Long> f146234d;

        /* renamed from: e */
        public InterfaceC83962c f146235e;

        /* renamed from: f */
        public long f146236f;

        public a(InterfaceC80832a0<? super Long> interfaceC80832a0) {
            this.f146234d = interfaceC80832a0;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146235e.dispose();
            this.f146235e = EnumC5403c.DISPOSED;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146235e.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146235e = EnumC5403c.DISPOSED;
            this.f146234d.onSuccess(Long.valueOf(this.f146236f));
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146235e = EnumC5403c.DISPOSED;
            this.f146234d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Object obj) {
            this.f146236f++;
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146235e, interfaceC83962c)) {
                this.f146235e = interfaceC83962c;
                this.f146234d.onSubscribe(this);
            }
        }
    }

    public C37991a0(InterfaceC80854v<T> interfaceC80854v) {
        this.f146233d = interfaceC80854v;
    }

    @Override // ct3.InterfaceC20656c
    /* renamed from: b */
    public AbstractC80849q<Long> mo60559b() {
        return C74134a.m233751p(new C38133z(this.f146233d));
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super Long> interfaceC80832a0) {
        this.f146233d.subscribe(new a(interfaceC80832a0));
    }
}
