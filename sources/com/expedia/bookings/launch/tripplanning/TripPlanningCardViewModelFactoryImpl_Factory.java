package com.expedia.bookings.launch.tripplanning;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tripplanning.TripPlanningRouter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripPlanningCardViewModelFactoryImpl_Factory implements InterfaceC86007c<TripPlanningCardViewModelFactoryImpl> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripPlanningRouter> tripPlanningRouterProvider;
    private final InterfaceC83974a<TripPlanningTracking> tripPlanningTrackingProvider;

    public TripPlanningCardViewModelFactoryImpl_Factory(InterfaceC83974a<TripPlanningRouter> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TripPlanningTracking> interfaceC83974a3) {
        this.tripPlanningRouterProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.tripPlanningTrackingProvider = interfaceC83974a3;
    }

    public static TripPlanningCardViewModelFactoryImpl_Factory create(InterfaceC83974a<TripPlanningRouter> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TripPlanningTracking> interfaceC83974a3) {
        return new TripPlanningCardViewModelFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripPlanningCardViewModelFactoryImpl newInstance(TripPlanningRouter tripPlanningRouter, StringSource stringSource, TripPlanningTracking tripPlanningTracking) {
        return new TripPlanningCardViewModelFactoryImpl(tripPlanningRouter, stringSource, tripPlanningTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningCardViewModelFactoryImpl get() {
        return newInstance(this.tripPlanningRouterProvider.get(), this.stringSourceProvider.get(), this.tripPlanningTrackingProvider.get());
    }
}
