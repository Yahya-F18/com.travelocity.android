package jt3;

import et3.AbstractC25661b;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88527q;

/* compiled from: ObservableFilter.java */
/* renamed from: jt3.u0 */
/* loaded from: classes11.dex */
public final class C38109u0<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88527q<? super T> f147240e;

    /* compiled from: ObservableFilter.java */
    /* renamed from: jt3.u0$a */
    public static final class a<T> extends AbstractC25661b<T, T> {

        /* renamed from: i */
        public final InterfaceC88527q<? super T> f147241i;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88527q<? super T> interfaceC88527q) {
            super(interfaceC80856x);
            this.f147241i = interfaceC88527q;
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            return m76282e(i14);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f92765h != 0) {
                this.f92761d.onNext(null);
                return;
            }
            try {
                if (this.f147241i.test(t14)) {
                    this.f92761d.onNext(t14);
                }
            } catch (Throwable th4) {
                m76281d(th4);
            }
        }

        @Override // st3.InterfaceC69716g
        public T poll() throws Throwable {
            T tPoll;
            do {
                tPoll = this.f92763f.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f147241i.test(tPoll));
            return tPoll;
        }
    }

    public C38109u0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88527q<? super T> interfaceC88527q) {
        super(interfaceC80854v);
        this.f147240e = interfaceC88527q;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147240e));
    }
}
