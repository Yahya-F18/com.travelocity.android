package com.expedia.bookings.itin.confirmation.share;

import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.tripstore.utils.TripsShareableLink;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.provider.TripInviteProvider;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationShareButtonViewModelImpl_Factory implements InterfaceC86007c<ItinConfirmationShareButtonViewModelImpl> {
    private final InterfaceC83974a<AbstractC84087k0> dispatcherProvider;
    private final InterfaceC83974a<GrowthTracking> growthTrackingProvider;
    private final InterfaceC83974a<ItinConfirmationType> itinConfirmationTypeProvider;
    private final InterfaceC83974a<SDUITripsViewRepo> repoProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<ItinConfirmationTracking> trackingProvider;
    private final InterfaceC83974a<TripInviteProvider> tripInviteProvider;
    private final InterfaceC83974a<TripsShareableLink> tripsShareableLinkProvider;

    public ItinConfirmationShareButtonViewModelImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a2, InterfaceC83974a<TripsShareableLink> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5, InterfaceC83974a<ItinConfirmationType> interfaceC83974a6, InterfaceC83974a<TripInviteProvider> interfaceC83974a7, InterfaceC83974a<GrowthTracking> interfaceC83974a8) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.repoProvider = interfaceC83974a2;
        this.tripsShareableLinkProvider = interfaceC83974a3;
        this.dispatcherProvider = interfaceC83974a4;
        this.trackingProvider = interfaceC83974a5;
        this.itinConfirmationTypeProvider = interfaceC83974a6;
        this.tripInviteProvider = interfaceC83974a7;
        this.growthTrackingProvider = interfaceC83974a8;
    }

    public static ItinConfirmationShareButtonViewModelImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SDUITripsViewRepo> interfaceC83974a2, InterfaceC83974a<TripsShareableLink> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5, InterfaceC83974a<ItinConfirmationType> interfaceC83974a6, InterfaceC83974a<TripInviteProvider> interfaceC83974a7, InterfaceC83974a<GrowthTracking> interfaceC83974a8) {
        return new ItinConfirmationShareButtonViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static ItinConfirmationShareButtonViewModelImpl newInstance(TnLEvaluator tnLEvaluator, SDUITripsViewRepo sDUITripsViewRepo, TripsShareableLink tripsShareableLink, AbstractC84087k0 abstractC84087k0, ItinConfirmationTracking itinConfirmationTracking, ItinConfirmationType itinConfirmationType, TripInviteProvider tripInviteProvider, GrowthTracking growthTracking) {
        return new ItinConfirmationShareButtonViewModelImpl(tnLEvaluator, sDUITripsViewRepo, tripsShareableLink, abstractC84087k0, itinConfirmationTracking, itinConfirmationType, tripInviteProvider, growthTracking);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationShareButtonViewModelImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.repoProvider.get(), this.tripsShareableLinkProvider.get(), this.dispatcherProvider.get(), this.trackingProvider.get(), this.itinConfirmationTypeProvider.get(), this.tripInviteProvider.get(), this.growthTrackingProvider.get());
    }
}
