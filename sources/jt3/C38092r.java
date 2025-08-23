package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import ct3.InterfaceC20656c;
import java.util.Objects;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88512b;
import zs3.InterfaceC88528r;

/* compiled from: ObservableCollectSingle.java */
/* renamed from: jt3.r */
/* loaded from: classes11.dex */
public final class C38092r<T, U> extends AbstractC80858z<U> implements InterfaceC20656c<U> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f147077d;

    /* renamed from: e */
    public final InterfaceC88528r<? extends U> f147078e;

    /* renamed from: f */
    public final InterfaceC88512b<? super U, ? super T> f147079f;

    /* compiled from: ObservableCollectSingle.java */
    /* renamed from: jt3.r$a */
    public static final class a<T, U> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80832a0<? super U> f147080d;

        /* renamed from: e */
        public final InterfaceC88512b<? super U, ? super T> f147081e;

        /* renamed from: f */
        public final U f147082f;

        /* renamed from: g */
        public InterfaceC83962c f147083g;

        /* renamed from: h */
        public boolean f147084h;

        public a(InterfaceC80832a0<? super U> interfaceC80832a0, U u14, InterfaceC88512b<? super U, ? super T> interfaceC88512b) {
            this.f147080d = interfaceC80832a0;
            this.f147081e = interfaceC88512b;
            this.f147082f = u14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147083g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147083g.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147084h) {
                return;
            }
            this.f147084h = true;
            this.f147080d.onSuccess(this.f147082f);
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147084h) {
                C74134a.m233755t(th4);
            } else {
                this.f147084h = true;
                this.f147080d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147084h) {
                return;
            }
            try {
                this.f147081e.accept(this.f147082f, t14);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f147083g.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147083g, interfaceC83962c)) {
                this.f147083g = interfaceC83962c;
                this.f147080d.onSubscribe(this);
            }
        }
    }

    public C38092r(InterfaceC80854v<T> interfaceC80854v, InterfaceC88528r<? extends U> interfaceC88528r, InterfaceC88512b<? super U, ? super T> interfaceC88512b) {
        this.f147077d = interfaceC80854v;
        this.f147078e = interfaceC88528r;
        this.f147079f = interfaceC88512b;
    }

    @Override // ct3.InterfaceC20656c
    /* renamed from: b */
    public AbstractC80849q<U> mo60559b() {
        return C74134a.m233751p(new C38086q(this.f147077d, this.f147078e, this.f147079f));
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super U> interfaceC80832a0) {
        try {
            U u14 = this.f147078e.get();
            Objects.requireNonNull(u14, "The initialSupplier returned a null value");
            this.f147077d.subscribe(new a(interfaceC80832a0, u14, this.f147079f));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25116s(th4, interfaceC80832a0);
        }
    }
}
