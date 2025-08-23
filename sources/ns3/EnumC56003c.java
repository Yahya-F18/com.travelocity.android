package ns3;

import ks3.InterfaceC41706b;

/* compiled from: EmptyDisposable.java */
/* renamed from: ns3.c */
/* loaded from: classes11.dex */
public enum EnumC56003c implements InterfaceC41706b {
    INSTANCE,
    NEVER;

    @Override // ks3.InterfaceC41706b
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // ks3.InterfaceC41706b
    public void dispose() {
    }
}
