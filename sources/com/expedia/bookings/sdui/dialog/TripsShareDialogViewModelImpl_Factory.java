package com.expedia.bookings.sdui.dialog;

import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.itin.tripstore.utils.TripsShareableLink;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.trips.provider.TripInviteProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsShareDialogViewModelImpl_Factory implements InterfaceC86007c<TripsShareDialogViewModelImpl> {
    private final InterfaceC83974a<GrowthTracking> growthTrackingProvider;
    private final InterfaceC83974a<SDUITripsViewRepo> repoProvider;
    private final InterfaceC83974a<TripInviteProvider> tripInviteProvider;
    private final InterfaceC83974a<TripsShareableLink> tripsShareableLinkProvider;

    public TripsShareDialogViewModelImpl_Factory(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a, InterfaceC83974a<TripsShareableLink> interfaceC83974a2, InterfaceC83974a<GrowthTracking> interfaceC83974a3, InterfaceC83974a<TripInviteProvider> interfaceC83974a4) {
        this.repoProvider = interfaceC83974a;
        this.tripsShareableLinkProvider = interfaceC83974a2;
        this.growthTrackingProvider = interfaceC83974a3;
        this.tripInviteProvider = interfaceC83974a4;
    }

    public static TripsShareDialogViewModelImpl_Factory create(InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a, InterfaceC83974a<TripsShareableLink> interfaceC83974a2, InterfaceC83974a<GrowthTracking> interfaceC83974a3, InterfaceC83974a<TripInviteProvider> interfaceC83974a4) {
        return new TripsShareDialogViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsShareDialogViewModelImpl newInstance(SDUITripsViewRepo sDUITripsViewRepo, TripsShareableLink tripsShareableLink, GrowthTracking growthTracking, TripInviteProvider tripInviteProvider) {
        return new TripsShareDialogViewModelImpl(sDUITripsViewRepo, tripsShareableLink, growthTracking, tripInviteProvider);
    }

    @Override // xt3.InterfaceC83974a
    public TripsShareDialogViewModelImpl get() {
        return newInstance(this.repoProvider.get(), this.tripsShareableLinkProvider.get(), this.growthTrackingProvider.get(), this.tripInviteProvider.get());
    }
}
