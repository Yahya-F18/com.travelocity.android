package com.expedia.bookings.fragment;

import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PendingPointsDialogFragment_Injector_Factory implements InterfaceC86007c<PendingPointsDialogFragment.Injector> {
    private final InterfaceC83974a<PendingPointsDialogFragment.Dependencies> dependenciesProvider;

    public PendingPointsDialogFragment_Injector_Factory(InterfaceC83974a<PendingPointsDialogFragment.Dependencies> interfaceC83974a) {
        this.dependenciesProvider = interfaceC83974a;
    }

    public static PendingPointsDialogFragment_Injector_Factory create(InterfaceC83974a<PendingPointsDialogFragment.Dependencies> interfaceC83974a) {
        return new PendingPointsDialogFragment_Injector_Factory(interfaceC83974a);
    }

    public static PendingPointsDialogFragment.Injector newInstance(PendingPointsDialogFragment.Dependencies dependencies) {
        return new PendingPointsDialogFragment.Injector(dependencies);
    }

    @Override // xt3.InterfaceC83974a
    public PendingPointsDialogFragment.Injector get() {
        return newInstance(this.dependenciesProvider.get());
    }
}
