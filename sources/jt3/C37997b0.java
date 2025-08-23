package jt3;

import at3.C5402b;
import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60986j;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80851s;
import ws3.InterfaceC80852t;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88516f;

/* compiled from: ObservableCreate.java */
/* renamed from: jt3.b0 */
/* loaded from: classes11.dex */
public final class C37997b0<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC80852t<T> f146272d;

    /* compiled from: ObservableCreate.java */
    /* renamed from: jt3.b0$a */
    public static final class a<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80851s<T>, InterfaceC83962c {
        private static final long serialVersionUID = -3434801548987643227L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146273d;

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146273d = interfaceC80856x;
        }

        @Override // ws3.InterfaceC80851s
        /* renamed from: a */
        public boolean mo113999a(Throwable th4) {
            if (th4 == null) {
                th4 = C60986j.m190454b("onError called with a null Throwable.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.f146273d.onError(th4);
                dispose();
                return true;
            } catch (Throwable th5) {
                dispose();
                throw th5;
            }
        }

        @Override // ws3.InterfaceC80851s
        /* renamed from: b */
        public void mo114000b(InterfaceC88516f interfaceC88516f) {
            m114001c(new C5402b(interfaceC88516f));
        }

        /* renamed from: c */
        public void m114001c(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25108r(this, interfaceC83962c);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80837e
        public void onComplete() {
            if (isDisposed()) {
                return;
            }
            try {
                this.f146273d.onComplete();
            } finally {
                dispose();
            }
        }

        @Override // ws3.InterfaceC80837e
        public void onError(Throwable th4) {
            if (mo113999a(th4)) {
                return;
            }
            C74134a.m233755t(th4);
        }

        @Override // ws3.InterfaceC80837e
        public void onNext(T t14) {
            if (t14 == null) {
                onError(C60986j.m190454b("onNext called with a null value."));
            } else {
                if (isDisposed()) {
                    return;
                }
                this.f146273d.onNext(t14);
            }
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }
    }

    public C37997b0(InterfaceC80852t<T> interfaceC80852t) {
        this.f146272d = interfaceC80852t;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a aVar = new a(interfaceC80856x);
        interfaceC80856x.onSubscribe(aVar);
        try {
            this.f146272d.mo40269a(aVar);
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            aVar.onError(th4);
        }
    }
}
