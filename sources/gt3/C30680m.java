package gt3;

import rx3.InterfaceC66731b;
import ws3.AbstractC80838f;

/* compiled from: FlowableOnBackpressureLatest.java */
/* renamed from: gt3.m */
/* loaded from: classes11.dex */
public final class C30680m<T> extends AbstractC30669b<T, T> {

    /* compiled from: FlowableOnBackpressureLatest.java */
    /* renamed from: gt3.m$a */
    public static final class a<T> extends AbstractC30668a<T, T> {
        private static final long serialVersionUID = 163080509307634843L;

        public a(InterfaceC66731b<? super T> interfaceC66731b) {
            super(interfaceC66731b);
        }

        @Override // rx3.InterfaceC66731b
        public void onNext(T t14) {
            this.f114616j.lazySet(t14);
            m91542c();
        }
    }

    public C30680m(AbstractC80838f<T> abstractC80838f) {
        super(abstractC80838f);
    }

    @Override // ws3.AbstractC80838f
    /* renamed from: q */
    public void mo91543q(InterfaceC66731b<? super T> interfaceC66731b) {
        this.f114617e.m255806p(new a(interfaceC66731b));
    }
}
