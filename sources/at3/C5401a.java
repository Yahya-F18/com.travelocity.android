package at3;

import java.util.concurrent.atomic.AtomicReferenceArray;
import xs3.InterfaceC83962c;

/* compiled from: ArrayCompositeDisposable.java */
/* renamed from: at3.a */
/* loaded from: classes11.dex */
public final class C5401a extends AtomicReferenceArray<InterfaceC83962c> implements InterfaceC83962c {
    private static final long serialVersionUID = 2746389416410565408L;

    public C5401a(int i14) {
        super(i14);
    }

    /* renamed from: a */
    public boolean m25103a(int i14, InterfaceC83962c interfaceC83962c) {
        InterfaceC83962c interfaceC83962c2;
        do {
            interfaceC83962c2 = get(i14);
            if (interfaceC83962c2 == EnumC5403c.DISPOSED) {
                interfaceC83962c.dispose();
                return false;
            }
        } while (!compareAndSet(i14, interfaceC83962c2, interfaceC83962c));
        if (interfaceC83962c2 == null) {
            return true;
        }
        interfaceC83962c2.dispose();
        return true;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        InterfaceC83962c andSet;
        if (get(0) != EnumC5403c.DISPOSED) {
            int length = length();
            for (int i14 = 0; i14 < length; i14++) {
                InterfaceC83962c interfaceC83962c = get(i14);
                EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
                if (interfaceC83962c != enumC5403c && (andSet = getAndSet(i14, enumC5403c)) != enumC5403c && andSet != null) {
                    andSet.dispose();
                }
            }
        }
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return get(0) == EnumC5403c.DISPOSED;
    }
}
