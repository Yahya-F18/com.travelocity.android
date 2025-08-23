package dt3;

import et3.AbstractC25661b;
import java.util.Objects;
import java.util.Optional;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88525o;

/* compiled from: ObservableMapOptional.java */
/* renamed from: dt3.h */
/* loaded from: classes11.dex */
public final class C23157h<T, R> extends AbstractC80849q<R> {

    /* renamed from: d */
    public final AbstractC80849q<T> f80724d;

    /* renamed from: e */
    public final InterfaceC88525o<? super T, Optional<? extends R>> f80725e;

    /* compiled from: ObservableMapOptional.java */
    /* renamed from: dt3.h$a */
    public static final class a<T, R> extends AbstractC25661b<T, R> {

        /* renamed from: i */
        public final InterfaceC88525o<? super T, Optional<? extends R>> f80726i;

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, Optional<? extends R>> interfaceC88525o) {
            super(interfaceC80856x);
            this.f80726i = interfaceC88525o;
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
                Optional<? extends R> optionalApply = this.f80726i.apply(t14);
                Objects.requireNonNull(optionalApply, "The mapper returned a null Optional");
                Optional<? extends R> optional = optionalApply;
                if (optional.isPresent()) {
                    this.f92761d.onNext(optional.get());
                }
            } catch (Throwable th4) {
                m76281d(th4);
            }
        }

        @Override // st3.InterfaceC69716g
        public R poll() throws Throwable {
            Optional<? extends R> optional;
            do {
                T tPoll = this.f92763f.poll();
                if (tPoll == null) {
                    return null;
                }
                Optional<? extends R> optionalApply = this.f80726i.apply(tPoll);
                Objects.requireNonNull(optionalApply, "The mapper returned a null Optional");
                optional = optionalApply;
            } while (!optional.isPresent());
            return optional.get();
        }
    }

    public C23157h(AbstractC80849q<T> abstractC80849q, InterfaceC88525o<? super T, Optional<? extends R>> interfaceC88525o) {
        this.f80724d = abstractC80849q;
        this.f80725e = interfaceC88525o;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        this.f80724d.subscribe(new a(interfaceC80856x, this.f80725e));
    }
}
