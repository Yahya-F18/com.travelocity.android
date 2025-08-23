package com.expedia.bookings.itin.hotel.cancelledmessage;

import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelItinCancelledMessageWidgetViewModel_Factory implements InterfaceC86007c<HotelItinCancelledMessageWidgetViewModel> {
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> tripsFeatureEligibilityCheckerProvider;

    public HotelItinCancelledMessageWidgetViewModel_Factory(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a3) {
        this.itinSubjectProvider = interfaceC83974a;
        this.identifierProvider = interfaceC83974a2;
        this.tripsFeatureEligibilityCheckerProvider = interfaceC83974a3;
    }

    public static HotelItinCancelledMessageWidgetViewModel_Factory create(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a3) {
        return new HotelItinCancelledMessageWidgetViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HotelItinCancelledMessageWidgetViewModel newInstance(C78331a<Itin> c78331a, ItinIdentifier itinIdentifier, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker) {
        return new HotelItinCancelledMessageWidgetViewModel(c78331a, itinIdentifier, tripsFeatureEligibilityChecker);
    }

    @Override // xt3.InterfaceC83974a
    public HotelItinCancelledMessageWidgetViewModel get() {
        return newInstance(this.itinSubjectProvider.get(), this.identifierProvider.get(), this.tripsFeatureEligibilityCheckerProvider.get());
    }
}
