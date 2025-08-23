package jt3;

import at3.EnumC5404d;
import et3.AbstractC25663d;
import java.util.Iterator;
import java.util.Objects;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import ys3.C86095a;

/* compiled from: ObservableFromIterable.java */
/* renamed from: jt3.g1 */
/* loaded from: classes11.dex */
public final class C38028g1<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final Iterable<? extends T> f146506d;

    /* compiled from: ObservableFromIterable.java */
    /* renamed from: jt3.g1$a */
    public static final class a<T> extends AbstractC25663d<T> {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146507d;

        /* renamed from: e */
        public final Iterator<? extends T> f146508e;

        /* renamed from: f */
        public volatile boolean f146509f;

        /* renamed from: g */
        public boolean f146510g;

        /* renamed from: h */
        public boolean f146511h;

        /* renamed from: i */
        public boolean f146512i;

        public a(InterfaceC80856x<? super T> interfaceC80856x, Iterator<? extends T> it) {
            this.f146507d = interfaceC80856x;
            this.f146508e = it;
        }

        /* renamed from: a */
        public void m114043a() {
            while (!isDisposed()) {
                try {
                    T next = this.f146508e.next();
                    Objects.requireNonNull(next, "The iterator returned a null value");
                    this.f146507d.onNext(next);
                    if (isDisposed()) {
                        return;
                    }
                    try {
                        if (!this.f146508e.hasNext()) {
                            if (isDisposed()) {
                                return;
                            }
                            this.f146507d.onComplete();
                            return;
                        }
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        this.f146507d.onError(th4);
                        return;
                    }
                } catch (Throwable th5) {
                    C86095a.m270326b(th5);
                    this.f146507d.onError(th5);
                    return;
                }
            }
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            if ((i14 & 1) == 0) {
                return 0;
            }
            this.f146510g = true;
            return 1;
        }

        @Override // st3.InterfaceC69716g
        public void clear() {
            this.f146511h = true;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146509f = true;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146509f;
        }

        @Override // st3.InterfaceC69716g
        public boolean isEmpty() {
            return this.f146511h;
        }

        @Override // st3.InterfaceC69716g
        public T poll() {
            if (this.f146511h) {
                return null;
            }
            if (!this.f146512i) {
                this.f146512i = true;
            } else if (!this.f146508e.hasNext()) {
                this.f146511h = true;
                return null;
            }
            T next = this.f146508e.next();
            Objects.requireNonNull(next, "The iterator returned a null value");
            return next;
        }
    }

    public C38028g1(Iterable<? extends T> iterable) {
        this.f146506d = iterable;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        try {
            Iterator<? extends T> it = this.f146506d.iterator();
            try {
                if (!it.hasNext()) {
                    EnumC5404d.m25113p(interfaceC80856x);
                    return;
                }
                a aVar = new a(interfaceC80856x, it);
                interfaceC80856x.onSubscribe(aVar);
                if (aVar.f146510g) {
                    return;
                }
                aVar.m114043a();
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
