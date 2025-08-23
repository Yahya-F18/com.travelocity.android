package ps3;

import js3.AbstractC37961a;
import js3.InterfaceC37962b;
import ks3.C41707c;
import ks3.InterfaceC41706b;
import ls3.C45148a;
import ms3.InterfaceC53123a;
import ts3.C74126a;

/* compiled from: CompletableFromAction.java */
/* renamed from: ps3.a */
/* loaded from: classes11.dex */
public final class C60944a extends AbstractC37961a {

    /* renamed from: a */
    public final InterfaceC53123a f242555a;

    public C60944a(InterfaceC53123a interfaceC53123a) {
        this.f242555a = interfaceC53123a;
    }

    @Override // js3.AbstractC37961a
    /* renamed from: d */
    public void mo113793d(InterfaceC37962b interfaceC37962b) {
        InterfaceC41706b interfaceC41706bM131452a = C41707c.m131452a();
        interfaceC37962b.onSubscribe(interfaceC41706bM131452a);
        try {
            this.f242555a.run();
            if (interfaceC41706bM131452a.isDisposed()) {
                return;
            }
            interfaceC37962b.onComplete();
        } catch (Throwable th4) {
            C45148a.m142528a(th4);
            if (interfaceC41706bM131452a.isDisposed()) {
                C74126a.m233714k(th4);
            } else {
                interfaceC37962b.onError(th4);
            }
        }
    }
}
