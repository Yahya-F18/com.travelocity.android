package jt3;

import at3.EnumC5403c;
import java.util.Objects;
import tt3.C74134a;
import ws3.AbstractC80842j;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88513c;

/* compiled from: ObservableReduceMaybe.java */
/* renamed from: jt3.o2 */
/* loaded from: classes11.dex */
public final class C38077o2<T> extends AbstractC80842j<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f146945d;

    /* renamed from: e */
    public final InterfaceC88513c<T, T, T> f146946e;

    /* compiled from: ObservableReduceMaybe.java */
    /* renamed from: jt3.o2$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80843k<? super T> f146947d;

        /* renamed from: e */
        public final InterfaceC88513c<T, T, T> f146948e;

        /* renamed from: f */
        public boolean f146949f;

        /* renamed from: g */
        public T f146950g;

        /* renamed from: h */
        public InterfaceC83962c f146951h;

        public a(InterfaceC80843k<? super T> interfaceC80843k, InterfaceC88513c<T, T, T> interfaceC88513c) {
            this.f146947d = interfaceC80843k;
            this.f146948e = interfaceC88513c;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146951h.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146951h.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146949f) {
                return;
            }
            this.f146949f = true;
            T t14 = this.f146950g;
            this.f146950g = null;
            if (t14 != null) {
                this.f146947d.onSuccess(t14);
            } else {
                this.f146947d.onComplete();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146949f) {
                C74134a.m233755t(th4);
                return;
            }
            this.f146949f = true;
            this.f146950g = null;
            this.f146947d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146949f) {
                return;
            }
            T t15 = this.f146950g;
            if (t15 == null) {
                this.f146950g = t14;
                return;
            }
            try {
                T tApply = this.f146948e.apply(t15, t14);
                Objects.requireNonNull(tApply, "The reducer returned a null value");
                this.f146950g = tApply;
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146951h.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146951h, interfaceC83962c)) {
                this.f146951h = interfaceC83962c;
                this.f146947d.onSubscribe(this);
            }
        }
    }

    public C38077o2(InterfaceC80854v<T> interfaceC80854v, InterfaceC88513c<T, T, T> interfaceC88513c) {
        this.f146945d = interfaceC80854v;
        this.f146946e = interfaceC88513c;
    }

    @Override // ws3.AbstractC80842j
    /* renamed from: e */
    public void mo97938e(InterfaceC80843k<? super T> interfaceC80843k) {
        this.f146945d.subscribe(new a(interfaceC80843k, this.f146946e));
    }
}
