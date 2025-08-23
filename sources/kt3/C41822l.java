package kt3;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import ws3.AbstractC80857y;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import xs3.InterfaceC83962c;

/* compiled from: SingleObserveOn.java */
/* renamed from: kt3.l */
/* loaded from: classes11.dex */
public final class C41822l<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final InterfaceC80834b0<T> f166064d;

    /* renamed from: e */
    public final AbstractC80857y f166065e;

    /* compiled from: SingleObserveOn.java */
    /* renamed from: kt3.l$a */
    public static final class a<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80832a0<T>, InterfaceC83962c, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;

        /* renamed from: d */
        public final InterfaceC80832a0<? super T> f166066d;

        /* renamed from: e */
        public final AbstractC80857y f166067e;

        /* renamed from: f */
        public T f166068f;

        /* renamed from: g */
        public Throwable f166069g;

        public a(InterfaceC80832a0<? super T> interfaceC80832a0, AbstractC80857y abstractC80857y) {
            this.f166066d = interfaceC80832a0;
            this.f166067e = abstractC80857y;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            this.f166069g = th4;
            EnumC5403c.m25106p(this, this.f166067e.mo166889e(this));
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25109s(this, interfaceC83962c)) {
                this.f166066d.onSubscribe(this);
            }
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            this.f166068f = t14;
            EnumC5403c.m25106p(this, this.f166067e.mo166889e(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th4 = this.f166069g;
            if (th4 != null) {
                this.f166066d.onError(th4);
            } else {
                this.f166066d.onSuccess(this.f166068f);
            }
        }
    }

    public C41822l(InterfaceC80834b0<T> interfaceC80834b0, AbstractC80857y abstractC80857y) {
        this.f166064d = interfaceC80834b0;
        this.f166065e = abstractC80857y;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        this.f166064d.mo255791a(new a(interfaceC80832a0, this.f166065e));
    }
}
