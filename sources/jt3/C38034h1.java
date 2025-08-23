package jt3;

import ot3.EnumC58361b;
import rx3.InterfaceC66730a;
import rx3.InterfaceC66732c;
import ws3.AbstractC80849q;
import ws3.InterfaceC80841i;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableFromPublisher.java */
/* renamed from: jt3.h1 */
/* loaded from: classes11.dex */
public final class C38034h1<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final InterfaceC66730a<? extends T> f146546d;

    /* compiled from: ObservableFromPublisher.java */
    /* renamed from: jt3.h1$a */
    public static final class a<T> implements InterfaceC80841i<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146547d;

        /* renamed from: e */
        public InterfaceC66732c f146548e;

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146547d = interfaceC80856x;
        }

        @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
        /* renamed from: a */
        public void mo91540a(InterfaceC66732c interfaceC66732c) {
            if (EnumC58361b.m182629q(this.f146548e, interfaceC66732c)) {
                this.f146548e = interfaceC66732c;
                this.f146547d.onSubscribe(this);
                interfaceC66732c.request(Long.MAX_VALUE);
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146548e.cancel();
            this.f146548e = EnumC58361b.CANCELLED;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146548e == EnumC58361b.CANCELLED;
        }

        @Override // rx3.InterfaceC66731b
        public void onComplete() {
            this.f146547d.onComplete();
        }

        @Override // rx3.InterfaceC66731b
        public void onError(Throwable th4) {
            this.f146547d.onError(th4);
        }

        @Override // rx3.InterfaceC66731b
        public void onNext(T t14) {
            this.f146547d.onNext(t14);
        }
    }

    public C38034h1(InterfaceC66730a<? extends T> interfaceC66730a) {
        this.f146546d = interfaceC66730a;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146546d.mo76686a(new a(interfaceC80856x));
    }
}
