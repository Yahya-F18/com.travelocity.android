package jt3;

import at3.EnumC5404d;
import et3.AbstractC25661b;
import java.util.Collection;
import java.util.Objects;
import pt3.C60986j;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import ys3.C86095a;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ObservableDistinct.java */
/* renamed from: jt3.j0 */
/* loaded from: classes11.dex */
public final class C38045j0<T, K> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, K> f146613e;

    /* renamed from: f */
    public final InterfaceC88528r<? extends Collection<? super K>> f146614f;

    /* compiled from: ObservableDistinct.java */
    /* renamed from: jt3.j0$a */
    public static final class a<T, K> extends AbstractC25661b<T, T> {

        /* renamed from: i */
        public final Collection<? super K> f146615i;

        /* renamed from: j */
        public final InterfaceC88525o<? super T, K> f146616j;

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88525o<? super T, K> interfaceC88525o, Collection<? super K> collection) {
            super(interfaceC80856x);
            this.f146616j = interfaceC88525o;
            this.f146615i = collection;
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            return m76282e(i14);
        }

        @Override // et3.AbstractC25661b, st3.InterfaceC69716g
        public void clear() {
            this.f146615i.clear();
            super.clear();
        }

        @Override // et3.AbstractC25661b, ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f92764g) {
                return;
            }
            this.f92764g = true;
            this.f146615i.clear();
            this.f92761d.onComplete();
        }

        @Override // et3.AbstractC25661b, ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f92764g) {
                C74134a.m233755t(th4);
                return;
            }
            this.f92764g = true;
            this.f146615i.clear();
            this.f92761d.onError(th4);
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
                K kApply = this.f146616j.apply(t14);
                Objects.requireNonNull(kApply, "The keySelector returned a null key");
                if (this.f146615i.add(kApply)) {
                    this.f92761d.onNext(t14);
                }
            } catch (Throwable th4) {
                m76281d(th4);
            }
        }

        @Override // st3.InterfaceC69716g
        public T poll() throws Throwable {
            T tPoll;
            Collection<? super K> collection;
            K kApply;
            do {
                tPoll = this.f92763f.poll();
                if (tPoll == null) {
                    break;
                }
                collection = this.f146615i;
                kApply = this.f146616j.apply(tPoll);
                Objects.requireNonNull(kApply, "The keySelector returned a null key");
            } while (!collection.add(kApply));
            return tPoll;
        }
    }

    public C38045j0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, K> interfaceC88525o, InterfaceC88528r<? extends Collection<? super K>> interfaceC88528r) {
        super(interfaceC80854v);
        this.f146613e = interfaceC88525o;
        this.f146614f = interfaceC88528r;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        try {
            this.f146232d.subscribe(new a(interfaceC80856x, this.f146613e, (Collection) C60986j.m190455c(this.f146614f.get(), "The collectionSupplier returned a null Collection.")));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
        }
    }
}
