package jt3;

import at3.EnumC5403c;
import ws3.C80845m;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableMaterialize.java */
/* renamed from: jt3.b2 */
/* loaded from: classes11.dex */
public final class C37999b2<T> extends AbstractC37990a<T, C80845m<T>> {

    /* compiled from: ObservableMaterialize.java */
    /* renamed from: jt3.b2$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super C80845m<T>> f146275d;

        /* renamed from: e */
        public InterfaceC83962c f146276e;

        public a(InterfaceC80856x<? super C80845m<T>> interfaceC80856x) {
            this.f146275d = interfaceC80856x;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146276e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146276e.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146275d.onNext(C80845m.m255816a());
            this.f146275d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146275d.onNext(C80845m.m255817b(th4));
            this.f146275d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146275d.onNext(C80845m.m255818c(t14));
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146276e, interfaceC83962c)) {
                this.f146276e = interfaceC83962c;
                this.f146275d.onSubscribe(this);
            }
        }
    }

    public C37999b2(InterfaceC80854v<T> interfaceC80854v) {
        super(interfaceC80854v);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super C80845m<T>> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x));
    }
}
