package com.expedia.trips.legacy;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.sdui.qualtrics.SurveyAdapterProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53110b;
import tz2.AbstractC74583o;
import vj0.InterfaceC77835d;
import x43.InterfaceC81566e;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class LegacyTripsNavBarFragment_MembersInjector implements InterfaceC53110b<LegacyTripsNavBarFragment> {
    private final InterfaceC83974a<InterfaceC77835d> egSignalProvider;
    private final InterfaceC83974a<AbstractC74583o> experimentProvider;
    private final InterfaceC83974a<NetworkUtil> networkUtilProvider;
    private final InterfaceC83974a<IShareUtils> shareUtilProvider;
    private final InterfaceC83974a<SurveyAdapterProvider> surveyAdapterProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<InterfaceC81566e> toolbarRendererProvider;
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public LegacyTripsNavBarFragment_MembersInjector(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3, InterfaceC83974a<InterfaceC77835d> interfaceC83974a4, InterfaceC83974a<AbstractC74583o> interfaceC83974a5, InterfaceC83974a<SurveyAdapterProvider> interfaceC83974a6, InterfaceC83974a<NetworkUtil> interfaceC83974a7, InterfaceC83974a<IShareUtils> interfaceC83974a8, InterfaceC83974a<InterfaceC81566e> interfaceC83974a9) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
        this.viewModelFactoryProvider = interfaceC83974a3;
        this.egSignalProvider = interfaceC83974a4;
        this.experimentProvider = interfaceC83974a5;
        this.surveyAdapterProvider = interfaceC83974a6;
        this.networkUtilProvider = interfaceC83974a7;
        this.shareUtilProvider = interfaceC83974a8;
        this.toolbarRendererProvider = interfaceC83974a9;
    }

    public static InterfaceC53110b<LegacyTripsNavBarFragment> create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3, InterfaceC83974a<InterfaceC77835d> interfaceC83974a4, InterfaceC83974a<AbstractC74583o> interfaceC83974a5, InterfaceC83974a<SurveyAdapterProvider> interfaceC83974a6, InterfaceC83974a<NetworkUtil> interfaceC83974a7, InterfaceC83974a<IShareUtils> interfaceC83974a8, InterfaceC83974a<InterfaceC81566e> interfaceC83974a9) {
        return new LegacyTripsNavBarFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static void injectToolbarRenderer(LegacyTripsNavBarFragment legacyTripsNavBarFragment, InterfaceC81566e interfaceC81566e) {
        legacyTripsNavBarFragment.toolbarRenderer = interfaceC81566e;
    }

    public void injectMembers(LegacyTripsNavBarFragment legacyTripsNavBarFragment) {
        AbstractLegacyTripsFragment_MembersInjector.injectTnLEvaluator(legacyTripsNavBarFragment, this.tnLEvaluatorProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectUserState(legacyTripsNavBarFragment, this.userStateProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectViewModelFactory(legacyTripsNavBarFragment, this.viewModelFactoryProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectEgSignalProvider(legacyTripsNavBarFragment, this.egSignalProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectExperimentProvider(legacyTripsNavBarFragment, this.experimentProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectSurveyAdapterProvider(legacyTripsNavBarFragment, this.surveyAdapterProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectNetworkUtil(legacyTripsNavBarFragment, this.networkUtilProvider.get());
        AbstractLegacyTripsFragment_MembersInjector.injectShareUtil(legacyTripsNavBarFragment, this.shareUtilProvider.get());
        injectToolbarRenderer(legacyTripsNavBarFragment, this.toolbarRendererProvider.get());
    }
}
