package jt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicBoolean;
import tt3.C74134a;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableUnsubscribeOn.java */
/* renamed from: jt3.g4 */
/* loaded from: classes11.dex */
public final class C38031g4<T> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final AbstractC80857y f146527e;

    /* compiled from: ObservableUnsubscribeOn.java */
    /* renamed from: jt3.g4$a */
    public static final class a<T> extends AtomicBoolean implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = 1015244841293359600L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146528d;

        /* renamed from: e */
        public final AbstractC80857y f146529e;

        /* renamed from: f */
        public InterfaceC83962c f146530f;

        /* compiled from: ObservableUnsubscribeOn.java */
        /* renamed from: jt3.g4$a$a, reason: collision with other inner class name */
        public final class RunnableC89859a implements Runnable {
            public RunnableC89859a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f146530f.dispose();
            }
        }

        public a(InterfaceC80856x<? super T> interfaceC80856x, AbstractC80857y abstractC80857y) {
            this.f146528d = interfaceC80856x;
            this.f146529e = abstractC80857y;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f146529e.mo166889e(new RunnableC89859a());
            }
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return get();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (get()) {
                return;
            }
            this.f146528d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (get()) {
                C74134a.m233755t(th4);
            } else {
                this.f146528d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (get()) {
                return;
            }
            this.f146528d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146530f, interfaceC83962c)) {
                this.f146530f = interfaceC83962c;
                this.f146528d.onSubscribe(this);
            }
        }
    }

    public C38031g4(InterfaceC80854v<T> interfaceC80854v, AbstractC80857y abstractC80857y) {
        super(interfaceC80854v);
        this.f146527e = abstractC80857y;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146527e));
    }
}
