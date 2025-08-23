package xs3;

import pt3.C60986j;
import zs3.InterfaceC88511a;

/* compiled from: ActionDisposable.java */
/* renamed from: xs3.a */
/* loaded from: classes11.dex */
public final class C83960a extends AbstractC83964e<InterfaceC88511a> {
    private static final long serialVersionUID = -8219729196779211169L;

    public C83960a(InterfaceC88511a interfaceC88511a) {
        super(interfaceC88511a);
    }

    @Override // xs3.AbstractC83964e
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo264279a(InterfaceC88511a interfaceC88511a) {
        try {
            interfaceC88511a.run();
        } catch (Throwable th4) {
            throw C60986j.m190459g(th4);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "ActionDisposable(disposed=" + isDisposed() + ", " + get() + ")";
    }
}
