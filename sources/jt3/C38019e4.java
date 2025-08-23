package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.Collection;
import pt3.C60986j;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88528r;

/* compiled from: ObservableToList.java */
/* renamed from: jt3.e4 */
/* loaded from: classes11.dex */
public final class C38019e4<T, U extends Collection<? super T>> extends AbstractC37990a<T, U> {

    /* renamed from: e */
    public final InterfaceC88528r<U> f146442e;

    /* compiled from: ObservableToList.java */
    /* renamed from: jt3.e4$a */
    public static final class a<T, U extends Collection<? super T>> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super U> f146443d;

        /* renamed from: e */
        public InterfaceC83962c f146444e;

        /* renamed from: f */
        public U f146445f;

        public a(InterfaceC80856x<? super U> interfaceC80856x, U u14) {
            this.f146443d = interfaceC80856x;
            this.f146445f = u14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146444e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146444e.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            U u14 = this.f146445f;
            this.f146445f = null;
            this.f146443d.onNext(u14);
            this.f146443d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146445f = null;
            this.f146443d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146445f.add(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146444e, interfaceC83962c)) {
                this.f146444e = interfaceC83962c;
                this.f146443d.onSubscribe(this);
            }
        }
    }

    public C38019e4(InterfaceC80854v<T> interfaceC80854v, InterfaceC88528r<U> interfaceC88528r) {
        super(interfaceC80854v);
        this.f146442e = interfaceC88528r;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super U> interfaceC80856x) {
        try {
            this.f146232d.subscribe(new a(interfaceC80856x, (Collection) C60986j.m190455c(this.f146442e.get(), "The collectionSupplier returned a null Collection.")));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
        }
    }
}
