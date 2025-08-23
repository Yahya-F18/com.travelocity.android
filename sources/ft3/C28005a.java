package ft3;

import tt3.C74134a;
import ws3.AbstractC80833b;
import ws3.InterfaceC80835c;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;

/* compiled from: CompletableFromAction.java */
/* renamed from: ft3.a */
/* loaded from: classes11.dex */
public final class C28005a extends AbstractC80833b {

    /* renamed from: d */
    public final InterfaceC88511a f103809d;

    public C28005a(InterfaceC88511a interfaceC88511a) {
        this.f103809d = interfaceC88511a;
    }

    @Override // ws3.AbstractC80833b
    /* renamed from: i */
    public void mo83420i(InterfaceC80835c interfaceC80835c) {
        InterfaceC83962c interfaceC83962cEmpty = InterfaceC83962c.empty();
        interfaceC80835c.onSubscribe(interfaceC83962cEmpty);
        if (interfaceC83962cEmpty.isDisposed()) {
            return;
        }
        try {
            this.f103809d.run();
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
