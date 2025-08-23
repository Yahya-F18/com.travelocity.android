package com.expedia.bookings.sdui;

import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsPrefetchItemImpl_Factory implements InterfaceC86007c<TripsPrefetchItemImpl> {
    private final InterfaceC83974a<SDUITripsViewRepo> tripsViewRepoProvider;

    public TripsPrefetchItemImpl_Factory(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a) {
        this.tripsViewRepoProvider = interfaceC83974a;
    }

    public static TripsPrefetchItemImpl_Factory create(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a) {
        return new TripsPrefetchItemImpl_Factory(interfaceC83974a);
    }

    public static TripsPrefetchItemImpl newInstance(SDUITripsViewRepo sDUITripsViewRepo) {
        return new TripsPrefetchItemImpl(sDUITripsViewRepo);
    }

    @Override // xt3.InterfaceC83974a
    public TripsPrefetchItemImpl get() {
        return newInstance(this.tripsViewRepoProvider.get());
    }
}
