package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import bt3.C7014a;
import ct3.InterfaceC20656c;
import java.util.Collection;
import pt3.C60986j;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88528r;

/* compiled from: ObservableToListSingle.java */
/* renamed from: jt3.f4 */
/* loaded from: classes11.dex */
public final class C38025f4<T, U extends Collection<? super T>> extends AbstractC80858z<U> implements InterfaceC20656c<U> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f146488d;

    /* renamed from: e */
    public final InterfaceC88528r<U> f146489e;

    /* compiled from: ObservableToListSingle.java */
    /* renamed from: jt3.f4$a */
    public static final class a<T, U extends Collection<? super T>> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80832a0<? super U> f146490d;

        /* renamed from: e */
        public U f146491e;

        /* renamed from: f */
        public InterfaceC83962c f146492f;

        public a(InterfaceC80832a0<? super U> interfaceC80832a0, U u14) {
            this.f146490d = interfaceC80832a0;
            this.f146491e = u14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146492f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146492f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            U u14 = this.f146491e;
            this.f146491e = null;
            this.f146490d.onSuccess(u14);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146491e = null;
            this.f146490d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146491e.add(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146492f, interfaceC83962c)) {
                this.f146492f = interfaceC83962c;
                this.f146490d.onSubscribe(this);
            }
        }
    }

    public C38025f4(InterfaceC80854v<T> interfaceC80854v, int i14) {
        this.f146488d = interfaceC80854v;
        this.f146489e = C7014a.m29900e(i14);
    }

    @Override // ct3.InterfaceC20656c
    /* renamed from: b */
    public AbstractC80849q<U> mo60559b() {
        return C74134a.m233751p(new C38019e4(this.f146488d, this.f146489e));
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super U> interfaceC80832a0) {
        try {
            this.f146488d.subscribe(new a(interfaceC80832a0, (Collection) C60986j.m190455c(this.f146489e.get(), "The collectionSupplier returned a null Collection.")));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25116s(th4, interfaceC80832a0);
        }
    }

    public C38025f4(InterfaceC80854v<T> interfaceC80854v, InterfaceC88528r<U> interfaceC88528r) {
        this.f146488d = interfaceC80854v;
        this.f146489e = interfaceC88528r;
    }
}
