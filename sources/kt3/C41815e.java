package kt3;

import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88517g;

/* compiled from: SingleDoOnSuccess.java */
/* renamed from: kt3.e */
/* loaded from: classes11.dex */
public final class C41815e<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final InterfaceC80834b0<T> f166046d;

    /* renamed from: e */
    public final InterfaceC88517g<? super T> f166047e;

    /* compiled from: SingleDoOnSuccess.java */
    /* renamed from: kt3.e$a */
    public final class a implements InterfaceC80832a0<T> {

        /* renamed from: d */
        public final InterfaceC80832a0<? super T> f166048d;

        public a(InterfaceC80832a0<? super T> interfaceC80832a0) {
            this.f166048d = interfaceC80832a0;
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            this.f166048d.onError(th4);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f166048d.onSubscribe(interfaceC83962c);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            try {
                C41815e.this.f166047e.accept(t14);
                this.f166048d.onSuccess(t14);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f166048d.onError(th4);
            }
        }
    }

    public C41815e(InterfaceC80834b0<T> interfaceC80834b0, InterfaceC88517g<? super T> interfaceC88517g) {
        this.f166046d = interfaceC80834b0;
        this.f166047e = interfaceC88517g;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        this.f166046d.mo255791a(new a(interfaceC80832a0));
    }
}
