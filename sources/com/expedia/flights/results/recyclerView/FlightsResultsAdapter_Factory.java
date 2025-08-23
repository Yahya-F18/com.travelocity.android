package com.expedia.flights.results.recyclerView;

import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultsAdapter_Factory implements InterfaceC86007c<FlightsResultsAdapter> {
    private final InterfaceC83974a<FlightsResultsAdapterManager> flightsResultsAdapterManagerProvider;
    private final InterfaceC83974a<QualtricsSurvey> qualtricsSurveyProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<FlightsResultViewHolderFactory> viewHolderFactoryProvider;

    public FlightsResultsAdapter_Factory(InterfaceC83974a<FlightsResultViewHolderFactory> interfaceC83974a, InterfaceC83974a<FlightsResultsAdapterManager> interfaceC83974a2, InterfaceC83974a<QualtricsSurvey> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.viewHolderFactoryProvider = interfaceC83974a;
        this.flightsResultsAdapterManagerProvider = interfaceC83974a2;
        this.qualtricsSurveyProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static FlightsResultsAdapter_Factory create(InterfaceC83974a<FlightsResultViewHolderFactory> interfaceC83974a, InterfaceC83974a<FlightsResultsAdapterManager> interfaceC83974a2, InterfaceC83974a<QualtricsSurvey> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new FlightsResultsAdapter_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FlightsResultsAdapter newInstance(FlightsResultViewHolderFactory flightsResultViewHolderFactory, FlightsResultsAdapterManager flightsResultsAdapterManager) {
        return new FlightsResultsAdapter(flightsResultViewHolderFactory, flightsResultsAdapterManager);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsResultsAdapter get() {
        FlightsResultsAdapter flightsResultsAdapterNewInstance = newInstance(this.viewHolderFactoryProvider.get(), this.flightsResultsAdapterManagerProvider.get());
        FlightsResultsAdapter_MembersInjector.injectQualtricsSurvey(flightsResultsAdapterNewInstance, this.qualtricsSurveyProvider.get());
        FlightsResultsAdapter_MembersInjector.injectTnLEvaluator(flightsResultsAdapterNewInstance, this.tnLEvaluatorProvider.get());
        return flightsResultsAdapterNewInstance;
    }
}
