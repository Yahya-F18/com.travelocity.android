package com.expedia.bookings.sdui;

import androidx.view.C4095g1;
import com.expedia.bookings.sdui.navigation.TripsRouter;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.trips.duetSurvey.TripsQualtricsSurveyImpl;
import mr3.InterfaceC53110b;
import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class TripsItineraryFragment_MembersInjector implements InterfaceC53110b<TripsItineraryFragment> {
    private final InterfaceC83974a<InterfaceC77835d> egSignalProvider;
    private final InterfaceC83974a<TripsRouter> routerProvider;
    private final InterfaceC83974a<TnLEvaluator> testEvaluatorProvider;
    private final InterfaceC83974a<TripsQualtricsSurveyImpl> tripsQualtricsSurveyImplProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public TripsItineraryFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<TripsQualtricsSurveyImpl> interfaceC83974a2, InterfaceC83974a<TripsRouter> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<InterfaceC77835d> interfaceC83974a5) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.tripsQualtricsSurveyImplProvider = interfaceC83974a2;
        this.routerProvider = interfaceC83974a3;
        this.testEvaluatorProvider = interfaceC83974a4;
        this.egSignalProvider = interfaceC83974a5;
    }

    public static InterfaceC53110b<TripsItineraryFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<TripsQualtricsSurveyImpl> interfaceC83974a2, InterfaceC83974a<TripsRouter> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<InterfaceC77835d> interfaceC83974a5) {
        return new TripsItineraryFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static void injectEgSignalProvider(TripsItineraryFragment tripsItineraryFragment, InterfaceC77835d interfaceC77835d) {
        tripsItineraryFragment.egSignalProvider = interfaceC77835d;
    }

    public static void injectRouter(TripsItineraryFragment tripsItineraryFragment, TripsRouter tripsRouter) {
        tripsItineraryFragment.router = tripsRouter;
    }

    public static void injectTestEvaluator(TripsItineraryFragment tripsItineraryFragment, TnLEvaluator tnLEvaluator) {
        tripsItineraryFragment.testEvaluator = tnLEvaluator;
    }

    public static void injectTripsQualtricsSurveyImpl(TripsItineraryFragment tripsItineraryFragment, TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl) {
        tripsItineraryFragment.tripsQualtricsSurveyImpl = tripsQualtricsSurveyImpl;
    }

    public static void injectViewModelFactory(TripsItineraryFragment tripsItineraryFragment, C4095g1.c cVar) {
        tripsItineraryFragment.viewModelFactory = cVar;
    }

    public void injectMembers(TripsItineraryFragment tripsItineraryFragment) {
        injectViewModelFactory(tripsItineraryFragment, this.viewModelFactoryProvider.get());
        injectTripsQualtricsSurveyImpl(tripsItineraryFragment, this.tripsQualtricsSurveyImplProvider.get());
        injectRouter(tripsItineraryFragment, this.routerProvider.get());
        injectTestEvaluator(tripsItineraryFragment, this.testEvaluatorProvider.get());
        injectEgSignalProvider(tripsItineraryFragment, this.egSignalProvider.get());
    }
}
