package gt3;

import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import ws3.AbstractC80838f;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlowableFromObservable.java */
/* renamed from: gt3.e */
/* loaded from: classes11.dex */
public final class C30672e<T> extends AbstractC80838f<T> {

    /* renamed from: e */
    public final InterfaceC80854v<T> f114646e;

    public C30672e(InterfaceC80854v<T> interfaceC80854v) {
        this.f114646e = interfaceC80854v;
    }

    @Override // ws3.AbstractC80838f
    /* renamed from: q */
    public void mo91543q(InterfaceC66731b<? super T> interfaceC66731b) {
        this.f114646e.subscribe(new a(interfaceC66731b));
    }

    /* compiled from: FlowableFromObservable.java */
    /* renamed from: gt3.e$a */
    public static final class a<T> implements InterfaceC80856x<T>, InterfaceC66732c {

        /* renamed from: d */
        public final InterfaceC66731b<? super T> f114647d;

        /* renamed from: e */
        public InterfaceC83962c f114648e;

        public a(InterfaceC66731b<? super T> interfaceC66731b) {
            this.f114647d = interfaceC66731b;
        }

        @Override // rx3.InterfaceC66732c
        public void cancel() {
            this.f114648e.dispose();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f114647d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f114647d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f114647d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f114648e = interfaceC83962c;
            this.f114647d.mo91540a(this);
        }

        @Override // rx3.InterfaceC66732c
        public void request(long j14) {
        }
    }
}
