package jt3;

import et3.AbstractC25662c;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;

/* compiled from: ObservableRange.java */
/* renamed from: jt3.m2 */
/* loaded from: classes11.dex */
public final class C38065m2 extends AbstractC80849q<Integer> {

    /* renamed from: d */
    public final int f146783d;

    /* renamed from: e */
    public final long f146784e;

    /* compiled from: ObservableRange.java */
    /* renamed from: jt3.m2$a */
    public static final class a extends AbstractC25662c<Integer> {
        private static final long serialVersionUID = 396518478098735504L;

        /* renamed from: d */
        public final InterfaceC80856x<? super Integer> f146785d;

        /* renamed from: e */
        public final long f146786e;

        /* renamed from: f */
        public long f146787f;

        /* renamed from: g */
        public boolean f146788g;

        public a(InterfaceC80856x<? super Integer> interfaceC80856x, long j14, long j15) {
            this.f146785d = interfaceC80856x;
            this.f146787f = j14;
            this.f146786e = j15;
        }

        @Override // st3.InterfaceC69716g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer poll() {
            long j14 = this.f146787f;
            if (j14 != this.f146786e) {
                this.f146787f = 1 + j14;
                return Integer.valueOf((int) j14);
            }
            lazySet(1);
            return null;
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            if ((i14 & 1) == 0) {
                return 0;
            }
            this.f146788g = true;
            return 1;
        }

        @Override // st3.InterfaceC69716g
        public void clear() {
            this.f146787f = this.f146786e;
            lazySet(1);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            set(1);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get() != 0;
        }

        @Override // st3.InterfaceC69716g
        public boolean isEmpty() {
            return this.f146787f == this.f146786e;
        }

        public void run() {
            if (this.f146788g) {
                return;
            }
            InterfaceC80856x<? super Integer> interfaceC80856x = this.f146785d;
            long j14 = this.f146786e;
            for (long j15 = this.f146787f; j15 != j14 && get() == 0; j15++) {
                interfaceC80856x.onNext(Integer.valueOf((int) j15));
            }
            if (get() == 0) {
                lazySet(1);
                interfaceC80856x.onComplete();
            }
        }
    }

    public C38065m2(int i14, int i15) {
        this.f146783d = i14;
        this.f146784e = i14 + i15;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Integer> interfaceC80856x) {
        a aVar = new a(interfaceC80856x, this.f146783d, this.f146784e);
        interfaceC80856x.onSubscribe(aVar);
        aVar.run();
    }
}
