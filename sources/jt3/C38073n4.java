package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.observers.C35182f;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88513c;

/* compiled from: ObservableWithLatestFrom.java */
/* renamed from: jt3.n4 */
/* loaded from: classes11.dex */
public final class C38073n4<T, U, R> extends AbstractC37990a<T, R> {

    /* renamed from: e */
    public final InterfaceC88513c<? super T, ? super U, ? extends R> f146897e;

    /* renamed from: f */
    public final InterfaceC80854v<? extends U> f146898f;

    /* compiled from: ObservableWithLatestFrom.java */
    /* renamed from: jt3.n4$a */
    public static final class a<T, U, R> extends AtomicReference<U> implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -312246233408980075L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f146899d;

        /* renamed from: e */
        public final InterfaceC88513c<? super T, ? super U, ? extends R> f146900e;

        /* renamed from: f */
        public final AtomicReference<InterfaceC83962c> f146901f = new AtomicReference<>();

        /* renamed from: g */
        public final AtomicReference<InterfaceC83962c> f146902g = new AtomicReference<>();

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c) {
            this.f146899d = interfaceC80856x;
            this.f146900e = interfaceC88513c;
        }

        /* renamed from: a */
        public void m114112a(Throwable th4) {
            EnumC5403c.m25104a(this.f146901f);
            this.f146899d.onError(th4);
        }

        /* renamed from: b */
        public boolean m114113b(InterfaceC83962c interfaceC83962c) {
            return EnumC5403c.m25109s(this.f146902g, interfaceC83962c);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f146901f);
            EnumC5403c.m25104a(this.f146902g);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(this.f146901f.get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            EnumC5403c.m25104a(this.f146902g);
            this.f146899d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            EnumC5403c.m25104a(this.f146902g);
            this.f146899d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            U u14 = get();
            if (u14 != null) {
                try {
                    R rApply = this.f146900e.apply(t14, u14);
                    Objects.requireNonNull(rApply, "The combiner returned a null value");
                    this.f146899d.onNext(rApply);
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    dispose();
                    this.f146899d.onError(th4);
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146901f, interfaceC83962c);
        }
    }

    public C38073n4(InterfaceC80854v<T> interfaceC80854v, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c, InterfaceC80854v<? extends U> interfaceC80854v2) {
        super(interfaceC80854v);
        this.f146897e = interfaceC88513c;
        this.f146898f = interfaceC80854v2;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        C35182f c35182f = new C35182f(interfaceC80856x);
        a aVar = new a(c35182f, this.f146897e);
        c35182f.onSubscribe(aVar);
        this.f146898f.subscribe(new b(aVar));
        this.f146232d.subscribe(aVar);
    }

    /* compiled from: ObservableWithLatestFrom.java */
    /* renamed from: jt3.n4$b */
    public final class b implements InterfaceC80856x<U> {

        /* renamed from: d */
        public final a<T, U, R> f146903d;

        public b(a<T, U, R> aVar) {
            this.f146903d = aVar;
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146903d.m114112a(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(U u14) {
            this.f146903d.lazySet(u14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f146903d.m114113b(interfaceC83962c);
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
        }
    }
}
