package com.expedia.trips.template;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.androidcommon.utils.DeviceInfoProvider;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.common.navigation.TripsNavigator;
import com.expedia.trips.duetSurvey.TripsQualtricsSurveyImpl;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class TripsTemplateViewFragment_MembersInjector implements InterfaceC53110b<TripsTemplateViewFragment> {
    private final InterfaceC83974a<DeviceInfoProvider> deviceInfoProvider;
    private final InterfaceC83974a<LocationProvider> locationProvider;
    private final InterfaceC83974a<TripsRouter> routerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<TripsNavigator> tripsNavigatorProvider;
    private final InterfaceC83974a<TripsQualtricsSurveyImpl> tripsQualtricsSurveyImplProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public TripsTemplateViewFragment_MembersInjector(InterfaceC83974a<TripsRouter> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<LocationProvider> interfaceC83974a3, InterfaceC83974a<DeviceInfoProvider> interfaceC83974a4, InterfaceC83974a<TripsQualtricsSurveyImpl> interfaceC83974a5, InterfaceC83974a<TripsNavigator> interfaceC83974a6, InterfaceC83974a<C4095g1.c> interfaceC83974a7) {
        this.routerProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
        this.locationProvider = interfaceC83974a3;
        this.deviceInfoProvider = interfaceC83974a4;
        this.tripsQualtricsSurveyImplProvider = interfaceC83974a5;
        this.tripsNavigatorProvider = interfaceC83974a6;
        this.viewModelFactoryProvider = interfaceC83974a7;
    }

    public static InterfaceC53110b<TripsTemplateViewFragment> create(InterfaceC83974a<TripsRouter> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<LocationProvider> interfaceC83974a3, InterfaceC83974a<DeviceInfoProvider> interfaceC83974a4, InterfaceC83974a<TripsQualtricsSurveyImpl> interfaceC83974a5, InterfaceC83974a<TripsNavigator> interfaceC83974a6, InterfaceC83974a<C4095g1.c> interfaceC83974a7) {
        return new TripsTemplateViewFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static void injectDeviceInfoProvider(TripsTemplateViewFragment tripsTemplateViewFragment, DeviceInfoProvider deviceInfoProvider) {
        tripsTemplateViewFragment.deviceInfoProvider = deviceInfoProvider;
    }

    public static void injectLocationProvider(TripsTemplateViewFragment tripsTemplateViewFragment, LocationProvider locationProvider) {
        tripsTemplateViewFragment.locationProvider = locationProvider;
    }

    public static void injectRouter(TripsTemplateViewFragment tripsTemplateViewFragment, TripsRouter tripsRouter) {
        tripsTemplateViewFragment.router = tripsRouter;
    }

    public static void injectTnlEvaluator(TripsTemplateViewFragment tripsTemplateViewFragment, TnLEvaluator tnLEvaluator) {
        tripsTemplateViewFragment.tnlEvaluator = tnLEvaluator;
    }

    public static void injectTripsNavigator(TripsTemplateViewFragment tripsTemplateViewFragment, TripsNavigator tripsNavigator) {
        tripsTemplateViewFragment.tripsNavigator = tripsNavigator;
    }

    public static void injectTripsQualtricsSurveyImpl(TripsTemplateViewFragment tripsTemplateViewFragment, TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl) {
        tripsTemplateViewFragment.tripsQualtricsSurveyImpl = tripsQualtricsSurveyImpl;
    }

    public static void injectViewModelFactory(TripsTemplateViewFragment tripsTemplateViewFragment, C4095g1.c cVar) {
        tripsTemplateViewFragment.viewModelFactory = cVar;
    }

    public void injectMembers(TripsTemplateViewFragment tripsTemplateViewFragment) {
        injectRouter(tripsTemplateViewFragment, this.routerProvider.get());
        injectTnlEvaluator(tripsTemplateViewFragment, this.tnlEvaluatorProvider.get());
        injectLocationProvider(tripsTemplateViewFragment, this.locationProvider.get());
        injectDeviceInfoProvider(tripsTemplateViewFragment, this.deviceInfoProvider.get());
        injectTripsQualtricsSurveyImpl(tripsTemplateViewFragment, this.tripsQualtricsSurveyImplProvider.get());
        injectTripsNavigator(tripsTemplateViewFragment, this.tripsNavigatorProvider.get());
        injectViewModelFactory(tripsTemplateViewFragment, this.viewModelFactoryProvider.get());
    }
}
