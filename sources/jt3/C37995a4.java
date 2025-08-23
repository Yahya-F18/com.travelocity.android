package jt3;

import at3.EnumC5403c;
import java.util.concurrent.TimeUnit;
import ut3.C76444b;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableTimeInterval.java */
/* renamed from: jt3.a4 */
/* loaded from: classes11.dex */
public final class C37995a4<T> extends AbstractC37990a<T, C76444b<T>> {

    /* renamed from: e */
    public final AbstractC80857y f146258e;

    /* renamed from: f */
    public final TimeUnit f146259f;

    /* compiled from: ObservableTimeInterval.java */
    /* renamed from: jt3.a4$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super C76444b<T>> f146260d;

        /* renamed from: e */
        public final TimeUnit f146261e;

        /* renamed from: f */
        public final AbstractC80857y f146262f;

        /* renamed from: g */
        public long f146263g;

        /* renamed from: h */
        public InterfaceC83962c f146264h;

        public a(InterfaceC80856x<? super C76444b<T>> interfaceC80856x, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
            this.f146260d = interfaceC80856x;
            this.f146262f = abstractC80857y;
            this.f146261e = timeUnit;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146264h.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146264h.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146260d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146260d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            long jM255829d = this.f146262f.m255829d(this.f146261e);
            long j14 = this.f146263g;
            this.f146263g = jM255829d;
            this.f146260d.onNext(new C76444b(t14, jM255829d - j14, this.f146261e));
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146264h, interfaceC83962c)) {
                this.f146264h = interfaceC83962c;
                this.f146263g = this.f146262f.m255829d(this.f146261e);
                this.f146260d.onSubscribe(this);
            }
        }
    }

    public C37995a4(InterfaceC80854v<T> interfaceC80854v, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        super(interfaceC80854v);
        this.f146258e = abstractC80857y;
        this.f146259f = timeUnit;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super C76444b<T>> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146259f, this.f146258e));
    }
}
