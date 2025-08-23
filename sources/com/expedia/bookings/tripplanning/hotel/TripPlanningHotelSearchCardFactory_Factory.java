package com.expedia.bookings.tripplanning.hotel;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningHotelSearchCardFactory_Factory implements InterfaceC86007c<TripPlanningHotelSearchCardFactory> {
    private final InterfaceC83974a<HotelSearchCardTracking> hotelSearchCardTrackingProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public TripPlanningHotelSearchCardFactory_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<HotelSearchCardTracking> interfaceC83974a2) {
        this.stringSourceProvider = interfaceC83974a;
        this.hotelSearchCardTrackingProvider = interfaceC83974a2;
    }

    public static TripPlanningHotelSearchCardFactory_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<HotelSearchCardTracking> interfaceC83974a2) {
        return new TripPlanningHotelSearchCardFactory_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripPlanningHotelSearchCardFactory newInstance(StringSource stringSource, HotelSearchCardTracking hotelSearchCardTracking) {
        return new TripPlanningHotelSearchCardFactory(stringSource, hotelSearchCardTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningHotelSearchCardFactory get() {
        return newInstance(this.stringSourceProvider.get(), this.hotelSearchCardTrackingProvider.get());
    }
}
