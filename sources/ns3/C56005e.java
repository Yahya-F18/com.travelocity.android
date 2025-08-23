package ns3;

import java.util.concurrent.atomic.AtomicReference;
import ks3.InterfaceC41706b;

/* compiled from: SequentialDisposable.java */
/* renamed from: ns3.e */
/* loaded from: classes11.dex */
public final class C56005e extends AtomicReference<InterfaceC41706b> implements InterfaceC41706b {
    private static final long serialVersionUID = -754898800686245608L;

    /* renamed from: a */
    public boolean m174795a(InterfaceC41706b interfaceC41706b) {
        return EnumC56002b.m174791i(this, interfaceC41706b);
    }

    @Override // ks3.InterfaceC41706b
    public void dispose() {
        EnumC56002b.m174789a(this);
    }

    @Override // ks3.InterfaceC41706b
    public boolean isDisposed() {
        return EnumC56002b.m174790b(get());
    }
}
