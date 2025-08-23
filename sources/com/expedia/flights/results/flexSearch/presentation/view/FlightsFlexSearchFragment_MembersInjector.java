package com.expedia.flights.results.flexSearch.presentation.view;

import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.flexSearch.domain.FlexSearchQueryProvider;
import com.expedia.flights.results.flexSearch.tracking.FlexSearchTrackingImpl;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import mr3.InterfaceC53110b;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class FlightsFlexSearchFragment_MembersInjector implements InterfaceC53110b<FlightsFlexSearchFragment> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery>> flexSearchQueryProvider;
    private final InterfaceC83974a<FlexSearchTrackingImpl.Factory> flexSearchTrackerFactoryProvider;
    private final InterfaceC83974a<FlightsSharedViewModel> flightsSharedViewModelProvider;
    private final InterfaceC83974a<FlightsPageIdentityProvider> pageIdentityProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public FlightsFlexSearchFragment_MembersInjector(InterfaceC83974a<FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery>> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<FlexSearchTrackingImpl.Factory> interfaceC83974a3, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a4, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a5, InterfaceC83974a<UserState> interfaceC83974a6, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a7) {
        this.flexSearchQueryProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
        this.flexSearchTrackerFactoryProvider = interfaceC83974a3;
        this.contextInputProvider = interfaceC83974a4;
        this.flightsSharedViewModelProvider = interfaceC83974a5;
        this.userStateProvider = interfaceC83974a6;
        this.pageIdentityProvider = interfaceC83974a7;
    }

    public static InterfaceC53110b<FlightsFlexSearchFragment> create(InterfaceC83974a<FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery>> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<FlexSearchTrackingImpl.Factory> interfaceC83974a3, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a4, InterfaceC83974a<FlightsSharedViewModel> interfaceC83974a5, InterfaceC83974a<UserState> interfaceC83974a6, InterfaceC83974a<FlightsPageIdentityProvider> interfaceC83974a7) {
        return new FlightsFlexSearchFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static void injectContextInputProvider(FlightsFlexSearchFragment flightsFlexSearchFragment, BexApiContextInputProvider bexApiContextInputProvider) {
        flightsFlexSearchFragment.contextInputProvider = bexApiContextInputProvider;
    }

    public static void injectFlexSearchQueryProvider(FlightsFlexSearchFragment flightsFlexSearchFragment, FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> flexSearchQueryProvider) {
        flightsFlexSearchFragment.flexSearchQueryProvider = flexSearchQueryProvider;
    }

    public static void injectFlexSearchTrackerFactory(FlightsFlexSearchFragment flightsFlexSearchFragment, FlexSearchTrackingImpl.Factory factory) {
        flightsFlexSearchFragment.flexSearchTrackerFactory = factory;
    }

    public static void injectFlightsSharedViewModel(FlightsFlexSearchFragment flightsFlexSearchFragment, FlightsSharedViewModel flightsSharedViewModel) {
        flightsFlexSearchFragment.flightsSharedViewModel = flightsSharedViewModel;
    }

    public static void injectPageIdentityProvider(FlightsFlexSearchFragment flightsFlexSearchFragment, FlightsPageIdentityProvider flightsPageIdentityProvider) {
        flightsFlexSearchFragment.pageIdentityProvider = flightsPageIdentityProvider;
    }

    public static void injectTnlEvaluator(FlightsFlexSearchFragment flightsFlexSearchFragment, TnLEvaluator tnLEvaluator) {
        flightsFlexSearchFragment.tnlEvaluator = tnLEvaluator;
    }

    public static void injectUserState(FlightsFlexSearchFragment flightsFlexSearchFragment, UserState userState) {
        flightsFlexSearchFragment.userState = userState;
    }

    public void injectMembers(FlightsFlexSearchFragment flightsFlexSearchFragment) {
        injectFlexSearchQueryProvider(flightsFlexSearchFragment, this.flexSearchQueryProvider.get());
        injectTnlEvaluator(flightsFlexSearchFragment, this.tnlEvaluatorProvider.get());
        injectFlexSearchTrackerFactory(flightsFlexSearchFragment, this.flexSearchTrackerFactoryProvider.get());
        injectContextInputProvider(flightsFlexSearchFragment, this.contextInputProvider.get());
        injectFlightsSharedViewModel(flightsFlexSearchFragment, this.flightsSharedViewModelProvider.get());
        injectUserState(flightsFlexSearchFragment, this.userStateProvider.get());
        injectPageIdentityProvider(flightsFlexSearchFragment, this.pageIdentityProvider.get());
    }
}
