package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableOnErrorReturn.java */
/* renamed from: jt3.j2 */
/* loaded from: classes11.dex */
public final class C38047j2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88525o<? super Throwable, ? extends T> f146618e;

    /* compiled from: ObservableOnErrorReturn.java */
    /* renamed from: jt3.j2$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146619d;

        /* renamed from: e */
        public final InterfaceC88525o<? super Throwable, ? extends T> f146620e;

        /* renamed from: f */
        public InterfaceC83962c f146621f;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88525o<? super Throwable, ? extends T> interfaceC88525o) {
            this.f146619d = interfaceC80856x;
            this.f146620e = interfaceC88525o;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146621f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146621f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146619d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            try {
                T tApply = this.f146620e.apply(th4);
                if (tApply != null) {
                    this.f146619d.onNext(tApply);
                    this.f146619d.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th4);
                    this.f146619d.onError(nullPointerException);
                }
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                this.f146619d.onError(new CompositeException(th4, th5));
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146619d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146621f, interfaceC83962c)) {
                this.f146621f = interfaceC83962c;
                this.f146619d.onSubscribe(this);
            }
        }
    }

    public C38047j2(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super Throwable, ? extends T> interfaceC88525o) {
        super(interfaceC80854v);
        this.f146618e = interfaceC88525o;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146618e));
    }
}
