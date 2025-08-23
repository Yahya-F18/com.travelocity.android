package jt3;

import at3.EnumC5403c;
import java.util.Objects;
import tt3.C74134a;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88513c;

/* compiled from: ObservableReduceSeedSingle.java */
/* renamed from: jt3.p2 */
/* loaded from: classes11.dex */
public final class C38083p2<T, R> extends AbstractC80858z<R> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f147002d;

    /* renamed from: e */
    public final R f147003e;

    /* renamed from: f */
    public final InterfaceC88513c<R, ? super T, R> f147004f;

    /* compiled from: ObservableReduceSeedSingle.java */
    /* renamed from: jt3.p2$a */
    public static final class a<T, R> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80832a0<? super R> f147005d;

        /* renamed from: e */
        public final InterfaceC88513c<R, ? super T, R> f147006e;

        /* renamed from: f */
        public R f147007f;

        /* renamed from: g */
        public InterfaceC83962c f147008g;

        public a(InterfaceC80832a0<? super R> interfaceC80832a0, InterfaceC88513c<R, ? super T, R> interfaceC88513c, R r14) {
            this.f147005d = interfaceC80832a0;
            this.f147007f = r14;
            this.f147006e = interfaceC88513c;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147008g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147008g.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            R r14 = this.f147007f;
            if (r14 != null) {
                this.f147007f = null;
                this.f147005d.onSuccess(r14);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147007f == null) {
                C74134a.m233755t(th4);
            } else {
                this.f147007f = null;
                this.f147005d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            R r14 = this.f147007f;
            if (r14 != null) {
                try {
                    R rApply = this.f147006e.apply(r14, t14);
                    Objects.requireNonNull(rApply, "The reducer returned a null value");
                    this.f147007f = rApply;
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    this.f147008g.dispose();
                    onError(th4);
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147008g, interfaceC83962c)) {
                this.f147008g = interfaceC83962c;
                this.f147005d.onSubscribe(this);
            }
        }
    }

    public C38083p2(InterfaceC80854v<T> interfaceC80854v, R r14, InterfaceC88513c<R, ? super T, R> interfaceC88513c) {
        this.f147002d = interfaceC80854v;
        this.f147003e = r14;
        this.f147004f = interfaceC88513c;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super R> interfaceC80832a0) {
        this.f147002d.subscribe(new a(interfaceC80832a0, this.f147004f, this.f147003e));
    }
}
