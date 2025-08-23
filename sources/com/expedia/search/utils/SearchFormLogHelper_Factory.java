package com.expedia.search.utils;

import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormLogHelper_Factory implements InterfaceC86007c<SearchFormLogHelper> {
    private final InterfaceC83974a<FirebaseCrashlyticsLogger> firebaseCrashlyticsLoggerProvider;
    private final InterfaceC83974a<SearchToolsLogger> loggerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SearchFormLogHelper_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SearchToolsLogger> interfaceC83974a2, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.loggerProvider = interfaceC83974a2;
        this.firebaseCrashlyticsLoggerProvider = interfaceC83974a3;
        this.rumTrackerProvider = interfaceC83974a4;
    }

    public static SearchFormLogHelper_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<SearchToolsLogger> interfaceC83974a2, InterfaceC83974a<FirebaseCrashlyticsLogger> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4) {
        return new SearchFormLogHelper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static SearchFormLogHelper newInstance(TnLEvaluator tnLEvaluator, SearchToolsLogger searchToolsLogger, FirebaseCrashlyticsLogger firebaseCrashlyticsLogger, InterfaceC72640c0 interfaceC72640c0) {
        return new SearchFormLogHelper(tnLEvaluator, searchToolsLogger, firebaseCrashlyticsLogger, interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormLogHelper get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.loggerProvider.get(), this.firebaseCrashlyticsLoggerProvider.get(), this.rumTrackerProvider.get());
    }
}
