package ft3;

import java.util.concurrent.Callable;
import tt3.C74134a;
import ws3.AbstractC80833b;
import ws3.InterfaceC80835c;
import xs3.InterfaceC83962c;
import ys3.C86095a;

/* compiled from: CompletableFromCallable.java */
/* renamed from: ft3.b */
/* loaded from: classes11.dex */
public final class C28006b extends AbstractC80833b {

    /* renamed from: d */
    public final Callable<?> f103810d;

    public C28006b(Callable<?> callable) {
        this.f103810d = callable;
    }

    @Override // ws3.AbstractC80833b
    /* renamed from: i */
    public void mo83420i(InterfaceC80835c interfaceC80835c) {
        InterfaceC83962c interfaceC83962cEmpty = InterfaceC83962c.empty();
        interfaceC80835c.onSubscribe(interfaceC83962cEmpty);
        try {
            this.f103810d.call();
            if (interfaceC83962cEmpty.isDisposed()) {
                return;
            }
            interfaceC80835c.onComplete();
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            if (interfaceC83962cEmpty.isDisposed()) {
                C74134a.m233755t(th4);
            } else {
                interfaceC80835c.onError(th4);
            }
        }
    }
}
