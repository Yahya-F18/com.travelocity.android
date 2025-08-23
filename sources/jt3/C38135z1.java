package jt3;

import et3.AbstractC25661b;
import java.util.Objects;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88525o;

/* compiled from: ObservableMap.java */
/* renamed from: jt3.z1 */
/* loaded from: classes11.dex */
public final class C38135z1<T, U> extends AbstractC37990a<T, U> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends U> f147506e;

    /* compiled from: ObservableMap.java */
    /* renamed from: jt3.z1$a */
    public static final class a<T, U> extends AbstractC25661b<T, U> {

        /* renamed from: i */
        public final InterfaceC88525o<? super T, ? extends U> f147507i;

        public a(InterfaceC80856x<? super U> interfaceC80856x, InterfaceC88525o<? super T, ? extends U> interfaceC88525o) {
            super(interfaceC80856x);
            this.f147507i = interfaceC88525o;
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            return m76282e(i14);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f92764g) {
                return;
            }
            if (this.f92765h != 0) {
                this.f92761d.onNext(null);
                return;
            }
            try {
                U uApply = this.f147507i.apply(t14);
                Objects.requireNonNull(uApply, "The mapper function returned a null value.");
                this.f92761d.onNext(uApply);
            } catch (Throwable th4) {
                m76281d(th4);
            }
        }

        @Override // st3.InterfaceC69716g
        public U poll() throws Throwable {
            T tPoll = this.f92763f.poll();
            if (tPoll == null) {
                return null;
            }
            U uApply = this.f147507i.apply(tPoll);
            Objects.requireNonNull(uApply, "The mapper function returned a null value.");
            return uApply;
        }
    }

    public C38135z1(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends U> interfaceC88525o) {
        super(interfaceC80854v);
        this.f147506e = interfaceC88525o;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super U> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f147506e));
    }
}
