package kt3;

import java.util.Objects;
import java.util.concurrent.Callable;
import tt3.C74134a;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* compiled from: SingleFromCallable.java */
/* renamed from: kt3.h */
/* loaded from: classes11.dex */
public final class C41818h<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final Callable<? extends T> f166057d;

    public C41818h(Callable<? extends T> callable) {
        this.f166057d = callable;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        InterfaceC83962c interfaceC83962cEmpty = InterfaceC83962c.empty();
        interfaceC80832a0.onSubscribe(interfaceC83962cEmpty);
        if (interfaceC83962cEmpty.isDisposed()) {
            return;
        }
        try {
            T tCall = this.f166057d.call();
            Objects.requireNonNull(tCall, "The callable returned a null value");
            if (interfaceC83962cEmpty.isDisposed()) {
                return;
            }
            interfaceC80832a0.onSuccess(tCall);
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            if (interfaceC83962cEmpty.isDisposed()) {
                C74134a.m233755t(th4);
            } else {
                interfaceC80832a0.onError(th4);
            }
        }
    }
}
