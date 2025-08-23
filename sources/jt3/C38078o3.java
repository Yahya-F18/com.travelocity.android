package jt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableSubscribeOn.java */
/* renamed from: jt3.o3 */
/* loaded from: classes11.dex */
public final class C38078o3<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final AbstractC80857y f146952e;

    /* compiled from: ObservableSubscribeOn.java */
    /* renamed from: jt3.o3$a */
    public static final class a<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = 8094547886072529208L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146953d;

        /* renamed from: e */
        public final AtomicReference<InterfaceC83962c> f146954e = new AtomicReference<>();

        public a(InterfaceC80856x<? super T> interfaceC80856x) {
            this.f146953d = interfaceC80856x;
        }

        /* renamed from: a */
        public void m114120a(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f146954e);
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146953d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146953d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146953d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146954e, interfaceC83962c);
        }
    }

    /* compiled from: ObservableSubscribeOn.java */
    /* renamed from: jt3.o3$b */
    public final class b implements Runnable {

        /* renamed from: d */
        public final a<T> f146955d;

        public b(a<T> aVar) {
            this.f146955d = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            C38078o3.this.f146232d.subscribe(this.f146955d);
        }
    }

    public C38078o3(InterfaceC80854v<T> interfaceC80854v, AbstractC80857y abstractC80857y) {
        super(interfaceC80854v);
        this.f146952e = abstractC80857y;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        a aVar = new a(interfaceC80856x);
        interfaceC80856x.onSubscribe(aVar);
        aVar.m114120a(this.f146952e.mo166889e(new b(aVar)));
    }
}
