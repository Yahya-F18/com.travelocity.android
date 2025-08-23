package jt3;

import et3.AbstractC25661b;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88517g;

/* compiled from: ObservableDoAfterNext.java */
/* renamed from: jt3.l0 */
/* loaded from: classes11.dex */
public final class C38057l0<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88517g<? super T> f146702e;

    /* compiled from: ObservableDoAfterNext.java */
    /* renamed from: jt3.l0$a */
    public static final class a<T> extends AbstractC25661b<T, T> {

        /* renamed from: i */
        public final InterfaceC88517g<? super T> f146703i;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88517g<? super T> interfaceC88517g) {
            super(interfaceC80856x);
            this.f146703i = interfaceC88517g;
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            return m76282e(i14);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f92761d.onNext(t14);
            if (this.f92765h == 0) {
                try {
                    this.f146703i.accept(t14);
                } catch (Throwable th4) {
                    m76281d(th4);
                }
            }
        }

        @Override // st3.InterfaceC69716g
        public T poll() throws Throwable {
            T tPoll = this.f92763f.poll();
            if (tPoll != null) {
                this.f146703i.accept(tPoll);
            }
            return tPoll;
        }
    }

    public C38057l0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88517g<? super T> interfaceC88517g) {
        super(interfaceC80854v);
        this.f146702e = interfaceC88517g;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146702e));
    }
}
