package com.expedia.trips.legacy;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.util.ScreenDimensionSource;
import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.sdui.factory.EGComponentsRecyclerViewAdapterFactory;
import com.expedia.bookings.sdui.qualtrics.SurveyAdapterProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53110b;
import tz2.AbstractC74583o;
import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class LegacyTripsTIDFragment_MembersInjector implements InterfaceC53110b<LegacyTripsTIDFragment> {
    private final InterfaceC83974a<InterfaceC77835d> egSignalProvider;
    private final InterfaceC83974a<AbstractC74583o> experimentProvider;
    private final InterfaceC83974a<NetworkUtil> networkUtilProvider;
    private final InterfaceC83974a<EGComponentsRecyclerViewAdapterFactory> recyclerViewAdapterFactoryProvider;
    private final InterfaceC83974a<ScreenDimensionSource> screenDimensionSourceProvider;
    private final InterfaceC83974a<IShareUtils> shareUtilProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SurveyAdapterProvider> surveyAdapterProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public LegacyTripsTIDFragment_MembersInjector(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3, InterfaceC83974a<InterfaceC77835d> interfaceC83974a4, InterfaceC83974a<AbstractC74583o> interfaceC83974a5, InterfaceC83974a<SurveyAdapterProvider> interfaceC83974a6, InterfaceC83974a<NetworkUtil> interfaceC83974a7, InterfaceC83974a<IShareUtils> interfaceC83974a8, InterfaceC83974a<EGComponentsRecyclerViewAdapterFactory> interfaceC83974a9, InterfaceC83974a<StringSource> interfaceC83974a10, InterfaceC83974a<ScreenDimensionSource> interfaceC83974a11) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
        this.viewModelFactoryProvider = interfaceC83974a3;
        this.egSignalProvider = interfaceC83974a4;
        this.experimentProvider = interfaceC83974a5;
        this.surveyAdapterProvider = interfaceC83974a6;
        this.networkUtilProvider = interfaceC83974a7;
        this.shareUtilProvider = interfaceC83974a8;
        this.recyclerViewAdapterFactoryProvider = interfaceC83974a9;
        this.stringSourceProvider = interfaceC83974a10;
        this.screenDimensionSourceProvider = interfaceC83974a11;
    }

    public static InterfaceC53110b<LegacyTripsTIDFragment> create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3, InterfaceC83974a<InterfaceC77835d> interfaceC83974a4, InterfaceC83974a<AbstractC74583o> interfaceC83974a5, InterfaceC83974a<SurveyAdapterProvider> interfaceC83974a6, InterfaceC83974a<NetworkUtil> interfaceC83974a7, InterfaceC83974a<IShareUtils> interfaceC83974a8, InterfaceC83974a<EGComponentsRecyclerViewAdapterFactory> interfaceC83974a9, InterfaceC83974a<StringSource> interfaceC83974a10, InterfaceC83974a<ScreenDimensionSource> interfaceC83974a11) {
        return new LegacyTripsTIDFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static void injectRecyclerViewAdapterFactory(LegacyTripsTIDFragment legacyTripsTIDFragment, EGComponentsRecyclerViewAdapterFactory eGComponentsRecyclerViewAdapterFactory) {
        legacyTripsTIDFragment.recyclerViewAdapterFactory = eGComponentsRecyclerViewAdapterFactory;
    }

    public static void injectScreenDimensionSource(LegacyTripsTIDFragment legacyTripsTIDFragment, ScreenDimensionSource screenDimensionSource) {
        legacyTripsTIDFragment.screenDimensionSource = screenDimensionSource;
    }

    public static void injectStringSource(LegacyTripsTIDFragment legacyTripsTIDFragment, StringSource stringSource) {
        legacyTripsTIDFragment.stringSource = stringSource;
    }

    public void injectMembers(LegacyTripsTIDFragment legacyTripsTIDFragment) {
        AbstractLegacyTripsFragment_MembersInjector.injectTnLEvaluator(legacyTripsTIDFragment, this.tnLEvaluatorProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectUserState(legacyTripsTIDFragment, this.userStateProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectViewModelFactory(legacyTripsTIDFragment, this.viewModelFactoryProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectEgSignalProvider(legacyTripsTIDFragment, this.egSignalProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectExperimentProvider(legacyTripsTIDFragment, this.experimentProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectSurveyAdapterProvider(legacyTripsTIDFragment, this.surveyAdapterProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectNetworkUtil(legacyTripsTIDFragment, this.networkUtilProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectShareUtil(legacyTripsTIDFragment, this.shareUtilProvider.get());
        injectRecyclerViewAdapterFactory(legacyTripsTIDFragment, this.recyclerViewAdapterFactoryProvider.get());
        injectStringSource(legacyTripsTIDFragment, this.stringSourceProvider.get());
        injectScreenDimensionSource(legacyTripsTIDFragment, this.screenDimensionSourceProvider.get());
    }
}
