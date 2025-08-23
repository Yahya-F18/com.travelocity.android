package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ObservableUsing.java */
/* renamed from: jt3.h4 */
/* loaded from: classes11.dex */
public final class C38037h4<T, D> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC88528r<? extends D> f146558d;

    /* renamed from: e */
    public final InterfaceC88525o<? super D, ? extends InterfaceC80854v<? extends T>> f146559e;

    /* renamed from: f */
    public final InterfaceC88517g<? super D> f146560f;

    /* renamed from: g */
    public final boolean f146561g;

    /* compiled from: ObservableUsing.java */
    /* renamed from: jt3.h4$a */
    public static final class a<T, D> extends AtomicBoolean implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = 5904473792286235046L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146562d;

        /* renamed from: e */
        public final D f146563e;

        /* renamed from: f */
        public final InterfaceC88517g<? super D> f146564f;

        /* renamed from: g */
        public final boolean f146565g;

        /* renamed from: h */
        public InterfaceC83962c f146566h;

        public a(InterfaceC80856x<? super T> interfaceC80856x, D d14, InterfaceC88517g<? super D> interfaceC88517g, boolean z14) {
            this.f146562d = interfaceC80856x;
            this.f146563e = d14;
            this.f146564f = interfaceC88517g;
            this.f146565g = z14;
        }

        /* renamed from: a */
        public void m114051a() {
            if (compareAndSet(false, true)) {
                try {
                    this.f146564f.accept(this.f146563e);
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    C74134a.m233755t(th4);
                }
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f146565g) {
                m114051a();
                this.f146566h.dispose();
                this.f146566h = EnumC5403c.DISPOSED;
            } else {
                this.f146566h.dispose();
                this.f146566h = EnumC5403c.DISPOSED;
                m114051a();
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (!this.f146565g) {
                this.f146562d.onComplete();
                m114051a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f146564f.accept(this.f146563e);
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    this.f146562d.onError(th4);
                    return;
                }
            }
            this.f146562d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (!this.f146565g) {
                this.f146562d.onError(th4);
                m114051a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f146564f.accept(this.f146563e);
                } catch (Throwable th5) {
                    C86095a.m270326b(th5);
                    th4 = new CompositeException(th4, th5);
                }
            }
            this.f146562d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146562d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146566h, interfaceC83962c)) {
                this.f146566h = interfaceC83962c;
                this.f146562d.onSubscribe(this);
            }
        }
    }

    public C38037h4(InterfaceC88528r<? extends D> interfaceC88528r, InterfaceC88525o<? super D, ? extends InterfaceC80854v<? extends T>> interfaceC88525o, InterfaceC88517g<? super D> interfaceC88517g, boolean z14) {
        this.f146558d = interfaceC88528r;
        this.f146559e = interfaceC88525o;
        this.f146560f = interfaceC88517g;
        this.f146561g = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        try {
            D d14 = this.f146558d.get();
            try {
                InterfaceC80854v<? extends T> interfaceC80854vApply = this.f146559e.apply(d14);
                Objects.requireNonNull(interfaceC80854vApply, "The sourceSupplier returned a null ObservableSource");
                interfaceC80854vApply.subscribe(new a(interfaceC80856x, d14, this.f146560f, this.f146561g));
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                try {
                    this.f146560f.accept(d14);
                    EnumC5404d.m25115r(th4, interfaceC80856x);
                } catch (Throwable th5) {
                    C86095a.m270326b(th5);
                    EnumC5404d.m25115r(new CompositeException(th4, th5), interfaceC80856x);
                }
            }
        } catch (Throwable th6) {
            C86095a.m270326b(th6);
            EnumC5404d.m25115r(th6, interfaceC80856x);
        }
    }
}
