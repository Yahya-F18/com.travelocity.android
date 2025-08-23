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
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class AbstractLegacyTripsFragment_MembersInjector implements InterfaceC53110b<AbstractLegacyTripsFragment> {
    private final InterfaceC83974a<InterfaceC77835d> egSignalProvider;
    private final InterfaceC83974a<AbstractC74583o> experimentProvider;
    private final InterfaceC83974a<NetworkUtil> networkUtilProvider;
    private final InterfaceC83974a<IShareUtils> shareUtilProvider;
    private final InterfaceC83974a<SurveyAdapterProvider> surveyAdapterProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public AbstractLegacyTripsFragment_MembersInjector(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3, InterfaceC83974a<InterfaceC77835d> interfaceC83974a4, InterfaceC83974a<AbstractC74583o> interfaceC83974a5, InterfaceC83974a<SurveyAdapterProvider> interfaceC83974a6, InterfaceC83974a<NetworkUtil> interfaceC83974a7, InterfaceC83974a<IShareUtils> interfaceC83974a8) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
        this.viewModelFactoryProvider = interfaceC83974a3;
        this.egSignalProvider = interfaceC83974a4;
        this.experimentProvider = interfaceC83974a5;
        this.surveyAdapterProvider = interfaceC83974a6;
        this.networkUtilProvider = interfaceC83974a7;
        this.shareUtilProvider = interfaceC83974a8;
    }

    public static InterfaceC53110b<AbstractLegacyTripsFragment> create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<C4095g1.c> interfaceC83974a3, InterfaceC83974a<InterfaceC77835d> interfaceC83974a4, InterfaceC83974a<AbstractC74583o> interfaceC83974a5, InterfaceC83974a<SurveyAdapterProvider> interfaceC83974a6, InterfaceC83974a<NetworkUtil> interfaceC83974a7, InterfaceC83974a<IShareUtils> interfaceC83974a8) {
        return new AbstractLegacyTripsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static void injectEgSignalProvider(AbstractLegacyTripsFragment abstractLegacyTripsFragment, InterfaceC77835d interfaceC77835d) {
        abstractLegacyTripsFragment.egSignalProvider = interfaceC77835d;
    }

    public static void injectExperimentProvider(AbstractLegacyTripsFragment abstractLegacyTripsFragment, AbstractC74583o abstractC74583o) {
        abstractLegacyTripsFragment.experimentProvider = abstractC74583o;
    }

    public static void injectNetworkUtil(AbstractLegacyTripsFragment abstractLegacyTripsFragment, NetworkUtil networkUtil) {
        abstractLegacyTripsFragment.networkUtil = networkUtil;
    }

    public static void injectShareUtil(AbstractLegacyTripsFragment abstractLegacyTripsFragment, IShareUtils iShareUtils) {
        abstractLegacyTripsFragment.shareUtil = iShareUtils;
    }

    public static void injectSurveyAdapterProvider(AbstractLegacyTripsFragment abstractLegacyTripsFragment, SurveyAdapterProvider surveyAdapterProvider) {
        abstractLegacyTripsFragment.surveyAdapterProvider = surveyAdapterProvider;
    }

    public static void injectTnLEvaluator(AbstractLegacyTripsFragment abstractLegacyTripsFragment, TnLEvaluator tnLEvaluator) {
        abstractLegacyTripsFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectUserState(AbstractLegacyTripsFragment abstractLegacyTripsFragment, UserState userState) {
        abstractLegacyTripsFragment.userState = userState;
    }

    public static void injectViewModelFactory(AbstractLegacyTripsFragment abstractLegacyTripsFragment, C4095g1.c cVar) {
        abstractLegacyTripsFragment.viewModelFactory = cVar;
    }

    public void injectMembers(AbstractLegacyTripsFragment abstractLegacyTripsFragment) {
        injectTnLEvaluator(abstractLegacyTripsFragment, this.tnLEvaluatorProvider.get());
        injectUserState(abstractLegacyTripsFragment, this.userStateProvider.get());
        injectViewModelFactory(abstractLegacyTripsFragment, this.viewModelFactoryProvider.get());
        injectEgSignalProvider(abstractLegacyTripsFragment, this.egSignalProvider.get());
        injectExperimentProvider(abstractLegacyTripsFragment, this.experimentProvider.get());
        injectSurveyAdapterProvider(abstractLegacyTripsFragment, this.surveyAdapterProvider.get());
        injectNetworkUtil(abstractLegacyTripsFragment, this.networkUtilProvider.get());
        injectShareUtil(abstractLegacyTripsFragment, this.shareUtilProvider.get());
    }
}
