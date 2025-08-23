package kt3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: SingleOnErrorReturn.java */
/* renamed from: kt3.m */
/* loaded from: classes11.dex */
public final class C41823m<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final InterfaceC80834b0<? extends T> f166070d;

    /* renamed from: e */
    public final InterfaceC88525o<? super Throwable, ? extends T> f166071e;

    /* renamed from: f */
    public final T f166072f;

    /* compiled from: SingleOnErrorReturn.java */
    /* renamed from: kt3.m$a */
    public final class a implements InterfaceC80832a0<T> {

        /* renamed from: d */
        public final InterfaceC80832a0<? super T> f166073d;

        public a(InterfaceC80832a0<? super T> interfaceC80832a0) {
            this.f166073d = interfaceC80832a0;
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            T tApply;
            C41823m c41823m = C41823m.this;
            InterfaceC88525o<? super Throwable, ? extends T> interfaceC88525o = c41823m.f166071e;
            if (interfaceC88525o != null) {
                try {
                    tApply = interfaceC88525o.apply(th4);
                } catch (Throwable th5) {
                    C86095a.m270326b(th5);
                    this.f166073d.onError(new CompositeException(th4, th5));
                    return;
                }
            } else {
                tApply = c41823m.f166072f;
            }
            if (tApply != null) {
                this.f166073d.onSuccess(tApply);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
            nullPointerException.initCause(th4);
            this.f166073d.onError(nullPointerException);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f166073d.onSubscribe(interfaceC83962c);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            this.f166073d.onSuccess(t14);
        }
    }

    public C41823m(InterfaceC80834b0<? extends T> interfaceC80834b0, InterfaceC88525o<? super Throwable, ? extends T> interfaceC88525o, T t14) {
        this.f166070d = interfaceC80834b0;
        this.f166071e = interfaceC88525o;
        this.f166072f = t14;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        this.f166070d.mo255791a(new a(interfaceC80832a0));
    }
}
