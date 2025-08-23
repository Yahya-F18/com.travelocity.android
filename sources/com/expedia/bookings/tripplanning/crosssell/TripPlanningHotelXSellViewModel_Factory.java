package com.expedia.bookings.tripplanning.crosssell;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.packages.deeplink.PackageDeepLinkIntentBuilder;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.navigation.PackageNavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripPlanningHotelXSellViewModel_Factory implements InterfaceC86007c<TripPlanningHotelXSellViewModel> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<PackageDeepLinkIntentBuilder> packageDeepLinkIntentBuilderProvider;
    private final InterfaceC83974a<PackageNavUtilsWrapper> packageNavUtilsWrapperProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TripPlanningHotelXSellTracking> tripPlanningHotelXSellTrackingProvider;

    public TripPlanningHotelXSellViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<PackageDeepLinkIntentBuilder> interfaceC83974a4, InterfaceC83974a<PackageNavUtilsWrapper> interfaceC83974a5, InterfaceC83974a<TripPlanningHotelXSellTracking> interfaceC83974a6) {
        this.stringSourceProvider = interfaceC83974a;
        this.abTestEvaluatorProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.packageDeepLinkIntentBuilderProvider = interfaceC83974a4;
        this.packageNavUtilsWrapperProvider = interfaceC83974a5;
        this.tripPlanningHotelXSellTrackingProvider = interfaceC83974a6;
    }

    public static TripPlanningHotelXSellViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<PackageDeepLinkIntentBuilder> interfaceC83974a4, InterfaceC83974a<PackageNavUtilsWrapper> interfaceC83974a5, InterfaceC83974a<TripPlanningHotelXSellTracking> interfaceC83974a6) {
        return new TripPlanningHotelXSellViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static TripPlanningHotelXSellViewModel newInstance(StringSource stringSource, ABTestEvaluator aBTestEvaluator, PointOfSaleSource pointOfSaleSource, PackageDeepLinkIntentBuilder packageDeepLinkIntentBuilder, PackageNavUtilsWrapper packageNavUtilsWrapper, TripPlanningHotelXSellTracking tripPlanningHotelXSellTracking) {
        return new TripPlanningHotelXSellViewModel(stringSource, aBTestEvaluator, pointOfSaleSource, packageDeepLinkIntentBuilder, packageNavUtilsWrapper, tripPlanningHotelXSellTracking);
    }

    @Override // xt3.InterfaceC83974a
    public TripPlanningHotelXSellViewModel get() {
        return newInstance(this.stringSourceProvider.get(), this.abTestEvaluatorProvider.get(), this.pointOfSaleSourceProvider.get(), this.packageDeepLinkIntentBuilderProvider.get(), this.packageNavUtilsWrapperProvider.get(), this.tripPlanningHotelXSellTrackingProvider.get());
    }
}
