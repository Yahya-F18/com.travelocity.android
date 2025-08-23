package com.expedia.profile.typeahead;

import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.ISuggestionV4Services;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightPreferenceAdapterViewModel_Factory implements InterfaceC86007c<FlightPreferenceAdapterViewModel> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<ISuggestionV4Services> suggestionServiceProvider;
    private final InterfaceC83974a<ISuggestionV4Utils> suggestionV4UtilsProvider;

    public FlightPreferenceAdapterViewModel_Factory(InterfaceC83974a<ISuggestionV4Services> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a4, InterfaceC83974a<AppTestingStateSource> interfaceC83974a5, InterfaceC83974a<ABTestEvaluator> interfaceC83974a6) {
        this.suggestionServiceProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.suggestionV4UtilsProvider = interfaceC83974a3;
        this.posInfoProvider = interfaceC83974a4;
        this.appTestingStateSourceProvider = interfaceC83974a5;
        this.abTestEvaluatorProvider = interfaceC83974a6;
    }

    public static FlightPreferenceAdapterViewModel_Factory create(InterfaceC83974a<ISuggestionV4Services> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<ISuggestionV4Utils> interfaceC83974a3, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a4, InterfaceC83974a<AppTestingStateSource> interfaceC83974a5, InterfaceC83974a<ABTestEvaluator> interfaceC83974a6) {
        return new FlightPreferenceAdapterViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static FlightPreferenceAdapterViewModel newInstance(ISuggestionV4Services iSuggestionV4Services, StringSource stringSource, ISuggestionV4Utils iSuggestionV4Utils, IPOSInfoProvider iPOSInfoProvider, AppTestingStateSource appTestingStateSource, ABTestEvaluator aBTestEvaluator) {
        return new FlightPreferenceAdapterViewModel(iSuggestionV4Services, stringSource, iSuggestionV4Utils, iPOSInfoProvider, appTestingStateSource, aBTestEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public FlightPreferenceAdapterViewModel get() {
        return newInstance(this.suggestionServiceProvider.get(), this.stringSourceProvider.get(), this.suggestionV4UtilsProvider.get(), this.posInfoProvider.get(), this.appTestingStateSourceProvider.get(), this.abTestEvaluatorProvider.get());
    }
}
