package com.expedia.flights.results.recyclerView;

import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class FlightsResultsAdapter_MembersInjector implements InterfaceC53110b<FlightsResultsAdapter> {
    private final InterfaceC83974a<QualtricsSurvey> qualtricsSurveyProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public FlightsResultsAdapter_MembersInjector(InterfaceC83974a<QualtricsSurvey> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.qualtricsSurveyProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<FlightsResultsAdapter> create(InterfaceC83974a<QualtricsSurvey> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new FlightsResultsAdapter_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectQualtricsSurvey(FlightsResultsAdapter flightsResultsAdapter, QualtricsSurvey qualtricsSurvey) {
        flightsResultsAdapter.qualtricsSurvey = qualtricsSurvey;
    }

    public static void injectTnLEvaluator(FlightsResultsAdapter flightsResultsAdapter, TnLEvaluator tnLEvaluator) {
        flightsResultsAdapter.tnLEvaluator = tnLEvaluator;
    }

    public void injectMembers(FlightsResultsAdapter flightsResultsAdapter) {
        injectQualtricsSurvey(flightsResultsAdapter, this.qualtricsSurveyProvider.get());
        injectTnLEvaluator(flightsResultsAdapter, this.tnLEvaluatorProvider.get());
    }
}
