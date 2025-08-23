package com.expedia.bookings.tripplanning.domain;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.repo.PropertySearchRepo;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.hotel.TripPlanningHotelSearchCardFactory;
import com.expedia.bookings.utils.GuestRatingFormatter;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningPropertyUnintendedUseCase_Factory implements InterfaceC86007c<TripPlanningPropertyUnintendedUseCase> {
    private final InterfaceC83974a<AbstractC80857y> mainThreadProvider;
    private final InterfaceC83974a<PropertySearchRepo> propertySearchRepoProvider;
    private final InterfaceC83974a<GuestRatingFormatter> ratingFormatterProvider;
    private final InterfaceC83974a<TripPlanningHotelSearchCardFactory> searchCardFactoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripPlanningFoldersTracking> tripPlanningTrackingProvider;

    public TripPlanningPropertyUnintendedUseCase_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<PropertySearchRepo> interfaceC83974a2, InterfaceC83974a<TripPlanningHotelSearchCardFactory> interfaceC83974a3, InterfaceC83974a<GuestRatingFormatter> interfaceC83974a4, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a5, InterfaceC83974a<AbstractC80857y> interfaceC83974a6) {
        this.stringSourceProvider = interfaceC83974a;
        this.propertySearchRepoProvider = interfaceC83974a2;
        this.searchCardFactoryProvider = interfaceC83974a3;
        this.ratingFormatterProvider = interfaceC83974a4;
        this.tripPlanningTrackingProvider = interfaceC83974a5;
        this.mainThreadProvider = interfaceC83974a6;
    }

    public static TripPlanningPropertyUnintendedUseCase_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<PropertySearchRepo> interfaceC83974a2, InterfaceC83974a<TripPlanningHotelSearchCardFactory> interfaceC83974a3, InterfaceC83974a<GuestRatingFormatter> interfaceC83974a4, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a5, InterfaceC83974a<AbstractC80857y> interfaceC83974a6) {
        return new TripPlanningPropertyUnintendedUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static TripPlanningPropertyUnintendedUseCase newInstance(StringSource stringSource, PropertySearchRepo propertySearchRepo, TripPlanningHotelSearchCardFactory tripPlanningHotelSearchCardFactory, GuestRatingFormatter guestRatingFormatter, TripPlanningFoldersTracking tripPlanningFoldersTracking, AbstractC80857y abstractC80857y) {
        return new TripPlanningPropertyUnintendedUseCase(stringSource, propertySearchRepo, tripPlanningHotelSearchCardFactory, guestRatingFormatter, tripPlanningFoldersTracking, abstractC80857y);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningPropertyUnintendedUseCase get() {
        return newInstance(this.stringSourceProvider.get(), this.propertySearchRepoProvider.get(), this.searchCardFactoryProvider.get(), this.ratingFormatterProvider.get(), this.tripPlanningTrackingProvider.get(), this.mainThreadProvider.get());
    }
}
