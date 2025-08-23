package com.expedia.bookings.sdui.bottomSheet;

import com.expedia.trips.provider.TripInviteProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsInviteActionHandler_Factory implements InterfaceC86007c<TripsInviteActionHandler> {
    private final InterfaceC83974a<TripInviteProvider> tripInviteProvider;

    public TripsInviteActionHandler_Factory(InterfaceC83974a<TripInviteProvider> interfaceC83974a) {
        this.tripInviteProvider = interfaceC83974a;
    }

    public static TripsInviteActionHandler_Factory create(InterfaceC83974a<TripInviteProvider> interfaceC83974a) {
        return new TripsInviteActionHandler_Factory(interfaceC83974a);
    }

    public static TripsInviteActionHandler newInstance(TripInviteProvider tripInviteProvider) {
        return new TripsInviteActionHandler(tripInviteProvider);
    }

    @Override // xt3.InterfaceC83974a
    public TripsInviteActionHandler get() {
        return newInstance(this.tripInviteProvider.get());
    }
}
