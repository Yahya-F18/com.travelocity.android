package com.expedia.bookings.tripplanning.flight;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningFlightSectionUseCase_Factory implements InterfaceC86007c<TripPlanningFlightSectionUseCase> {
    private final InterfaceC83974a<PointOfSaleSource> posSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripPlanningFoldersTracking> tripPlanningFoldersTrackingProvider;

    public TripPlanningFlightSectionUseCase_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3) {
        this.stringSourceProvider = interfaceC83974a;
        this.tripPlanningFoldersTrackingProvider = interfaceC83974a2;
        this.posSourceProvider = interfaceC83974a3;
    }

    public static TripPlanningFlightSectionUseCase_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3) {
        return new TripPlanningFlightSectionUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripPlanningFlightSectionUseCase newInstance(StringSource stringSource, TripPlanningFoldersTracking tripPlanningFoldersTracking, PointOfSaleSource pointOfSaleSource) {
        return new TripPlanningFlightSectionUseCase(stringSource, tripPlanningFoldersTracking, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningFlightSectionUseCase get() {
        return newInstance(this.stringSourceProvider.get(), this.tripPlanningFoldersTrackingProvider.get(), this.posSourceProvider.get());
    }
}
