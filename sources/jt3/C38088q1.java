package jt3;

import ct3.InterfaceC20656c;
import tt3.C74134a;
import ws3.AbstractC80833b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableIgnoreElementsCompletable.java */
/* renamed from: jt3.q1 */
/* loaded from: classes11.dex */
public final class C38088q1<T> extends AbstractC80833b implements InterfaceC20656c<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f147044d;

    public C38088q1(InterfaceC80854v<T> interfaceC80854v) {
        this.f147044d = interfaceC80854v;
    }

    @Override // ct3.InterfaceC20656c
    /* renamed from: b */
    public AbstractC80849q<T> mo60559b() {
        return C74134a.m233751p(new C38082p1(this.f147044d));
    }

    @Override // ws3.AbstractC80833b
    /* renamed from: i */
    public void mo83420i(InterfaceC80835c interfaceC80835c) {
        this.f147044d.subscribe(new a(interfaceC80835c));
    }

    /* compiled from: ObservableIgnoreElementsCompletable.java */
    /* renamed from: jt3.q1$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80835c f147045d;

        /* renamed from: e */
        public InterfaceC83962c f147046e;

        public a(InterfaceC80835c interfaceC80835c) {
            this.f147045d = interfaceC80835c;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f147046e.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f147046e.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f147045d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147045d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f147046e = interfaceC83962c;
            this.f147045d.onSubscribe(this);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
        }
    }
}
