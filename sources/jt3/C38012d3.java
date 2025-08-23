package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.Objects;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88528r;

/* compiled from: ObservableScanSeed.java */
/* renamed from: jt3.d3 */
/* loaded from: classes11.dex */
public final class C38012d3<T, R> extends AbstractC37990a<T, R> {

    /* renamed from: e */
    public final InterfaceC88513c<R, ? super T, R> f146388e;

    /* renamed from: f */
    public final InterfaceC88528r<R> f146389f;

    /* compiled from: ObservableScanSeed.java */
    /* renamed from: jt3.d3$a */
    public static final class a<T, R> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f146390d;

        /* renamed from: e */
        public final InterfaceC88513c<R, ? super T, R> f146391e;

        /* renamed from: f */
        public R f146392f;

        /* renamed from: g */
        public InterfaceC83962c f146393g;

        /* renamed from: h */
        public boolean f146394h;

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88513c<R, ? super T, R> interfaceC88513c, R r14) {
            this.f146390d = interfaceC80856x;
            this.f146391e = interfaceC88513c;
            this.f146392f = r14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146393g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146393g.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146394h) {
                return;
            }
            this.f146394h = true;
            this.f146390d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146394h) {
                C74134a.m233755t(th4);
            } else {
                this.f146394h = true;
                this.f146390d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146394h) {
                return;
            }
            try {
                R rApply = this.f146391e.apply(this.f146392f, t14);
                Objects.requireNonNull(rApply, "The accumulator returned a null value");
                this.f146392f = rApply;
                this.f146390d.onNext(rApply);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146393g.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146393g, interfaceC83962c)) {
                this.f146393g = interfaceC83962c;
                this.f146390d.onSubscribe(this);
                this.f146390d.onNext(this.f146392f);
            }
        }
    }

    public C38012d3(InterfaceC80854v<T> interfaceC80854v, InterfaceC88528r<R> interfaceC88528r, InterfaceC88513c<R, ? super T, R> interfaceC88513c) {
        super(interfaceC80854v);
        this.f146388e = interfaceC88513c;
        this.f146389f = interfaceC88528r;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        try {
            R r14 = this.f146389f.get();
            Objects.requireNonNull(r14, "The seed supplied is null");
            this.f146232d.subscribe(new a(interfaceC80856x, this.f146388e, r14));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
        }
    }
}
