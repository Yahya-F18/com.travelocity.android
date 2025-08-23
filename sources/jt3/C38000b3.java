package jt3;

import at3.EnumC5404d;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import p002a0.InterfaceC0005a;
import st3.InterfaceC69711b;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import ys3.C86095a;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ObservableScalarXMap.java */
/* renamed from: jt3.b3 */
/* loaded from: classes11.dex */
public final class C38000b3 {

    /* compiled from: ObservableScalarXMap.java */
    /* renamed from: jt3.b3$a */
    public static final class a<T> extends AtomicInteger implements InterfaceC69711b<T>, Runnable {
        private static final long serialVersionUID = 3880992722410194083L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146277d;

        /* renamed from: e */
        public final T f146278e;

        public a(InterfaceC80856x<? super T> interfaceC80856x, T t14) {
            this.f146277d = interfaceC80856x;
            this.f146278e = t14;
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            if ((i14 & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // st3.InterfaceC69716g
        public void clear() {
            lazySet(3);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            set(3);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get() == 3;
        }

        @Override // st3.InterfaceC69716g
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // st3.InterfaceC69716g
        public boolean offer(T t14) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // st3.InterfaceC69716g
        public T poll() {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.f146278e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.f146277d.onNext(this.f146278e);
                if (get() == 2) {
                    lazySet(3);
                    this.f146277d.onComplete();
                }
            }
        }
    }

    /* compiled from: ObservableScalarXMap.java */
    /* renamed from: jt3.b3$b */
    public static final class b<T, R> extends AbstractC80849q<R> {

        /* renamed from: d */
        public final T f146279d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> f146280e;

        public b(T t14, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o) {
            this.f146279d = t14;
            this.f146280e = interfaceC88525o;
        }

        @Override // ws3.AbstractC80849q
        public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
            try {
                InterfaceC80854v<? extends R> interfaceC80854vApply = this.f146280e.apply(this.f146279d);
                Objects.requireNonNull(interfaceC80854vApply, "The mapper returned a null ObservableSource");
                InterfaceC80854v<? extends R> interfaceC80854v = interfaceC80854vApply;
                if (!(interfaceC80854v instanceof InterfaceC88528r)) {
                    interfaceC80854v.subscribe(interfaceC80856x);
                    return;
                }
                try {
                    Object obj = ((InterfaceC88528r) interfaceC80854v).get();
                    if (obj == null) {
                        EnumC5404d.m25113p(interfaceC80856x);
                        return;
                    }
                    a aVar = new a(interfaceC80856x, obj);
                    interfaceC80856x.onSubscribe(aVar);
                    aVar.run();
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    EnumC5404d.m25115r(th4, interfaceC80856x);
                }
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                EnumC5404d.m25115r(th5, interfaceC80856x);
            }
        }
    }

    /* renamed from: a */
    public static <T, U> AbstractC80849q<U> m114002a(T t14, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o) {
        return C74134a.m233751p(new b(t14, interfaceC88525o));
    }

    /* renamed from: b */
    public static <T, R> boolean m114003b(InterfaceC80854v<T> interfaceC80854v, InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o) {
        if (!(interfaceC80854v instanceof InterfaceC88528r)) {
            return false;
        }
        try {
            InterfaceC0005a.c cVar = (Object) ((InterfaceC88528r) interfaceC80854v).get();
            if (cVar == null) {
                EnumC5404d.m25113p(interfaceC80856x);
                return true;
            }
            try {
                InterfaceC80854v<? extends R> interfaceC80854vApply = interfaceC88525o.apply(cVar);
                Objects.requireNonNull(interfaceC80854vApply, "The mapper returned a null ObservableSource");
                InterfaceC80854v<? extends R> interfaceC80854v2 = interfaceC80854vApply;
                if (interfaceC80854v2 instanceof InterfaceC88528r) {
                    try {
                        Object obj = ((InterfaceC88528r) interfaceC80854v2).get();
                        if (obj == null) {
                            EnumC5404d.m25113p(interfaceC80856x);
                            return true;
                        }
                        a aVar = new a(interfaceC80856x, obj);
                        interfaceC80856x.onSubscribe(aVar);
                        aVar.run();
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        EnumC5404d.m25115r(th4, interfaceC80856x);
                        return true;
                    }
                } else {
                    interfaceC80854v2.subscribe(interfaceC80856x);
                }
                return true;
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                EnumC5404d.m25115r(th5, interfaceC80856x);
                return true;
            }
        } catch (Throwable th6) {
            C86095a.m270326b(th6);
            EnumC5404d.m25115r(th6, interfaceC80856x);
            return true;
        }
    }
}
