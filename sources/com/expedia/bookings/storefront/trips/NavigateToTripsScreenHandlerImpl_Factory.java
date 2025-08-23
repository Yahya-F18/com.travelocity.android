package com.expedia.bookings.storefront.trips;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.tripplanning.TripPlanningRouter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NavigateToTripsScreenHandlerImpl_Factory implements InterfaceC86007c<NavigateToTripsScreenHandlerImpl> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<TripsNavigationEventProducer> navEventProducerProvider;
    private final InterfaceC83974a<TripPlanningRouter> tripPlanningRouterProvider;

    public NavigateToTripsScreenHandlerImpl_Factory(InterfaceC83974a<AnalyticsLogger> interfaceC83974a, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a2, InterfaceC83974a<TripPlanningRouter> interfaceC83974a3) {
        this.analyticsLoggerProvider = interfaceC83974a;
        this.navEventProducerProvider = interfaceC83974a2;
        this.tripPlanningRouterProvider = interfaceC83974a3;
    }

    public static NavigateToTripsScreenHandlerImpl_Factory create(InterfaceC83974a<AnalyticsLogger> interfaceC83974a, InterfaceC83974a<TripsNavigationEventProducer> interfaceC83974a2, InterfaceC83974a<TripPlanningRouter> interfaceC83974a3) {
        return new NavigateToTripsScreenHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static NavigateToTripsScreenHandlerImpl newInstance(AnalyticsLogger analyticsLogger, TripsNavigationEventProducer tripsNavigationEventProducer, TripPlanningRouter tripPlanningRouter) {
        return new NavigateToTripsScreenHandlerImpl(analyticsLogger, tripsNavigationEventProducer, tripPlanningRouter);
    }

    @Override // xt3.InterfaceC83974a
    public NavigateToTripsScreenHandlerImpl get() {
        return newInstance(this.analyticsLoggerProvider.get(), this.navEventProducerProvider.get(), this.tripPlanningRouterProvider.get());
    }
}
