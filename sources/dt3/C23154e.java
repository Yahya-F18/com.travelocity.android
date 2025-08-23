package dt3;

import et3.C25671l;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;

/* compiled from: ObservableFromCompletionStage.java */
/* renamed from: dt3.e */
/* loaded from: classes11.dex */
public final class C23154e<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final CompletionStage<T> f80713d;

    /* compiled from: ObservableFromCompletionStage.java */
    /* renamed from: dt3.e$a */
    public static final class a<T> extends AtomicReference<BiConsumer<T, Throwable>> implements BiConsumer<T, Throwable> {
        private static final long serialVersionUID = 45838553147237545L;

        @Override // java.util.function.BiConsumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(T t14, Throwable th4) {
            BiConsumer<T, Throwable> biConsumer = get();
            if (biConsumer != null) {
                biConsumer.accept(t14, th4);
            }
        }
    }

    /* compiled from: ObservableFromCompletionStage.java */
    /* renamed from: dt3.e$b */
    public static final class b<T> extends C25671l<T> implements BiConsumer<T, Throwable> {
        private static final long serialVersionUID = 4665335664328839859L;

        /* renamed from: f */
        public final a<T> f80714f;

        public b(InterfaceC80856x<? super T> interfaceC80856x, a<T> aVar) {
            super(interfaceC80856x);
            this.f80714f = aVar;
        }

        @Override // et3.C25671l, xs3.InterfaceC83962c
        public void dispose() {
            super.dispose();
            this.f80714f.set(null);
        }

        @Override // java.util.function.BiConsumer
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void accept(T t14, Throwable th4) {
            if (th4 != null) {
                this.f92780d.onError(th4);
            } else if (t14 != null) {
                m76287c(t14);
            } else {
                this.f92780d.onError(new NullPointerException("The CompletionStage terminated with null."));
            }
        }
    }

    public C23154e(CompletionStage<T> completionStage) {
        this.f80713d = completionStage;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a aVar = new a();
        b bVar = new b(interfaceC80856x, aVar);
        aVar.lazySet(bVar);
        interfaceC80856x.onSubscribe(bVar);
        this.f80713d.whenComplete(aVar);
    }
}
