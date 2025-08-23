package dt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import et3.C25671l;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collector;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* compiled from: ObservableCollectWithCollector.java */
/* renamed from: dt3.a */
/* loaded from: classes11.dex */
public final class C23150a<T, A, R> extends AbstractC80849q<R> {

    /* renamed from: d */
    public final AbstractC80849q<T> f80689d;

    /* renamed from: e */
    public final Collector<? super T, A, R> f80690e;

    /* compiled from: ObservableCollectWithCollector.java */
    /* renamed from: dt3.a$a */
    public static final class a<T, A, R> extends C25671l<R> implements InterfaceC80856x<T> {
        private static final long serialVersionUID = -229544830565448758L;

        /* renamed from: f */
        public final BiConsumer<A, T> f80691f;

        /* renamed from: g */
        public final Function<A, R> f80692g;

        /* renamed from: h */
        public InterfaceC83962c f80693h;

        /* renamed from: i */
        public boolean f80694i;

        /* renamed from: j */
        public A f80695j;

        public a(InterfaceC80856x<? super R> interfaceC80856x, A a14, BiConsumer<A, T> biConsumer, Function<A, R> function) {
            super(interfaceC80856x);
            this.f80695j = a14;
            this.f80691f = biConsumer;
            this.f80692g = function;
        }

        @Override // et3.C25671l, xs3.InterfaceC83962c
        public void dispose() {
            super.dispose();
            this.f80693h.dispose();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f80694i) {
                return;
            }
            this.f80694i = true;
            this.f80693h = EnumC5403c.DISPOSED;
            A a14 = this.f80695j;
            this.f80695j = null;
            try {
                R rApply = this.f80692g.apply(a14);
                Objects.requireNonNull(rApply, "The finisher returned a null value");
                m76287c(rApply);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f92780d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f80694i) {
                C74134a.m233755t(th4);
                return;
            }
            this.f80694i = true;
            this.f80693h = EnumC5403c.DISPOSED;
            this.f80695j = null;
            this.f92780d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f80694i) {
                return;
            }
            try {
                this.f80691f.accept(this.f80695j, t14);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f80693h.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f80693h, interfaceC83962c)) {
                this.f80693h = interfaceC83962c;
                this.f92780d.onSubscribe(this);
            }
        }
    }

    public C23150a(AbstractC80849q<T> abstractC80849q, Collector<? super T, A, R> collector) {
        this.f80689d = abstractC80849q;
        this.f80690e = collector;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        try {
            this.f80689d.subscribe(new a(interfaceC80856x, this.f80690e.supplier().get(), this.f80690e.accumulator(), this.f80690e.finisher()));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
        }
    }
}
