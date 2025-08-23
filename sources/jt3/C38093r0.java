package jt3;

import at3.EnumC5403c;
import ct3.InterfaceC20656c;
import java.util.NoSuchElementException;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableElementAtSingle.java */
/* renamed from: jt3.r0 */
/* loaded from: classes11.dex */
public final class C38093r0<T> extends AbstractC80858z<T> implements InterfaceC20656c<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f147085d;

    /* renamed from: e */
    public final long f147086e;

    /* renamed from: f */
    public final T f147087f;

    /* compiled from: ObservableElementAtSingle.java */
    /* renamed from: jt3.r0$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80832a0<? super T> f147088d;

        /* renamed from: e */
        public final long f147089e;

        /* renamed from: f */
        public final T f147090f;

        /* renamed from: g */
        public InterfaceC83962c f147091g;

        /* renamed from: h */
        public long f147092h;

        /* renamed from: i */
        public boolean f147093i;

        public a(InterfaceC80832a0<? super T> interfaceC80832a0, long j14, T t14) {
            this.f147088d = interfaceC80832a0;
            this.f147089e = j14;
            this.f147090f = t14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147091g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147091g.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147093i) {
                return;
            }
            this.f147093i = true;
            T t14 = this.f147090f;
            if (t14 != null) {
                this.f147088d.onSuccess(t14);
            } else {
                this.f147088d.onError(new NoSuchElementException());
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147093i) {
                C74134a.m233755t(th4);
            } else {
                this.f147093i = true;
                this.f147088d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147093i) {
                return;
            }
            long j14 = this.f147092h;
            if (j14 != this.f147089e) {
                this.f147092h = j14 + 1;
                return;
            }
            this.f147093i = true;
            this.f147091g.dispose();
            this.f147088d.onSuccess(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147091g, interfaceC83962c)) {
                this.f147091g = interfaceC83962c;
                this.f147088d.onSubscribe(this);
            }
        }
    }

    public C38093r0(InterfaceC80854v<T> interfaceC80854v, long j14, T t14) {
        this.f147085d = interfaceC80854v;
        this.f147086e = j14;
        this.f147087f = t14;
    }

    @Override // ct3.InterfaceC20656c
    /* renamed from: b */
    public AbstractC80849q<T> mo60559b() {
        return C74134a.m233751p(new C38081p0(this.f147085d, this.f147086e, this.f147087f, true));
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        this.f147085d.subscribe(new a(interfaceC80832a0, this.f147086e, this.f147087f));
    }
}
