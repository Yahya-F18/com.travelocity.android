package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88527q;

/* compiled from: ObservableOnErrorComplete.java */
/* renamed from: jt3.h2 */
/* loaded from: classes11.dex */
public final class C38035h2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88527q<? super Throwable> f146549e;

    /* compiled from: ObservableOnErrorComplete.java */
    /* renamed from: jt3.h2$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146550d;

        /* renamed from: e */
        public final InterfaceC88527q<? super Throwable> f146551e;

        /* renamed from: f */
        public InterfaceC83962c f146552f;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88527q<? super Throwable> interfaceC88527q) {
            this.f146550d = interfaceC80856x;
            this.f146551e = interfaceC88527q;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146552f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146552f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146550d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            try {
                if (this.f146551e.test(th4)) {
                    this.f146550d.onComplete();
                } else {
                    this.f146550d.onError(th4);
                }
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                this.f146550d.onError(new CompositeException(th4, th5));
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146550d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146552f, interfaceC83962c)) {
                this.f146552f = interfaceC83962c;
                this.f146550d.onSubscribe(this);
            }
        }
    }

    public C38035h2(InterfaceC80854v<T> interfaceC80854v, InterfaceC88527q<? super Throwable> interfaceC88527q) {
        super(interfaceC80854v);
        this.f146549e = interfaceC88527q;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146549e));
    }
}
