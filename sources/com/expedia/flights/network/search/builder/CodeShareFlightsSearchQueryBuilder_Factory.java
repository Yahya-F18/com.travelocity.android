package com.expedia.flights.network.search.builder;

import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CodeShareFlightsSearchQueryBuilder_Factory implements InterfaceC86007c<CodeShareFlightsSearchQueryBuilder> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<JourneySearchCriteriaConverter> journeySearchCriteriaConverterProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public CodeShareFlightsSearchQueryBuilder_Factory(InterfaceC83974a<UserState> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<JourneySearchCriteriaConverter> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.userStateProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.journeySearchCriteriaConverterProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static CodeShareFlightsSearchQueryBuilder_Factory create(InterfaceC83974a<UserState> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<JourneySearchCriteriaConverter> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new CodeShareFlightsSearchQueryBuilder_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CodeShareFlightsSearchQueryBuilder newInstance(UserState userState, BexApiContextInputProvider bexApiContextInputProvider, JourneySearchCriteriaConverter journeySearchCriteriaConverter, TnLEvaluator tnLEvaluator) {
        return new CodeShareFlightsSearchQueryBuilder(userState, bexApiContextInputProvider, journeySearchCriteriaConverter, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CodeShareFlightsSearchQueryBuilder get() {
        return newInstance(this.userStateProvider.get(), this.contextInputProvider.get(), this.journeySearchCriteriaConverterProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
