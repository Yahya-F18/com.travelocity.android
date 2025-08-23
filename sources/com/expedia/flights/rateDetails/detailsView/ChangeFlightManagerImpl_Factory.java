package com.expedia.flights.rateDetails.detailsView;

import com.expedia.flights.details.tracking.FlightsDetailsViewTracking;
import p714wr.FlightsStandardFareSelectedJourneyDetails;
import vt3.C78331a;
import vt3.C78332b;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ChangeFlightManagerImpl_Factory implements InterfaceC86007c<ChangeFlightManagerImpl> {
    private final InterfaceC83974a<C78332b<Integer>> changeFlightPopUpPrimaryButtonClickProvider;
    private final InterfaceC83974a<C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog>> changeFlightsPopUpDataSubjectProvider;
    private final InterfaceC83974a<FlightsDetailsViewTracking> rateDetailsTrackingProvider;

    public ChangeFlightManagerImpl_Factory(InterfaceC83974a<C78332b<Integer>> interfaceC83974a, InterfaceC83974a<C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog>> interfaceC83974a2, InterfaceC83974a<FlightsDetailsViewTracking> interfaceC83974a3) {
        this.changeFlightPopUpPrimaryButtonClickProvider = interfaceC83974a;
        this.changeFlightsPopUpDataSubjectProvider = interfaceC83974a2;
        this.rateDetailsTrackingProvider = interfaceC83974a3;
    }

    public static ChangeFlightManagerImpl_Factory create(InterfaceC83974a<C78332b<Integer>> interfaceC83974a, InterfaceC83974a<C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog>> interfaceC83974a2, InterfaceC83974a<FlightsDetailsViewTracking> interfaceC83974a3) {
        return new ChangeFlightManagerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ChangeFlightManagerImpl newInstance(C78332b<Integer> c78332b, C78331a<FlightsStandardFareSelectedJourneyDetails.ChangeFlightDialog> c78331a, FlightsDetailsViewTracking flightsDetailsViewTracking) {
        return new ChangeFlightManagerImpl(c78332b, c78331a, flightsDetailsViewTracking);
    }

    @Override // xt3.InterfaceC83974a
    public ChangeFlightManagerImpl get() {
        return newInstance(this.changeFlightPopUpPrimaryButtonClickProvider.get(), this.changeFlightsPopUpDataSubjectProvider.get(), this.rateDetailsTrackingProvider.get());
    }
}
