package jt3;

import at3.EnumC5403c;
import java.util.NoSuchElementException;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableElementAt.java */
/* renamed from: jt3.p0 */
/* loaded from: classes11.dex */
public final class C38081p0<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final long f146990e;

    /* renamed from: f */
    public final T f146991f;

    /* renamed from: g */
    public final boolean f146992g;

    /* compiled from: ObservableElementAt.java */
    /* renamed from: jt3.p0$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146993d;

        /* renamed from: e */
        public final long f146994e;

        /* renamed from: f */
        public final T f146995f;

        /* renamed from: g */
        public final boolean f146996g;

        /* renamed from: h */
        public InterfaceC83962c f146997h;

        /* renamed from: i */
        public long f146998i;

        /* renamed from: j */
        public boolean f146999j;

        public a(InterfaceC80856x<? super T> interfaceC80856x, long j14, T t14, boolean z14) {
            this.f146993d = interfaceC80856x;
            this.f146994e = j14;
            this.f146995f = t14;
            this.f146996g = z14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146997h.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146997h.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146999j) {
                return;
            }
            this.f146999j = true;
            T t14 = this.f146995f;
            if (t14 == null && this.f146996g) {
                this.f146993d.onError(new NoSuchElementException());
                return;
            }
            if (t14 != null) {
                this.f146993d.onNext(t14);
            }
            this.f146993d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146999j) {
                C74134a.m233755t(th4);
            } else {
                this.f146999j = true;
                this.f146993d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146999j) {
                return;
            }
            long j14 = this.f146998i;
            if (j14 != this.f146994e) {
                this.f146998i = j14 + 1;
                return;
            }
            this.f146999j = true;
            this.f146997h.dispose();
            this.f146993d.onNext(t14);
            this.f146993d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146997h, interfaceC83962c)) {
                this.f146997h = interfaceC83962c;
                this.f146993d.onSubscribe(this);
            }
        }
    }

    public C38081p0(InterfaceC80854v<T> interfaceC80854v, long j14, T t14, boolean z14) {
        super(interfaceC80854v);
        this.f146990e = j14;
        this.f146991f = t14;
        this.f146992g = z14;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146990e, this.f146991f, this.f146992g));
    }
}
