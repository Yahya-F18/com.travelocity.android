package com.expedia.search.event;

import com.expedia.bookings.analytics.AnalyticsLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormActionHandlerImpl_Factory implements InterfaceC86007c<SearchFormActionHandlerImpl> {
    private final InterfaceC83974a<SearchFormActionObserver> actionObserverProvider;
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;

    public SearchFormActionHandlerImpl_Factory(InterfaceC83974a<AnalyticsLogger> interfaceC83974a, InterfaceC83974a<SearchFormActionObserver> interfaceC83974a2) {
        this.analyticsLoggerProvider = interfaceC83974a;
        this.actionObserverProvider = interfaceC83974a2;
    }

    public static SearchFormActionHandlerImpl_Factory create(InterfaceC83974a<AnalyticsLogger> interfaceC83974a, InterfaceC83974a<SearchFormActionObserver> interfaceC83974a2) {
        return new SearchFormActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SearchFormActionHandlerImpl newInstance(AnalyticsLogger analyticsLogger, SearchFormActionObserver searchFormActionObserver) {
        return new SearchFormActionHandlerImpl(analyticsLogger, searchFormActionObserver);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormActionHandlerImpl get() {
        return newInstance(this.analyticsLoggerProvider.get(), this.actionObserverProvider.get());
    }
}
