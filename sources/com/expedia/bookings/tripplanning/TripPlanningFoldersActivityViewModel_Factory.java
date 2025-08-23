package com.expedia.bookings.tripplanning;

import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.launch.pullrefresh.PullRefreshMessageViewModel;
import com.expedia.bookings.navigation.FlightLauncher;
import com.expedia.bookings.tripplanning.car.TripPlanningCarSectionUseCase;
import com.expedia.bookings.tripplanning.crosssell.TripPlanningHotelXSellViewModel;
import com.expedia.bookings.tripplanning.directword.TripPlanningDirectWordDataItemFactory;
import com.expedia.bookings.tripplanning.domain.CouponBannerUseCase;
import com.expedia.bookings.tripplanning.domain.RecentSearchesUseCase;
import com.expedia.bookings.tripplanning.domain.TravelGuideUseCase;
import com.expedia.bookings.tripplanning.domain.TripPlanningItemsUseCase;
import com.expedia.bookings.tripplanning.domain.TripPlanningLXSectionUseCase;
import com.expedia.bookings.tripplanning.domain.TripPlanningPropertyUnintendedUseCase;
import com.expedia.bookings.tripplanning.flight.TripPlanningFlightSectionUseCase;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningFoldersActivityViewModel_Factory implements InterfaceC86007c<TripPlanningFoldersActivityViewModel> {
    private final InterfaceC83974a<TripPlanningCarSectionUseCase> carSectionUseCaseProvider;
    private final InterfaceC83974a<CouponBannerUseCase> couponBannerUseCaseProvider;
    private final InterfaceC83974a<FlightLauncher> flightLauncherProvider;
    private final InterfaceC83974a<TripPlanningFlightSectionUseCase> flightSectionUseCaseProvider;
    private final InterfaceC83974a<HotelLauncher> hotelLauncherProvider;
    private final InterfaceC83974a<TripPlanningLXSectionUseCase> lxSectionUseCaseProvider;
    private final InterfaceC83974a<TripPlanningPropertyUnintendedUseCase> propertyUnintendedUseCaseProvider;
    private final InterfaceC83974a<PullRefreshMessageViewModel> pullRefreshMessageViewModelProvider;
    private final InterfaceC83974a<RecentSearchesUseCase> recentSearchesUseCaseProvider;
    private final InterfaceC83974a<TravelGuideUseCase> travelGuideUseCaseProvider;
    private final InterfaceC83974a<TripPlanningDirectWordDataItemFactory> tripPlanningDirectWordDataItemFactoryProvider;
    private final InterfaceC83974a<TripPlanningFoldersTracking> tripPlanningFoldersTrackingProvider;
    private final InterfaceC83974a<TripPlanningHotelXSellViewModel> tripPlanningHotelXSellViewModelProvider;
    private final InterfaceC83974a<TripPlanningItemsUseCase> tripPlanningItemsUseCaseProvider;

    public TripPlanningFoldersActivityViewModel_Factory(InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a, InterfaceC83974a<CouponBannerUseCase> interfaceC83974a2, InterfaceC83974a<TripPlanningLXSectionUseCase> interfaceC83974a3, InterfaceC83974a<RecentSearchesUseCase> interfaceC83974a4, InterfaceC83974a<TravelGuideUseCase> interfaceC83974a5, InterfaceC83974a<TripPlanningItemsUseCase> interfaceC83974a6, InterfaceC83974a<TripPlanningPropertyUnintendedUseCase> interfaceC83974a7, InterfaceC83974a<TripPlanningCarSectionUseCase> interfaceC83974a8, InterfaceC83974a<TripPlanningFlightSectionUseCase> interfaceC83974a9, InterfaceC83974a<PullRefreshMessageViewModel> interfaceC83974a10, InterfaceC83974a<TripPlanningHotelXSellViewModel> interfaceC83974a11, InterfaceC83974a<TripPlanningDirectWordDataItemFactory> interfaceC83974a12, InterfaceC83974a<HotelLauncher> interfaceC83974a13, InterfaceC83974a<FlightLauncher> interfaceC83974a14) {
        this.tripPlanningFoldersTrackingProvider = interfaceC83974a;
        this.couponBannerUseCaseProvider = interfaceC83974a2;
        this.lxSectionUseCaseProvider = interfaceC83974a3;
        this.recentSearchesUseCaseProvider = interfaceC83974a4;
        this.travelGuideUseCaseProvider = interfaceC83974a5;
        this.tripPlanningItemsUseCaseProvider = interfaceC83974a6;
        this.propertyUnintendedUseCaseProvider = interfaceC83974a7;
        this.carSectionUseCaseProvider = interfaceC83974a8;
        this.flightSectionUseCaseProvider = interfaceC83974a9;
        this.pullRefreshMessageViewModelProvider = interfaceC83974a10;
        this.tripPlanningHotelXSellViewModelProvider = interfaceC83974a11;
        this.tripPlanningDirectWordDataItemFactoryProvider = interfaceC83974a12;
        this.hotelLauncherProvider = interfaceC83974a13;
        this.flightLauncherProvider = interfaceC83974a14;
    }

    public static TripPlanningFoldersActivityViewModel_Factory create(InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a, InterfaceC83974a<CouponBannerUseCase> interfaceC83974a2, InterfaceC83974a<TripPlanningLXSectionUseCase> interfaceC83974a3, InterfaceC83974a<RecentSearchesUseCase> interfaceC83974a4, InterfaceC83974a<TravelGuideUseCase> interfaceC83974a5, InterfaceC83974a<TripPlanningItemsUseCase> interfaceC83974a6, InterfaceC83974a<TripPlanningPropertyUnintendedUseCase> interfaceC83974a7, InterfaceC83974a<TripPlanningCarSectionUseCase> interfaceC83974a8, InterfaceC83974a<TripPlanningFlightSectionUseCase> interfaceC83974a9, InterfaceC83974a<PullRefreshMessageViewModel> interfaceC83974a10, InterfaceC83974a<TripPlanningHotelXSellViewModel> interfaceC83974a11, InterfaceC83974a<TripPlanningDirectWordDataItemFactory> interfaceC83974a12, InterfaceC83974a<HotelLauncher> interfaceC83974a13, InterfaceC83974a<FlightLauncher> interfaceC83974a14) {
        return new TripPlanningFoldersActivityViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14);
    }

    public static TripPlanningFoldersActivityViewModel newInstance(TripPlanningFoldersTracking tripPlanningFoldersTracking, CouponBannerUseCase couponBannerUseCase, TripPlanningLXSectionUseCase tripPlanningLXSectionUseCase, RecentSearchesUseCase recentSearchesUseCase, TravelGuideUseCase travelGuideUseCase, TripPlanningItemsUseCase tripPlanningItemsUseCase, TripPlanningPropertyUnintendedUseCase tripPlanningPropertyUnintendedUseCase, TripPlanningCarSectionUseCase tripPlanningCarSectionUseCase, TripPlanningFlightSectionUseCase tripPlanningFlightSectionUseCase, PullRefreshMessageViewModel pullRefreshMessageViewModel, TripPlanningHotelXSellViewModel tripPlanningHotelXSellViewModel, TripPlanningDirectWordDataItemFactory tripPlanningDirectWordDataItemFactory, HotelLauncher hotelLauncher, FlightLauncher flightLauncher) {
        return new TripPlanningFoldersActivityViewModel(tripPlanningFoldersTracking, couponBannerUseCase, tripPlanningLXSectionUseCase, recentSearchesUseCase, travelGuideUseCase, tripPlanningItemsUseCase, tripPlanningPropertyUnintendedUseCase, tripPlanningCarSectionUseCase, tripPlanningFlightSectionUseCase, pullRefreshMessageViewModel, tripPlanningHotelXSellViewModel, tripPlanningDirectWordDataItemFactory, hotelLauncher, flightLauncher);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningFoldersActivityViewModel get() {
        return newInstance(this.tripPlanningFoldersTrackingProvider.get(), this.couponBannerUseCaseProvider.get(), this.lxSectionUseCaseProvider.get(), this.recentSearchesUseCaseProvider.get(), this.travelGuideUseCaseProvider.get(), this.tripPlanningItemsUseCaseProvider.get(), this.propertyUnintendedUseCaseProvider.get(), this.carSectionUseCaseProvider.get(), this.flightSectionUseCaseProvider.get(), this.pullRefreshMessageViewModelProvider.get(), this.tripPlanningHotelXSellViewModelProvider.get(), this.tripPlanningDirectWordDataItemFactoryProvider.get(), this.hotelLauncherProvider.get(), this.flightLauncherProvider.get());
    }
}
