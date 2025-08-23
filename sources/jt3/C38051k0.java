package jt3;

import et3.AbstractC25661b;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88514d;
import zs3.InterfaceC88525o;

/* compiled from: ObservableDistinctUntilChanged.java */
/* renamed from: jt3.k0 */
/* loaded from: classes11.dex */
public final class C38051k0<T, K> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, K> f146641e;

    /* renamed from: f */
    public final InterfaceC88514d<? super K, ? super K> f146642f;

    /* compiled from: ObservableDistinctUntilChanged.java */
    /* renamed from: jt3.k0$a */
    public static final class a<T, K> extends AbstractC25661b<T, T> {

        /* renamed from: i */
        public final InterfaceC88525o<? super T, K> f146643i;

        /* renamed from: j */
        public final InterfaceC88514d<? super K, ? super K> f146644j;

        /* renamed from: k */
        public K f146645k;

        /* renamed from: l */
        public boolean f146646l;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88525o<? super T, K> interfaceC88525o, InterfaceC88514d<? super K, ? super K> interfaceC88514d) {
            super(interfaceC80856x);
            this.f146643i = interfaceC88525o;
            this.f146644j = interfaceC88514d;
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
                this.f92761d.onNext(t14);
                return;
            }
            try {
                K kApply = this.f146643i.apply(t14);
                if (this.f146646l) {
                    boolean zTest = this.f146644j.test(this.f146645k, kApply);
                    this.f146645k = kApply;
                    if (zTest) {
                        return;
                    }
                } else {
                    this.f146646l = true;
                    this.f146645k = kApply;
                }
                this.f92761d.onNext(t14);
            } catch (Throwable th4) {
                m76281d(th4);
            }
        }

        @Override // st3.InterfaceC69716g
        public T poll() throws Throwable {
            while (true) {
                T tPoll = this.f92763f.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f146643i.apply(tPoll);
                if (!this.f146646l) {
                    this.f146646l = true;
                    this.f146645k = kApply;
                    return tPoll;
                }
                if (!this.f146644j.test(this.f146645k, kApply)) {
                    this.f146645k = kApply;
                    return tPoll;
                }
                this.f146645k = kApply;
            }
        }
    }

    public C38051k0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, K> interfaceC88525o, InterfaceC88514d<? super K, ? super K> interfaceC88514d) {
        super(interfaceC80854v);
        this.f146641e = interfaceC88525o;
        this.f146642f = interfaceC88514d;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146641e, this.f146642f));
    }
}
