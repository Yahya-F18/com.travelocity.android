package jt3;

import at3.EnumC5403c;
import java.util.NoSuchElementException;
import tt3.C74134a;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableSingleSingle.java */
/* renamed from: jt3.i3 */
/* loaded from: classes11.dex */
public final class C38042i3<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final InterfaceC80854v<? extends T> f146581d;

    /* renamed from: e */
    public final T f146582e;

    /* compiled from: ObservableSingleSingle.java */
    /* renamed from: jt3.i3$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80832a0<? super T> f146583d;

        /* renamed from: e */
        public final T f146584e;

        /* renamed from: f */
        public InterfaceC83962c f146585f;

        /* renamed from: g */
        public T f146586g;

        /* renamed from: h */
        public boolean f146587h;

        public a(InterfaceC80832a0<? super T> interfaceC80832a0, T t14) {
            this.f146583d = interfaceC80832a0;
            this.f146584e = t14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146585f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146585f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146587h) {
                return;
            }
            this.f146587h = true;
            T t14 = this.f146586g;
            this.f146586g = null;
            if (t14 == null) {
                t14 = this.f146584e;
            }
            if (t14 != null) {
                this.f146583d.onSuccess(t14);
            } else {
                this.f146583d.onError(new NoSuchElementException());
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146587h) {
                C74134a.m233755t(th4);
            } else {
                this.f146587h = true;
                this.f146583d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146587h) {
                return;
            }
            if (this.f146586g == null) {
                this.f146586g = t14;
                return;
            }
            this.f146587h = true;
            this.f146585f.dispose();
            this.f146583d.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146585f, interfaceC83962c)) {
                this.f146585f = interfaceC83962c;
                this.f146583d.onSubscribe(this);
            }
        }
    }

    public C38042i3(InterfaceC80854v<? extends T> interfaceC80854v, T t14) {
        this.f146581d = interfaceC80854v;
        this.f146582e = t14;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        this.f146581d.subscribe(new a(interfaceC80832a0, this.f146582e));
    }
}
