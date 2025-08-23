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
public final class LegacyTripsFragment_MembersInjector implements InterfaceC53110b<LegacyTripsFragment> {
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

    public LegacyTripsFragment_MembersInjector(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3, InterfaceC83974a<InterfaceC77835d> interfaceC83974a4, InterfaceC83974a<AbstractC74583o> interfaceC83974a5, InterfaceC83974a<SurveyAdapterProvider> interfaceC83974a6, InterfaceC83974a<NetworkUtil> interfaceC83974a7, InterfaceC83974a<IShareUtils> interfaceC83974a8, InterfaceC83974a<EGComponentsRecyclerViewAdapterFactory> interfaceC83974a9, InterfaceC83974a<StringSource> interfaceC83974a10, InterfaceC83974a<ScreenDimensionSource> interfaceC83974a11) {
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

    public static InterfaceC53110b<LegacyTripsFragment> create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3, InterfaceC83974a<InterfaceC77835d> interfaceC83974a4, InterfaceC83974a<AbstractC74583o> interfaceC83974a5, InterfaceC83974a<SurveyAdapterProvider> interfaceC83974a6, InterfaceC83974a<NetworkUtil> interfaceC83974a7, InterfaceC83974a<IShareUtils> interfaceC83974a8, InterfaceC83974a<EGComponentsRecyclerViewAdapterFactory> interfaceC83974a9, InterfaceC83974a<StringSource> interfaceC83974a10, InterfaceC83974a<ScreenDimensionSource> interfaceC83974a11) {
        return new LegacyTripsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static void injectRecyclerViewAdapterFactory(LegacyTripsFragment legacyTripsFragment, EGComponentsRecyclerViewAdapterFactory eGComponentsRecyclerViewAdapterFactory) {
        legacyTripsFragment.recyclerViewAdapterFactory = eGComponentsRecyclerViewAdapterFactory;
    }

    public static void injectScreenDimensionSource(LegacyTripsFragment legacyTripsFragment, ScreenDimensionSource screenDimensionSource) {
        legacyTripsFragment.screenDimensionSource = screenDimensionSource;
    }

    public static void injectStringSource(LegacyTripsFragment legacyTripsFragment, StringSource stringSource) {
        legacyTripsFragment.stringSource = stringSource;
    }

    public void injectMembers(LegacyTripsFragment legacyTripsFragment) {
        AbstractLegacyTripsFragment_MembersInjector.injectTnLEvaluator(legacyTripsFragment, this.tnLEvaluatorProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectUserState(legacyTripsFragment, this.userStateProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectViewModelFactory(legacyTripsFragment, this.viewModelFactoryProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectEgSignalProvider(legacyTripsFragment, this.egSignalProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectExperimentProvider(legacyTripsFragment, this.experimentProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectSurveyAdapterProvider(legacyTripsFragment, this.surveyAdapterProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectNetworkUtil(legacyTripsFragment, this.networkUtilProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectShareUtil(legacyTripsFragment, this.shareUtilProvider.get());
        injectRecyclerViewAdapterFactory(legacyTripsFragment, this.recyclerViewAdapterFactoryProvider.get());
        injectStringSource(legacyTripsFragment, this.stringSourceProvider.get());
        injectScreenDimensionSource(legacyTripsFragment, this.screenDimensionSourceProvider.get());
    }
}
