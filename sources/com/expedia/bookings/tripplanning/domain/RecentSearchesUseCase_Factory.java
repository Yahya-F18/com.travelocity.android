package com.expedia.bookings.tripplanning.domain;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.repo.SearchHistoryRepo;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.car.TripPlanningCarSectionUseCase;
import com.expedia.bookings.tripplanning.flight.TripPlanningFlightSectionUseCase;
import com.expedia.bookings.tripplanning.hotel.TripPlanningHotelSearchCardFactory;
import com.expedia.bookings.tripplanning.p089lx.TripPlanningLxSearchCardFactory;
import com.expedia.bookings.utils.GuestRatingFormatter;
import com.expedia.p125lx.common.LXNavigator;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class RecentSearchesUseCase_Factory implements InterfaceC86007c<RecentSearchesUseCase> {
    private final InterfaceC83974a<TripPlanningCarSectionUseCase> carSectionUseCaseProvider;
    private final InterfaceC83974a<TripPlanningFlightSectionUseCase> flightSectionUseCaseProvider;
    private final InterfaceC83974a<TripPlanningHotelSearchCardFactory> hotelSearchCardFactoryProvider;
    private final InterfaceC83974a<LXNavigator> lxNavigatorProvider;
    private final InterfaceC83974a<TripPlanningLxSearchCardFactory> lxSearchCardFactoryProvider;
    private final InterfaceC83974a<AbstractC80857y> mainThreadProvider;
    private final InterfaceC83974a<GuestRatingFormatter> ratingFormatterProvider;
    private final InterfaceC83974a<SearchHistoryRepo> searchHistoryRepoProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripPlanningFoldersTracking> tripPlanningFoldersTrackingProvider;

    public RecentSearchesUseCase_Factory(InterfaceC83974a<SearchHistoryRepo> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<GuestRatingFormatter> interfaceC83974a3, InterfaceC83974a<LXNavigator> interfaceC83974a4, InterfaceC83974a<TripPlanningLxSearchCardFactory> interfaceC83974a5, InterfaceC83974a<TripPlanningHotelSearchCardFactory> interfaceC83974a6, InterfaceC83974a<TripPlanningCarSectionUseCase> interfaceC83974a7, InterfaceC83974a<TripPlanningFlightSectionUseCase> interfaceC83974a8, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a9, InterfaceC83974a<AbstractC80857y> interfaceC83974a10) {
        this.searchHistoryRepoProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.ratingFormatterProvider = interfaceC83974a3;
        this.lxNavigatorProvider = interfaceC83974a4;
        this.lxSearchCardFactoryProvider = interfaceC83974a5;
        this.hotelSearchCardFactoryProvider = interfaceC83974a6;
        this.carSectionUseCaseProvider = interfaceC83974a7;
        this.flightSectionUseCaseProvider = interfaceC83974a8;
        this.tripPlanningFoldersTrackingProvider = interfaceC83974a9;
        this.mainThreadProvider = interfaceC83974a10;
    }

    public static RecentSearchesUseCase_Factory create(InterfaceC83974a<SearchHistoryRepo> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<GuestRatingFormatter> interfaceC83974a3, InterfaceC83974a<LXNavigator> interfaceC83974a4, InterfaceC83974a<TripPlanningLxSearchCardFactory> interfaceC83974a5, InterfaceC83974a<TripPlanningHotelSearchCardFactory> interfaceC83974a6, InterfaceC83974a<TripPlanningCarSectionUseCase> interfaceC83974a7, InterfaceC83974a<TripPlanningFlightSectionUseCase> interfaceC83974a8, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a9, InterfaceC83974a<AbstractC80857y> interfaceC83974a10) {
        return new RecentSearchesUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static RecentSearchesUseCase newInstance(SearchHistoryRepo searchHistoryRepo, StringSource stringSource, GuestRatingFormatter guestRatingFormatter, LXNavigator lXNavigator, TripPlanningLxSearchCardFactory tripPlanningLxSearchCardFactory, TripPlanningHotelSearchCardFactory tripPlanningHotelSearchCardFactory, TripPlanningCarSectionUseCase tripPlanningCarSectionUseCase, TripPlanningFlightSectionUseCase tripPlanningFlightSectionUseCase, TripPlanningFoldersTracking tripPlanningFoldersTracking, AbstractC80857y abstractC80857y) {
        return new RecentSearchesUseCase(searchHistoryRepo, stringSource, guestRatingFormatter, lXNavigator, tripPlanningLxSearchCardFactory, tripPlanningHotelSearchCardFactory, tripPlanningCarSectionUseCase, tripPlanningFlightSectionUseCase, tripPlanningFoldersTracking, abstractC80857y);
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchesUseCase get() {
        return newInstance(this.searchHistoryRepoProvider.get(), this.stringSourceProvider.get(), this.ratingFormatterProvider.get(), this.lxNavigatorProvider.get(), this.lxSearchCardFactoryProvider.get(), this.hotelSearchCardFactoryProvider.get(), this.carSectionUseCaseProvider.get(), this.flightSectionUseCaseProvider.get(), this.tripPlanningFoldersTrackingProvider.get(), this.mainThreadProvider.get());
    }
}
