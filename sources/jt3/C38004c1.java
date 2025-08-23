package jt3;

import et3.AbstractC25663d;
import java.util.Objects;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;

/* compiled from: ObservableFromArray.java */
/* renamed from: jt3.c1 */
/* loaded from: classes11.dex */
public final class C38004c1<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final T[] f146312d;

    /* compiled from: ObservableFromArray.java */
    /* renamed from: jt3.c1$a */
    public static final class a<T> extends AbstractC25663d<T> {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146313d;

        /* renamed from: e */
        public final T[] f146314e;

        /* renamed from: f */
        public int f146315f;

        /* renamed from: g */
        public boolean f146316g;

        /* renamed from: h */
        public volatile boolean f146317h;

        public a(InterfaceC80856x<? super T> interfaceC80856x, T[] tArr) {
            this.f146313d = interfaceC80856x;
            this.f146314e = tArr;
        }

        /* renamed from: a */
        public void m114011a() {
            T[] tArr = this.f146314e;
            int length = tArr.length;
            for (int i14 = 0; i14 < length && !isDisposed(); i14++) {
                T t14 = tArr[i14];
                if (t14 == null) {
                    this.f146313d.onError(new NullPointerException("The element at index " + i14 + " is null"));
                    return;
                }
                this.f146313d.onNext(t14);
            }
            if (isDisposed()) {
                return;
            }
            this.f146313d.onComplete();
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            if ((i14 & 1) == 0) {
                return 0;
            }
            this.f146316g = true;
            return 1;
        }

        @Override // st3.InterfaceC69716g
        public void clear() {
            this.f146315f = this.f146314e.length;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146317h = true;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146317h;
        }

        @Override // st3.InterfaceC69716g
        public boolean isEmpty() {
            return this.f146315f == this.f146314e.length;
        }

        @Override // st3.InterfaceC69716g
        public T poll() {
            int i14 = this.f146315f;
            T[] tArr = this.f146314e;
            if (i14 == tArr.length) {
                return null;
            }
            this.f146315f = i14 + 1;
            T t14 = tArr[i14];
            Objects.requireNonNull(t14, "The array element is null");
            return t14;
        }
    }

    public C38004c1(T[] tArr) {
        this.f146312d = tArr;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a aVar = new a(interfaceC80856x, this.f146312d);
        interfaceC80856x.onSubscribe(aVar);
        if (aVar.f146316g) {
            return;
        }
        aVar.m114011a();
    }
}
