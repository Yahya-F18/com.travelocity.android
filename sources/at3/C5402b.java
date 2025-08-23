package at3;

import java.util.concurrent.atomic.AtomicReference;
import tt3.C74134a;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88516f;

/* compiled from: CancellableDisposable.java */
/* renamed from: at3.b */
/* loaded from: classes11.dex */
public final class C5402b extends AtomicReference<InterfaceC88516f> implements InterfaceC83962c {
    private static final long serialVersionUID = 5718521705281392066L;

    public C5402b(InterfaceC88516f interfaceC88516f) {
        super(interfaceC88516f);
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        InterfaceC88516f andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        try {
            andSet.cancel();
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            C74134a.m233755t(th4);
        }
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return get() == null;
    }
}
