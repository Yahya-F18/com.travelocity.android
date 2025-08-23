package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* compiled from: ObservableAmb.java */
/* renamed from: jt3.h */
/* loaded from: classes11.dex */
public final class C38032h<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC80854v<? extends T>[] f146532d;

    /* renamed from: e */
    public final Iterable<? extends InterfaceC80854v<? extends T>> f146533e;

    /* compiled from: ObservableAmb.java */
    /* renamed from: jt3.h$a */
    public static final class a<T> implements InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146534d;

        /* renamed from: e */
        public final b<T>[] f146535e;

        /* renamed from: f */
        public final AtomicInteger f146536f = new AtomicInteger();

        public a(InterfaceC80856x<? super T> interfaceC80856x, int i14) {
            this.f146534d = interfaceC80856x;
            this.f146535e = new b[i14];
        }

        /* renamed from: a */
        public void m114048a(InterfaceC80854v<? extends T>[] interfaceC80854vArr) {
            b<T>[] bVarArr = this.f146535e;
            int length = bVarArr.length;
            int i14 = 0;
            while (i14 < length) {
                int i15 = i14 + 1;
                bVarArr[i14] = new b<>(this, i15, this.f146534d);
                i14 = i15;
            }
            this.f146536f.lazySet(0);
            this.f146534d.onSubscribe(this);
            for (int i16 = 0; i16 < length && this.f146536f.get() == 0; i16++) {
                interfaceC80854vArr[i16].subscribe(bVarArr[i16]);
            }
        }

        /* renamed from: b */
        public boolean m114049b(int i14) {
            int i15 = 0;
            if (this.f146536f.get() != 0 || !this.f146536f.compareAndSet(0, i14)) {
                return false;
            }
            b<T>[] bVarArr = this.f146535e;
            int length = bVarArr.length;
            while (i15 < length) {
                int i16 = i15 + 1;
                if (i16 != i14) {
                    bVarArr[i15].m114050a();
                }
                i15 = i16;
            }
            return true;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146536f.get() != -1) {
                this.f146536f.lazySet(-1);
                for (b<T> bVar : this.f146535e) {
                    bVar.m114050a();
                }
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146536f.get() == -1;
        }
    }

    /* compiled from: ObservableAmb.java */
    /* renamed from: jt3.h$b */
    public static final class b<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T> {
        private static final long serialVersionUID = -1185974347409665484L;

        /* renamed from: d */
        public final a<T> f146537d;

        /* renamed from: e */
        public final int f146538e;

        /* renamed from: f */
        public final InterfaceC80856x<? super T> f146539f;

        /* renamed from: g */
        public boolean f146540g;

        public b(a<T> aVar, int i14, InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146537d = aVar;
            this.f146538e = i14;
            this.f146539f = interfaceC80856x;
        }

        /* renamed from: a */
        public void m114050a() {
            EnumC5403c.m25104a(this);
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146540g) {
                this.f146539f.onComplete();
            } else if (this.f146537d.m114049b(this.f146538e)) {
                this.f146540g = true;
                this.f146539f.onComplete();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146540g) {
                this.f146539f.onError(th4);
            } else if (!this.f146537d.m114049b(this.f146538e)) {
                C74134a.m233755t(th4);
            } else {
                this.f146540g = true;
                this.f146539f.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146540g) {
                this.f146539f.onNext(t14);
            } else if (!this.f146537d.m114049b(this.f146538e)) {
                get().dispose();
            } else {
                this.f146540g = true;
                this.f146539f.onNext(t14);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }
    }

    public C38032h(InterfaceC80854v<? extends T>[] interfaceC80854vArr, Iterable<? extends InterfaceC80854v<? extends T>> iterable) {
        this.f146532d = interfaceC80854vArr;
        this.f146533e = iterable;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        int length;
        InterfaceC80854v<? extends T>[] interfaceC80854vArr = this.f146532d;
        if (interfaceC80854vArr == null) {
            interfaceC80854vArr = new InterfaceC80854v[8];
            try {
                length = 0;
                for (InterfaceC80854v<? extends T> interfaceC80854v : this.f146533e) {
                    if (interfaceC80854v == null) {
                        EnumC5404d.m25115r(new NullPointerException("One of the sources is null"), interfaceC80856x);
                        return;
                    }
                    if (length == interfaceC80854vArr.length) {
                        InterfaceC80854v<? extends T>[] interfaceC80854vArr2 = new InterfaceC80854v[(length >> 2) + length];
                        System.arraycopy(interfaceC80854vArr, 0, interfaceC80854vArr2, 0, length);
                        interfaceC80854vArr = interfaceC80854vArr2;
                    }
                    int i14 = length + 1;
                    interfaceC80854vArr[length] = interfaceC80854v;
                    length = i14;
                }
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                EnumC5404d.m25115r(th4, interfaceC80856x);
                return;
            }
        } else {
            length = interfaceC80854vArr.length;
        }
        if (length == 0) {
            EnumC5404d.m25113p(interfaceC80856x);
        } else if (length == 1) {
            interfaceC80854vArr[0].subscribe(interfaceC80856x);
        } else {
            new a(interfaceC80856x, length).m114048a(interfaceC80854vArr);
        }
    }
}
