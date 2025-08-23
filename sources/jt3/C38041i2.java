package jt3;

import at3.C5406f;
import io.reactivex.rxjava3.exceptions.CompositeException;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableOnErrorNext.java */
/* renamed from: jt3.i2 */
/* loaded from: classes11.dex */
public final class C38041i2<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88525o<? super Throwable, ? extends InterfaceC80854v<? extends T>> f146575e;

    /* compiled from: ObservableOnErrorNext.java */
    /* renamed from: jt3.i2$a */
    public static final class a<T> implements InterfaceC80856x<T> {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146576d;

        /* renamed from: e */
        public final InterfaceC88525o<? super Throwable, ? extends InterfaceC80854v<? extends T>> f146577e;

        /* renamed from: f */
        public final C5406f f146578f = new C5406f();

        /* renamed from: g */
        public boolean f146579g;

        /* renamed from: h */
        public boolean f146580h;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88525o<? super Throwable, ? extends InterfaceC80854v<? extends T>> interfaceC88525o) {
            this.f146576d = interfaceC80856x;
            this.f146577e = interfaceC88525o;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146580h) {
                return;
            }
            this.f146580h = true;
            this.f146579g = true;
            this.f146576d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146579g) {
                if (this.f146580h) {
                    C74134a.m233755t(th4);
                    return;
                } else {
                    this.f146576d.onError(th4);
                    return;
                }
            }
            this.f146579g = true;
            try {
                InterfaceC80854v<? extends T> interfaceC80854vApply = this.f146577e.apply(th4);
                if (interfaceC80854vApply != null) {
                    interfaceC80854vApply.subscribe(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th4);
                this.f146576d.onError(nullPointerException);
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                this.f146576d.onError(new CompositeException(th4, th5));
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146580h) {
                return;
            }
            this.f146576d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f146578f.m25122a(interfaceC83962c);
        }
    }

    public C38041i2(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super Throwable, ? extends InterfaceC80854v<? extends T>> interfaceC88525o) {
        super(interfaceC80854v);
        this.f146575e = interfaceC88525o;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a aVar = new a(interfaceC80856x, this.f146575e);
        interfaceC80856x.onSubscribe(aVar.f146578f);
        this.f146232d.subscribe(aVar);
    }
}
