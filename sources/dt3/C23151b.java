package dt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import ct3.InterfaceC20656c;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collector;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* compiled from: ObservableCollectWithCollectorSingle.java */
/* renamed from: dt3.b */
/* loaded from: classes11.dex */
public final class C23151b<T, A, R> extends AbstractC80858z<R> implements InterfaceC20656c<R> {

    /* renamed from: d */
    public final AbstractC80849q<T> f80696d;

    /* renamed from: e */
    public final Collector<? super T, A, R> f80697e;

    /* compiled from: ObservableCollectWithCollectorSingle.java */
    /* renamed from: dt3.b$a */
    public static final class a<T, A, R> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80832a0<? super R> f80698d;

        /* renamed from: e */
        public final BiConsumer<A, T> f80699e;

        /* renamed from: f */
        public final Function<A, R> f80700f;

        /* renamed from: g */
        public InterfaceC83962c f80701g;

        /* renamed from: h */
        public boolean f80702h;

        /* renamed from: i */
        public A f80703i;

        public a(InterfaceC80832a0<? super R> interfaceC80832a0, A a14, BiConsumer<A, T> biConsumer, Function<A, R> function) {
            this.f80698d = interfaceC80832a0;
            this.f80703i = a14;
            this.f80699e = biConsumer;
            this.f80700f = function;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f80701g.dispose();
            this.f80701g = EnumC5403c.DISPOSED;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f80701g == EnumC5403c.DISPOSED;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f80702h) {
                return;
            }
            this.f80702h = true;
            this.f80701g = EnumC5403c.DISPOSED;
            A a14 = this.f80703i;
            this.f80703i = null;
            try {
                R rApply = this.f80700f.apply(a14);
                Objects.requireNonNull(rApply, "The finisher returned a null value");
                this.f80698d.onSuccess(rApply);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f80698d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f80702h) {
                C74134a.m233755t(th4);
                return;
            }
            this.f80702h = true;
            this.f80701g = EnumC5403c.DISPOSED;
            this.f80703i = null;
            this.f80698d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f80702h) {
                return;
            }
            try {
                this.f80699e.accept(this.f80703i, t14);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f80701g.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f80701g, interfaceC83962c)) {
                this.f80701g = interfaceC83962c;
                this.f80698d.onSubscribe(this);
            }
        }
    }

    public C23151b(AbstractC80849q<T> abstractC80849q, Collector<? super T, A, R> collector) {
        this.f80696d = abstractC80849q;
        this.f80697e = collector;
    }

    @Override // ct3.InterfaceC20656c
    /* renamed from: b */
    public AbstractC80849q<R> mo60559b() {
        return new C23150a(this.f80696d, this.f80697e);
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super R> interfaceC80832a0) {
        try {
            this.f80696d.subscribe(new a(interfaceC80832a0, this.f80697e.supplier().get(), this.f80697e.accumulator(), this.f80697e.finisher()));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25116s(th4, interfaceC80832a0);
        }
    }
}
