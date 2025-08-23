package jt3;

import at3.C5406f;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableSwitchIfEmpty.java */
/* renamed from: jt3.p3 */
/* loaded from: classes11.dex */
public final class C38084p3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC80854v<? extends T> f147009e;

    /* compiled from: ObservableSwitchIfEmpty.java */
    /* renamed from: jt3.p3$a */
    public static final class a<T> implements InterfaceC80856x<T> {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f147010d;

        /* renamed from: e */
        public final InterfaceC80854v<? extends T> f147011e;

        /* renamed from: g */
        public boolean f147013g = true;

        /* renamed from: f */
        public final C5406f f147012f = new C5406f();

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC80854v<? extends T> interfaceC80854v) {
            this.f147010d = interfaceC80856x;
            this.f147011e = interfaceC80854v;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (!this.f147013g) {
                this.f147010d.onComplete();
            } else {
                this.f147013g = false;
                this.f147011e.subscribe(this);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f147010d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f147013g) {
                this.f147013g = false;
            }
            this.f147010d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f147012f.m25123b(interfaceC83962c);
        }
    }

    public C38084p3(InterfaceC80854v<T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2) {
        super(interfaceC80854v);
        this.f147009e = interfaceC80854v2;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a aVar = new a(interfaceC80856x, this.f147009e);
        interfaceC80856x.onSubscribe(aVar.f147012f);
        this.f146232d.subscribe(aVar);
    }
}
