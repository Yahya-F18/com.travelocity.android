package com.expedia.bookings.vac;

import com.expedia.bookings.itin.tripstore.utils.TripsShareableLink;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class TripCollaborationActivity_MembersInjector implements InterfaceC53110b<TripCollaborationActivity> {
    private final InterfaceC83974a<TripsShareableLink> tripShareableLinkProvider;

    public TripCollaborationActivity_MembersInjector(InterfaceC83974a<TripsShareableLink> interfaceC83974a) {
        this.tripShareableLinkProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<TripCollaborationActivity> create(InterfaceC83974a<TripsShareableLink> interfaceC83974a) {
        return new TripCollaborationActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectTripShareableLink(TripCollaborationActivity tripCollaborationActivity, TripsShareableLink tripsShareableLink) {
        tripCollaborationActivity.tripShareableLink = tripsShareableLink;
    }

    public void injectMembers(TripCollaborationActivity tripCollaborationActivity) {
        injectTripShareableLink(tripCollaborationActivity, this.tripShareableLinkProvider.get());
    }
}
