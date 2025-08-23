package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import pt3.C60979c;
import pt3.C60987k;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableWithLatestFromMany.java */
/* renamed from: jt3.o4 */
/* loaded from: classes11.dex */
public final class C38079o4<T, R> extends AbstractC37990a<T, R> {

    /* renamed from: e */
    public final InterfaceC80854v<?>[] f146957e;

    /* renamed from: f */
    public final Iterable<? extends InterfaceC80854v<?>> f146958f;

    /* renamed from: g */
    public final InterfaceC88525o<? super Object[], R> f146959g;

    /* compiled from: ObservableWithLatestFromMany.java */
    /* renamed from: jt3.o4$a */
    public final class a implements InterfaceC88525o<T, R> {
        public a() {
        }

        @Override // zs3.InterfaceC88525o
        public R apply(T t14) throws Throwable {
            R rApply = C38079o4.this.f146959g.apply(new Object[]{t14});
            Objects.requireNonNull(rApply, "The combiner returned a null value");
            return rApply;
        }
    }

    /* compiled from: ObservableWithLatestFromMany.java */
    /* renamed from: jt3.o4$b */
    public static final class b<T, R> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = 1577321883966341961L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f146961d;

        /* renamed from: e */
        public final InterfaceC88525o<? super Object[], R> f146962e;

        /* renamed from: f */
        public final c[] f146963f;

        /* renamed from: g */
        public final AtomicReferenceArray<Object> f146964g;

        /* renamed from: h */
        public final AtomicReference<InterfaceC83962c> f146965h;

        /* renamed from: i */
        public final C60979c f146966i;

        /* renamed from: j */
        public volatile boolean f146967j;

        public b(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super Object[], R> interfaceC88525o, int i14) {
            this.f146961d = interfaceC80856x;
            this.f146962e = interfaceC88525o;
            c[] cVarArr = new c[i14];
            for (int i15 = 0; i15 < i14; i15++) {
                cVarArr[i15] = new c(this, i15);
            }
            this.f146963f = cVarArr;
            this.f146964g = new AtomicReferenceArray<>(i14);
            this.f146965h = new AtomicReference<>();
            this.f146966i = new C60979c();
        }

        /* renamed from: a */
        public void m114121a(int i14) {
            c[] cVarArr = this.f146963f;
            for (int i15 = 0; i15 < cVarArr.length; i15++) {
                if (i15 != i14) {
                    cVarArr[i15].m114126a();
                }
            }
        }

        /* renamed from: b */
        public void m114122b(int i14, boolean z14) {
            if (z14) {
                return;
            }
            this.f146967j = true;
            m114121a(i14);
            C60987k.m190461b(this.f146961d, this, this.f146966i);
        }

        /* renamed from: c */
        public void m114123c(int i14, Throwable th4) {
            this.f146967j = true;
            EnumC5403c.m25104a(this.f146965h);
            m114121a(i14);
            C60987k.m190463d(this.f146961d, th4, this, this.f146966i);
        }

        /* renamed from: d */
        public void m114124d(int i14, Object obj) {
            this.f146964g.set(i14, obj);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f146965h);
            for (c cVar : this.f146963f) {
                cVar.m114126a();
            }
        }

        /* renamed from: e */
        public void m114125e(InterfaceC80854v<?>[] interfaceC80854vArr, int i14) {
            c[] cVarArr = this.f146963f;
            AtomicReference<InterfaceC83962c> atomicReference = this.f146965h;
            for (int i15 = 0; i15 < i14 && !EnumC5403c.m25105b(atomicReference.get()) && !this.f146967j; i15++) {
                interfaceC80854vArr[i15].subscribe(cVarArr[i15]);
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(this.f146965h.get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146967j) {
                return;
            }
            this.f146967j = true;
            m114121a(-1);
            C60987k.m190461b(this.f146961d, this, this.f146966i);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146967j) {
                C74134a.m233755t(th4);
                return;
            }
            this.f146967j = true;
            m114121a(-1);
            C60987k.m190463d(this.f146961d, th4, this, this.f146966i);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146967j) {
                return;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.f146964g;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            int i14 = 0;
            objArr[0] = t14;
            while (i14 < length) {
                Object obj = atomicReferenceArray.get(i14);
                if (obj == null) {
                    return;
                }
                i14++;
                objArr[i14] = obj;
            }
            try {
                R rApply = this.f146962e.apply(objArr);
                Objects.requireNonNull(rApply, "combiner returned a null value");
                C60987k.m190464e(this.f146961d, rApply, this, this.f146966i);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146965h, interfaceC83962c);
        }
    }

    /* compiled from: ObservableWithLatestFromMany.java */
    /* renamed from: jt3.o4$c */
    public static final class c extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<Object> {
        private static final long serialVersionUID = 3256684027868224024L;

        /* renamed from: d */
        public final b<?, ?> f146968d;

        /* renamed from: e */
        public final int f146969e;

        /* renamed from: f */
        public boolean f146970f;

        public c(b<?, ?> bVar, int i14) {
            this.f146968d = bVar;
            this.f146969e = i14;
        }

        /* renamed from: a */
        public void m114126a() {
            EnumC5403c.m25104a(this);
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146968d.m114122b(this.f146969e, this.f146970f);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146968d.m114123c(this.f146969e, th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Object obj) {
            if (!this.f146970f) {
                this.f146970f = true;
            }
            this.f146968d.m114124d(this.f146969e, obj);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }
    }

    public C38079o4(InterfaceC80854v<T> interfaceC80854v, InterfaceC80854v<?>[] interfaceC80854vArr, InterfaceC88525o<? super Object[], R> interfaceC88525o) {
        super(interfaceC80854v);
        this.f146957e = interfaceC80854vArr;
        this.f146958f = null;
        this.f146959g = interfaceC88525o;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        int length;
        InterfaceC80854v<?>[] interfaceC80854vArr = this.f146957e;
        if (interfaceC80854vArr == null) {
            interfaceC80854vArr = new InterfaceC80854v[8];
            try {
                length = 0;
                for (InterfaceC80854v<?> interfaceC80854v : this.f146958f) {
                    if (length == interfaceC80854vArr.length) {
                        interfaceC80854vArr = (InterfaceC80854v[]) Arrays.copyOf(interfaceC80854vArr, (length >> 1) + length);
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
            new C38135z1(this.f146232d, new a()).subscribeActual(interfaceC80856x);
            return;
        }
        b bVar = new b(interfaceC80856x, this.f146959g, length);
        interfaceC80856x.onSubscribe(bVar);
        bVar.m114125e(interfaceC80854vArr, length);
        this.f146232d.subscribe(bVar);
    }

    public C38079o4(InterfaceC80854v<T> interfaceC80854v, Iterable<? extends InterfaceC80854v<?>> iterable, InterfaceC88525o<? super Object[], R> interfaceC88525o) {
        super(interfaceC80854v);
        this.f146957e = null;
        this.f146958f = iterable;
        this.f146959g = interfaceC88525o;
    }
}
