package kt3;

import java.util.Objects;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: SingleMap.java */
/* renamed from: kt3.k */
/* loaded from: classes11.dex */
public final class C41821k<T, R> extends AbstractC80858z<R> {

    /* renamed from: d */
    public final InterfaceC80834b0<? extends T> f166060d;

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends R> f166061e;

    /* compiled from: SingleMap.java */
    /* renamed from: kt3.k$a */
    public static final class a<T, R> implements InterfaceC80832a0<T> {

        /* renamed from: d */
        public final InterfaceC80832a0<? super R> f166062d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends R> f166063e;

        public a(InterfaceC80832a0<? super R> interfaceC80832a0, InterfaceC88525o<? super T, ? extends R> interfaceC88525o) {
            this.f166062d = interfaceC80832a0;
            this.f166063e = interfaceC88525o;
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            this.f166062d.onError(th4);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f166062d.onSubscribe(interfaceC83962c);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            try {
                R rApply = this.f166063e.apply(t14);
                Objects.requireNonNull(rApply, "The mapper function returned a null value.");
                this.f166062d.onSuccess(rApply);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                onError(th4);
            }
        }
    }

    public C41821k(InterfaceC80834b0<? extends T> interfaceC80834b0, InterfaceC88525o<? super T, ? extends R> interfaceC88525o) {
        this.f166060d = interfaceC80834b0;
        this.f166061e = interfaceC88525o;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super R> interfaceC80832a0) {
        this.f166060d.mo255791a(new a(interfaceC80832a0, this.f166061e));
    }
}
