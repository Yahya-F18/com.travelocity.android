package jt3;

import at3.EnumC5403c;
import java.util.Objects;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88513c;

/* compiled from: ObservableScan.java */
/* renamed from: jt3.c3 */
/* loaded from: classes11.dex */
public final class C38006c3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88513c<T, T, T> f146326e;

    /* compiled from: ObservableScan.java */
    /* renamed from: jt3.c3$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146327d;

        /* renamed from: e */
        public final InterfaceC88513c<T, T, T> f146328e;

        /* renamed from: f */
        public InterfaceC83962c f146329f;

        /* renamed from: g */
        public T f146330g;

        /* renamed from: h */
        public boolean f146331h;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88513c<T, T, T> interfaceC88513c) {
            this.f146327d = interfaceC80856x;
            this.f146328e = interfaceC88513c;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146329f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146329f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146331h) {
                return;
            }
            this.f146331h = true;
            this.f146327d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146331h) {
                C74134a.m233755t(th4);
            } else {
                this.f146331h = true;
                this.f146327d.onError(th4);
            }
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146331h) {
                return;
            }
            InterfaceC80856x<? super T> interfaceC80856x = this.f146327d;
            T t15 = this.f146330g;
            if (t15 == null) {
                this.f146330g = t14;
                interfaceC80856x.onNext(t14);
                return;
            }
            try {
                T tApply = this.f146328e.apply(t15, t14);
                Objects.requireNonNull(tApply, "The value returned by the accumulator is null");
                this.f146330g = tApply;
                interfaceC80856x.onNext(tApply);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146329f.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146329f, interfaceC83962c)) {
                this.f146329f = interfaceC83962c;
                this.f146327d.onSubscribe(this);
            }
        }
    }

    public C38006c3(InterfaceC80854v<T> interfaceC80854v, InterfaceC88513c<T, T, T> interfaceC88513c) {
        super(interfaceC80854v);
        this.f146326e = interfaceC88513c;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146326e));
    }
}
