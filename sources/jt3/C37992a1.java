package jt3;

import at3.EnumC5403c;
import java.util.Objects;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableFlattenIterable.java */
/* renamed from: jt3.a1 */
/* loaded from: classes11.dex */
public final class C37992a1<T, R> extends AbstractC37990a<T, R> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends Iterable<? extends R>> f146237e;

    /* compiled from: ObservableFlattenIterable.java */
    /* renamed from: jt3.a1$a */
    public static final class a<T, R> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f146238d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends Iterable<? extends R>> f146239e;

        /* renamed from: f */
        public InterfaceC83962c f146240f;

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends Iterable<? extends R>> interfaceC88525o) {
            this.f146238d = interfaceC80856x;
            this.f146239e = interfaceC88525o;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146240f.dispose();
            this.f146240f = EnumC5403c.DISPOSED;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146240f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            InterfaceC83962c interfaceC83962c = this.f146240f;
            EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
            if (interfaceC83962c == enumC5403c) {
                return;
            }
            this.f146240f = enumC5403c;
            this.f146238d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            InterfaceC83962c interfaceC83962c = this.f146240f;
            EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
            if (interfaceC83962c == enumC5403c) {
                C74134a.m233755t(th4);
            } else {
                this.f146240f = enumC5403c;
                this.f146238d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146240f == EnumC5403c.DISPOSED) {
                return;
            }
            try {
                InterfaceC80856x<? super R> interfaceC80856x = this.f146238d;
                for (R r14 : this.f146239e.apply(t14)) {
                    try {
                        try {
                            Objects.requireNonNull(r14, "The iterator returned a null value");
                            interfaceC80856x.onNext(r14);
                        } catch (Throwable th4) {
                            C86095a.m270326b(th4);
                            this.f146240f.dispose();
                            onError(th4);
                            return;
                        }
                    } catch (Throwable th5) {
                        C86095a.m270326b(th5);
                        this.f146240f.dispose();
                        onError(th5);
                        return;
                    }
                }
            } catch (Throwable th6) {
                C86095a.m270326b(th6);
                this.f146240f.dispose();
                onError(th6);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146240f, interfaceC83962c)) {
                this.f146240f = interfaceC83962c;
                this.f146238d.onSubscribe(this);
            }
        }
    }

    public C37992a1(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends Iterable<? extends R>> interfaceC88525o) {
        super(interfaceC80854v);
        this.f146237e = interfaceC88525o;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146237e));
    }
}
