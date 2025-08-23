package com.expedia.bookings.sdui.dialog;

import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsDialogButtonActionSubjectImpl_Factory implements InterfaceC86007c<TripsDialogButtonActionSubjectImpl> {
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;

    public TripsDialogButtonActionSubjectImpl_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        this.scopeProvider = interfaceC83974a;
    }

    public static TripsDialogButtonActionSubjectImpl_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a) {
        return new TripsDialogButtonActionSubjectImpl_Factory(interfaceC83974a);
    }

    public static TripsDialogButtonActionSubjectImpl newInstance(InterfaceC84103o0 interfaceC84103o0) {
        return new TripsDialogButtonActionSubjectImpl(interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public TripsDialogButtonActionSubjectImpl get() {
        return newInstance(this.scopeProvider.get());
    }
}
