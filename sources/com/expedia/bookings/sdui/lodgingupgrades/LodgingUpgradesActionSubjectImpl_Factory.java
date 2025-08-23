package com.expedia.bookings.sdui.lodgingupgrades;

import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class LodgingUpgradesActionSubjectImpl_Factory implements InterfaceC86007c<LodgingUpgradesActionSubjectImpl> {
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public LodgingUpgradesActionSubjectImpl_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        this.scopeProvider = interfaceC83974a;
    }

    public static LodgingUpgradesActionSubjectImpl_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        return new LodgingUpgradesActionSubjectImpl_Factory(interfaceC83974a);
    }

    public static LodgingUpgradesActionSubjectImpl newInstance(InterfaceC84103o0 interfaceC84103o0) {
        return new LodgingUpgradesActionSubjectImpl(interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingUpgradesActionSubjectImpl get() {
        return newInstance(this.scopeProvider.get());
    }
}
