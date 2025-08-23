package jt3;

import et3.AbstractC25662c;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;

/* compiled from: ObservableRangeLong.java */
/* renamed from: jt3.n2 */
/* loaded from: classes11.dex */
public final class C38071n2 extends AbstractC80849q<Long> {

    /* renamed from: d */
    public final long f146886d;

    /* renamed from: e */
    public final long f146887e;

    /* compiled from: ObservableRangeLong.java */
    /* renamed from: jt3.n2$a */
    public static final class a extends AbstractC25662c<Long> {
        private static final long serialVersionUID = 396518478098735504L;

        /* renamed from: d */
        public final InterfaceC80856x<? super Long> f146888d;

        /* renamed from: e */
        public final long f146889e;

        /* renamed from: f */
        public long f146890f;

        /* renamed from: g */
        public boolean f146891g;

        public a(InterfaceC80856x<? super Long> interfaceC80856x, long j14, long j15) {
            this.f146888d = interfaceC80856x;
            this.f146890f = j14;
            this.f146889e = j15;
        }

        @Override // st3.InterfaceC69716g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long poll() {
            long j14 = this.f146890f;
            if (j14 != this.f146889e) {
                this.f146890f = 1 + j14;
                return Long.valueOf(j14);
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
            this.f146891g = true;
            return 1;
        }

        @Override // st3.InterfaceC69716g
        public void clear() {
            this.f146890f = this.f146889e;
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
            return this.f146890f == this.f146889e;
        }

        public void run() {
            if (this.f146891g) {
                return;
            }
            InterfaceC80856x<? super Long> interfaceC80856x = this.f146888d;
            long j14 = this.f146889e;
            for (long j15 = this.f146890f; j15 != j14 && get() == 0; j15++) {
                interfaceC80856x.onNext(Long.valueOf(j15));
            }
            if (get() == 0) {
                lazySet(1);
                interfaceC80856x.onComplete();
            }
        }
    }

    public C38071n2(long j14, long j15) {
        this.f146886d = j14;
        this.f146887e = j15;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super Long> interfaceC80856x) {
        long j14 = this.f146886d;
        a aVar = new a(interfaceC80856x, j14, this.f146887e + j14);
        interfaceC80856x.onSubscribe(aVar);
        aVar.run();
    }
}
