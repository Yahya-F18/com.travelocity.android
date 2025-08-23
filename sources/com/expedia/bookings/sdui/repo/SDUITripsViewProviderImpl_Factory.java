package com.expedia.bookings.sdui.repo;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SDUITripsViewProviderImpl_Factory implements InterfaceC86007c<SDUITripsViewProviderImpl> {
    private final InterfaceC83974a<SDUITripsViewRepo> tripsRepoProvider;

    public SDUITripsViewProviderImpl_Factory(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a) {
        this.tripsRepoProvider = interfaceC83974a;
    }

    public static SDUITripsViewProviderImpl_Factory create(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a) {
        return new SDUITripsViewProviderImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsViewProviderImpl newInstance(SDUITripsViewRepo sDUITripsViewRepo) {
        return new SDUITripsViewProviderImpl(sDUITripsViewRepo);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsViewProviderImpl get() {
        return newInstance(this.tripsRepoProvider.get());
    }
}
