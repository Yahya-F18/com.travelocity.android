package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.Objects;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88512b;
import zs3.InterfaceC88528r;

/* compiled from: ObservableCollect.java */
/* renamed from: jt3.q */
/* loaded from: classes11.dex */
public final class C38086q<T, U> extends AbstractC37990a<T, U> {

    /* renamed from: e */
    public final InterfaceC88528r<? extends U> f147030e;

    /* renamed from: f */
    public final InterfaceC88512b<? super U, ? super T> f147031f;

    /* compiled from: ObservableCollect.java */
    /* renamed from: jt3.q$a */
    public static final class a<T, U> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super U> f147032d;

        /* renamed from: e */
        public final InterfaceC88512b<? super U, ? super T> f147033e;

        /* renamed from: f */
        public final U f147034f;

        /* renamed from: g */
        public InterfaceC83962c f147035g;

        /* renamed from: h */
        public boolean f147036h;

        public a(InterfaceC80856x<? super U> interfaceC80856x, U u14, InterfaceC88512b<? super U, ? super T> interfaceC88512b) {
            this.f147032d = interfaceC80856x;
            this.f147033e = interfaceC88512b;
            this.f147034f = u14;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147035g.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147035g.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f147036h) {
                return;
            }
            this.f147036h = true;
            this.f147032d.onNext(this.f147034f);
            this.f147032d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f147036h) {
                C74134a.m233755t(th4);
            } else {
                this.f147036h = true;
                this.f147032d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147036h) {
                return;
            }
            try {
                this.f147033e.accept(this.f147034f, t14);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f147035g.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f147035g, interfaceC83962c)) {
                this.f147035g = interfaceC83962c;
                this.f147032d.onSubscribe(this);
            }
        }
    }

    public C38086q(InterfaceC80854v<T> interfaceC80854v, InterfaceC88528r<? extends U> interfaceC88528r, InterfaceC88512b<? super U, ? super T> interfaceC88512b) {
        super(interfaceC80854v);
        this.f147030e = interfaceC88528r;
        this.f147031f = interfaceC88512b;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super U> interfaceC80856x) {
        try {
            U u14 = this.f147030e.get();
            Objects.requireNonNull(u14, "The initialSupplier returned a null value");
            this.f146232d.subscribe(new a(interfaceC80856x, u14, this.f147031f));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
        }
    }
}
