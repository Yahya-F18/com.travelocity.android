package jt3;

import at3.EnumC5403c;
import java.util.Objects;
import tt3.C74134a;
import ws3.C80845m;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableDematerialize.java */
/* renamed from: jt3.h0 */
/* loaded from: classes11.dex */
public final class C38033h0<T, R> extends AbstractC37990a<T, R> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends C80845m<R>> f146541e;

    /* compiled from: ObservableDematerialize.java */
    /* renamed from: jt3.h0$a */
    public static final class a<T, R> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f146542d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends C80845m<R>> f146543e;

        /* renamed from: f */
        public boolean f146544f;

        /* renamed from: g */
        public InterfaceC83962c f146545g;

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends C80845m<R>> interfaceC88525o) {
            this.f146542d = interfaceC80856x;
            this.f146543e = interfaceC88525o;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146545g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146545g.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146544f) {
                return;
            }
            this.f146544f = true;
            this.f146542d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146544f) {
                C74134a.m233755t(th4);
            } else {
                this.f146544f = true;
                this.f146542d.onError(th4);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146544f) {
                if (t14 instanceof C80845m) {
                    C80845m c80845m = (C80845m) t14;
                    if (c80845m.m255822g()) {
                        C74134a.m233755t(c80845m.m255819d());
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                C80845m<R> c80845mApply = this.f146543e.apply(t14);
                Objects.requireNonNull(c80845mApply, "The selector returned a null Notification");
                C80845m<R> c80845m2 = c80845mApply;
                if (c80845m2.m255822g()) {
                    this.f146545g.dispose();
                    onError(c80845m2.m255819d());
                } else if (!c80845m2.m255821f()) {
                    this.f146542d.onNext(c80845m2.m255820e());
                } else {
                    this.f146545g.dispose();
                    onComplete();
                }
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146545g.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146545g, interfaceC83962c)) {
                this.f146545g = interfaceC83962c;
                this.f146542d.onSubscribe(this);
            }
        }
    }

    public C38033h0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends C80845m<R>> interfaceC88525o) {
        super(interfaceC80854v);
        this.f146541e = interfaceC88525o;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146541e));
    }
}
