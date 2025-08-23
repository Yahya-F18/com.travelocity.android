package com.expedia.bookings.tripplanning.car;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.car.utils.CarDateTimeFormatter;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.utils.navigation.CarRouter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningCarSectionUseCase_Factory implements InterfaceC86007c<TripPlanningCarSectionUseCase> {
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<CarDateTimeFormatter> formatterProvider;
    private final InterfaceC83974a<PointOfSaleSource> posSourceProvider;
    private final InterfaceC83974a<CarRouter> routerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripPlanningFoldersTracking> tripPlanningFoldersTrackingProvider;

    public TripPlanningCarSectionUseCase_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<CarDateTimeFormatter> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<CarRouter> interfaceC83974a6) {
        this.stringSourceProvider = interfaceC83974a;
        this.tripPlanningFoldersTrackingProvider = interfaceC83974a2;
        this.endPointProvider = interfaceC83974a3;
        this.formatterProvider = interfaceC83974a4;
        this.posSourceProvider = interfaceC83974a5;
        this.routerProvider = interfaceC83974a6;
    }

    public static TripPlanningCarSectionUseCase_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<CarDateTimeFormatter> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<CarRouter> interfaceC83974a6) {
        return new TripPlanningCarSectionUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static TripPlanningCarSectionUseCase newInstance(StringSource stringSource, TripPlanningFoldersTracking tripPlanningFoldersTracking, EndpointProviderInterface endpointProviderInterface, CarDateTimeFormatter carDateTimeFormatter, PointOfSaleSource pointOfSaleSource, CarRouter carRouter) {
        return new TripPlanningCarSectionUseCase(stringSource, tripPlanningFoldersTracking, endpointProviderInterface, carDateTimeFormatter, pointOfSaleSource, carRouter);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningCarSectionUseCase get() {
        return newInstance(this.stringSourceProvider.get(), this.tripPlanningFoldersTrackingProvider.get(), this.endPointProvider.get(), this.formatterProvider.get(), this.posSourceProvider.get(), this.routerProvider.get());
    }
}
