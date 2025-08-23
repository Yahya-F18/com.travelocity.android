package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.Iterator;
import java.util.Objects;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88513c;

/* compiled from: ObservableZipIterable.java */
/* renamed from: jt3.q4 */
/* loaded from: classes11.dex */
public final class C38091q4<T, U, V> extends AbstractC80849q<V> {

    /* renamed from: d */
    public final AbstractC80849q<? extends T> f147069d;

    /* renamed from: e */
    public final Iterable<U> f147070e;

    /* renamed from: f */
    public final InterfaceC88513c<? super T, ? super U, ? extends V> f147071f;

    /* compiled from: ObservableZipIterable.java */
    /* renamed from: jt3.q4$a */
    public static final class a<T, U, V> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super V> f147072d;

        /* renamed from: e */
        public final Iterator<U> f147073e;

        /* renamed from: f */
        public final InterfaceC88513c<? super T, ? super U, ? extends V> f147074f;

        /* renamed from: g */
        public InterfaceC83962c f147075g;

        /* renamed from: h */
        public boolean f147076h;

        public a(InterfaceC80856x<? super V> interfaceC80856x, Iterator<U> it, InterfaceC88513c<? super T, ? super U, ? extends V> interfaceC88513c) {
            this.f147072d = interfaceC80856x;
            this.f147073e = it;
            this.f147074f = interfaceC88513c;
        }

        /* renamed from: a */
        public void m114141a(Throwable th4) {
            this.f147076h = true;
            this.f147075g.dispose();
            this.f147072d.onError(th4);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147075g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147075g.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147076h) {
                return;
            }
            this.f147076h = true;
            this.f147072d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147076h) {
                C74134a.m233755t(th4);
            } else {
                this.f147076h = true;
                this.f147072d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147076h) {
                return;
            }
            try {
                U next = this.f147073e.next();
                Objects.requireNonNull(next, "The iterator returned a null value");
                try {
                    V vApply = this.f147074f.apply(t14, next);
                    Objects.requireNonNull(vApply, "The zipper function returned a null value");
                    this.f147072d.onNext(vApply);
                    try {
                        if (this.f147073e.hasNext()) {
                            return;
                        }
                        this.f147076h = true;
                        this.f147075g.dispose();
                        this.f147072d.onComplete();
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        m114141a(th4);
                    }
                } catch (Throwable th5) {
                    C86095a.m270326b(th5);
                    m114141a(th5);
                }
            } catch (Throwable th6) {
                C86095a.m270326b(th6);
                m114141a(th6);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147075g, interfaceC83962c)) {
                this.f147075g = interfaceC83962c;
                this.f147072d.onSubscribe(this);
            }
        }
    }

    public C38091q4(AbstractC80849q<? extends T> abstractC80849q, Iterable<U> iterable, InterfaceC88513c<? super T, ? super U, ? extends V> interfaceC88513c) {
        this.f147069d = abstractC80849q;
        this.f147070e = iterable;
        this.f147071f = interfaceC88513c;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super V> interfaceC80856x) {
        try {
            Iterator<U> it = this.f147070e.iterator();
            Objects.requireNonNull(it, "The iterator returned by other is null");
            Iterator<U> it4 = it;
            try {
                if (it4.hasNext()) {
                    this.f147069d.subscribe(new a(interfaceC80856x, it4, this.f147071f));
                } else {
                    EnumC5404d.m25113p(interfaceC80856x);
                }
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
