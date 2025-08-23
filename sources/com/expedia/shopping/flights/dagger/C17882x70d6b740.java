package com.expedia.shopping.flights.dagger;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.legacy.data.FlightResultsMapper;
import com.expedia.legacy.results.flexSearch.FlexSearchServiceManager;
import com.expedia.legacy.serviceManager.FlightSearchServiceManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_GetFlightResultsMapper$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17882x70d6b740 implements InterfaceC86007c<FlightResultsMapper> {
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<FlexSearchServiceManager> flexSearchServiceManagerProvider;
    private final InterfaceC83974a<FlightSearchServiceManager> flightSearchServiceManagerProvider;
    private final InterfaceC83974a<NotificationSpinnerService> notificationSpinnerServiceProvider;

    public C17882x70d6b740(InterfaceC83974a<FlightSearchServiceManager> interfaceC83974a, InterfaceC83974a<FlexSearchServiceManager> interfaceC83974a2, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a3, InterfaceC83974a<IFetchResources> interfaceC83974a4) {
        this.flightSearchServiceManagerProvider = interfaceC83974a;
        this.flexSearchServiceManagerProvider = interfaceC83974a2;
        this.notificationSpinnerServiceProvider = interfaceC83974a3;
        this.fetchResourcesProvider = interfaceC83974a4;
    }

    public static C17882x70d6b740 create(InterfaceC83974a<FlightSearchServiceManager> interfaceC83974a, InterfaceC83974a<FlexSearchServiceManager> interfaceC83974a2, InterfaceC83974a<NotificationSpinnerService> interfaceC83974a3, InterfaceC83974a<IFetchResources> interfaceC83974a4) {
        return new C17882x70d6b740(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FlightResultsMapper getFlightResultsMapper$project_travelocityRelease(FlightSearchServiceManager flightSearchServiceManager, FlexSearchServiceManager flexSearchServiceManager, NotificationSpinnerService notificationSpinnerService, IFetchResources iFetchResources) {
        return (FlightResultsMapper) C86010f.m270122e(FlightModule.INSTANCE.getFlightResultsMapper$project_travelocityRelease(flightSearchServiceManager, flexSearchServiceManager, notificationSpinnerService, iFetchResources));
    }

    @Override // xt3.InterfaceC83974a
    public FlightResultsMapper get() {
        return getFlightResultsMapper$project_travelocityRelease(this.flightSearchServiceManagerProvider.get(), this.flexSearchServiceManagerProvider.get(), this.notificationSpinnerServiceProvider.get(), this.fetchResourcesProvider.get());
    }
}
