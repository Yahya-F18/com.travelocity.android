package com.expedia.bookings.tripplanning.domain;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.repo.LXRepo;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expedia.bookings.tripplanning.p089lx.TripPlanningLxSearchCardFactory;
import com.expedia.bookings.utils.GuestRatingFormatter;
import com.expedia.p125lx.common.LXNavigator;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningLXSectionUseCase_Factory implements InterfaceC86007c<TripPlanningLXSectionUseCase> {
    private final InterfaceC83974a<GuestRatingFormatter> guestRatingFormatterProvider;
    private final InterfaceC83974a<LXNavigator> lxNavigatorProvider;
    private final InterfaceC83974a<LXRepo> lxRepoProvider;
    private final InterfaceC83974a<AbstractC80857y> mainThreadProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<TripPlanningLxSearchCardFactory> searchCardFactoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripPlanningFoldersTracking> tripPlanningTrackingProvider;

    public TripPlanningLXSectionUseCase_Factory(InterfaceC83974a<LXRepo> interfaceC83974a, InterfaceC83974a<LXNavigator> interfaceC83974a2, InterfaceC83974a<GuestRatingFormatter> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<TripPlanningLxSearchCardFactory> interfaceC83974a6, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a7, InterfaceC83974a<AbstractC80857y> interfaceC83974a8) {
        this.lxRepoProvider = interfaceC83974a;
        this.lxNavigatorProvider = interfaceC83974a2;
        this.guestRatingFormatterProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.pointOfSaleSourceProvider = interfaceC83974a5;
        this.searchCardFactoryProvider = interfaceC83974a6;
        this.tripPlanningTrackingProvider = interfaceC83974a7;
        this.mainThreadProvider = interfaceC83974a8;
    }

    public static TripPlanningLXSectionUseCase_Factory create(InterfaceC83974a<LXRepo> interfaceC83974a, InterfaceC83974a<LXNavigator> interfaceC83974a2, InterfaceC83974a<GuestRatingFormatter> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<PointOfSaleSource> interfaceC83974a5, InterfaceC83974a<TripPlanningLxSearchCardFactory> interfaceC83974a6, InterfaceC83974a<TripPlanningFoldersTracking> interfaceC83974a7, InterfaceC83974a<AbstractC80857y> interfaceC83974a8) {
        return new TripPlanningLXSectionUseCase_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static TripPlanningLXSectionUseCase newInstance(LXRepo lXRepo, LXNavigator lXNavigator, GuestRatingFormatter guestRatingFormatter, StringSource stringSource, PointOfSaleSource pointOfSaleSource, TripPlanningLxSearchCardFactory tripPlanningLxSearchCardFactory, TripPlanningFoldersTracking tripPlanningFoldersTracking, AbstractC80857y abstractC80857y) {
        return new TripPlanningLXSectionUseCase(lXRepo, lXNavigator, guestRatingFormatter, stringSource, pointOfSaleSource, tripPlanningLxSearchCardFactory, tripPlanningFoldersTracking, abstractC80857y);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningLXSectionUseCase get() {
        return newInstance(this.lxRepoProvider.get(), this.lxNavigatorProvider.get(), this.guestRatingFormatterProvider.get(), this.stringSourceProvider.get(), this.pointOfSaleSourceProvider.get(), this.searchCardFactoryProvider.get(), this.tripPlanningTrackingProvider.get(), this.mainThreadProvider.get());
    }
}
