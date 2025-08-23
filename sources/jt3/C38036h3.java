package jt3;

import at3.EnumC5403c;
import tt3.C74134a;
import ws3.AbstractC80842j;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableSingleMaybe.java */
/* renamed from: jt3.h3 */
/* loaded from: classes11.dex */
public final class C38036h3<T> extends AbstractC80842j<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f146553d;

    /* compiled from: ObservableSingleMaybe.java */
    /* renamed from: jt3.h3$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80843k<? super T> f146554d;

        /* renamed from: e */
        public InterfaceC83962c f146555e;

        /* renamed from: f */
        public T f146556f;

        /* renamed from: g */
        public boolean f146557g;

        public a(InterfaceC80843k<? super T> interfaceC80843k) {
            this.f146554d = interfaceC80843k;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146555e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146555e.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146557g) {
                return;
            }
            this.f146557g = true;
            T t14 = this.f146556f;
            this.f146556f = null;
            if (t14 == null) {
                this.f146554d.onComplete();
            } else {
                this.f146554d.onSuccess(t14);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146557g) {
                C74134a.m233755t(th4);
            } else {
                this.f146557g = true;
                this.f146554d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146557g) {
                return;
            }
            if (this.f146556f == null) {
                this.f146556f = t14;
                return;
            }
            this.f146557g = true;
            this.f146555e.dispose();
            this.f146554d.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146555e, interfaceC83962c)) {
                this.f146555e = interfaceC83962c;
                this.f146554d.onSubscribe(this);
            }
        }
    }

    public C38036h3(InterfaceC80854v<T> interfaceC80854v) {
        this.f146553d = interfaceC80854v;
    }

    @Override // ws3.AbstractC80842j
    /* renamed from: e */
    public void mo97938e(InterfaceC80843k<? super T> interfaceC80843k) {
        this.f146553d.subscribe(new a(interfaceC80843k));
    }
}
