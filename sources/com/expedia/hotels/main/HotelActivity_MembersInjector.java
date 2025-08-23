package com.expedia.hotels.main;

import com.expedia.bookings.androidcommon.trips.TripPlanningFeatureHandler;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.dagger.HotelViewInjector;
import com.expedia.search.utils.SearchFormHelper;
import mr3.InterfaceC53110b;
import nk0.C55360g;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class HotelActivity_MembersInjector implements InterfaceC53110b<HotelActivity> {
    private final InterfaceC83974a<HotelActivityViewModel> p0Provider;
    private final InterfaceC83974a<HotelViewInjector> p0Provider2;
    private final InterfaceC83974a<TripsNavUtils> p0Provider3;
    private final InterfaceC83974a<SnackbarProvider> p0Provider4;
    private final InterfaceC83974a<ABTestEvaluator> p0Provider5;
    private final InterfaceC83974a<TripPlanningFeatureHandler> p0Provider6;
    private final InterfaceC83974a<SearchFormHelper> p0Provider7;
    private final InterfaceC83974a<TnLEvaluator> p0Provider8;
    private final InterfaceC83974a<C55360g> p0Provider9;

    public HotelActivity_MembersInjector(InterfaceC83974a<HotelActivityViewModel> interfaceC83974a, InterfaceC83974a<HotelViewInjector> interfaceC83974a2, InterfaceC83974a<TripsNavUtils> interfaceC83974a3, InterfaceC83974a<SnackbarProvider> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5, InterfaceC83974a<TripPlanningFeatureHandler> interfaceC83974a6, InterfaceC83974a<SearchFormHelper> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<C55360g> interfaceC83974a9) {
        this.p0Provider = interfaceC83974a;
        this.p0Provider2 = interfaceC83974a2;
        this.p0Provider3 = interfaceC83974a3;
        this.p0Provider4 = interfaceC83974a4;
        this.p0Provider5 = interfaceC83974a5;
        this.p0Provider6 = interfaceC83974a6;
        this.p0Provider7 = interfaceC83974a7;
        this.p0Provider8 = interfaceC83974a8;
        this.p0Provider9 = interfaceC83974a9;
    }

    public static InterfaceC53110b<HotelActivity> create(InterfaceC83974a<HotelActivityViewModel> interfaceC83974a, InterfaceC83974a<HotelViewInjector> interfaceC83974a2, InterfaceC83974a<TripsNavUtils> interfaceC83974a3, InterfaceC83974a<SnackbarProvider> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5, InterfaceC83974a<TripPlanningFeatureHandler> interfaceC83974a6, InterfaceC83974a<SearchFormHelper> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<C55360g> interfaceC83974a9) {
        return new HotelActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static void injectSetAbTestEvaluator(HotelActivity hotelActivity, ABTestEvaluator aBTestEvaluator) {
        hotelActivity.setAbTestEvaluator(aBTestEvaluator);
    }

    public static void injectSetHotelViewInjector(HotelActivity hotelActivity, HotelViewInjector hotelViewInjector) {
        hotelActivity.setHotelViewInjector(hotelViewInjector);
    }

    public static void injectSetPrefetchCheckoutTemplateUseCase(HotelActivity hotelActivity, C55360g c55360g) {
        hotelActivity.setPrefetchCheckoutTemplateUseCase(c55360g);
    }

    public static void injectSetSearchFormHelper(HotelActivity hotelActivity, SearchFormHelper searchFormHelper) {
        hotelActivity.setSearchFormHelper(searchFormHelper);
    }

    public static void injectSetSnackbarProvider(HotelActivity hotelActivity, SnackbarProvider snackbarProvider) {
        hotelActivity.setSnackbarProvider(snackbarProvider);
    }

    public static void injectSetTnlEvaluator(HotelActivity hotelActivity, TnLEvaluator tnLEvaluator) {
        hotelActivity.setTnlEvaluator(tnLEvaluator);
    }

    public static void injectSetTripPlanningDrawerHandler(HotelActivity hotelActivity, TripPlanningFeatureHandler tripPlanningFeatureHandler) {
        hotelActivity.setTripPlanningDrawerHandler(tripPlanningFeatureHandler);
    }

    public static void injectSetTripsNavUtils(HotelActivity hotelActivity, TripsNavUtils tripsNavUtils) {
        hotelActivity.setTripsNavUtils(tripsNavUtils);
    }

    public static void injectSetViewModel(HotelActivity hotelActivity, HotelActivityViewModel hotelActivityViewModel) {
        hotelActivity.setViewModel(hotelActivityViewModel);
    }

    public void injectMembers(HotelActivity hotelActivity) {
        injectSetViewModel(hotelActivity, this.p0Provider.get());
        injectSetHotelViewInjector(hotelActivity, this.p0Provider2.get());
        injectSetTripsNavUtils(hotelActivity, this.p0Provider3.get());
        injectSetSnackbarProvider(hotelActivity, this.p0Provider4.get());
        injectSetAbTestEvaluator(hotelActivity, this.p0Provider5.get());
        injectSetTripPlanningDrawerHandler(hotelActivity, this.p0Provider6.get());
        injectSetSearchFormHelper(hotelActivity, this.p0Provider7.get());
        injectSetTnlEvaluator(hotelActivity, this.p0Provider8.get());
        injectSetPrefetchCheckoutTemplateUseCase(hotelActivity, this.p0Provider9.get());
    }
}
