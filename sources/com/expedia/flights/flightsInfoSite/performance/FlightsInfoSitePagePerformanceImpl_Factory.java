package com.expedia.flights.flightsInfoSite.performance;

import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.tnl.TnLEvaluator;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsInfoSitePagePerformanceImpl_Factory implements InterfaceC86007c<FlightsInfoSitePagePerformanceImpl> {
    private final InterfaceC83974a<FlightsInfoSiteKeyComponents> flightsInfoSiteKeyComponentsProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<RemoteLogger> remoteLoggerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public FlightsInfoSitePagePerformanceImpl_Factory(InterfaceC83974a<PageUsableData> interfaceC83974a, InterfaceC83974a<RemoteLogger> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<FlightsInfoSiteKeyComponents> interfaceC83974a5) {
        this.pageUsableDataProvider = interfaceC83974a;
        this.remoteLoggerProvider = interfaceC83974a2;
        this.rumTrackerProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.flightsInfoSiteKeyComponentsProvider = interfaceC83974a5;
    }

    public static FlightsInfoSitePagePerformanceImpl_Factory create(InterfaceC83974a<PageUsableData> interfaceC83974a, InterfaceC83974a<RemoteLogger> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<FlightsInfoSiteKeyComponents> interfaceC83974a5) {
        return new FlightsInfoSitePagePerformanceImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static FlightsInfoSitePagePerformanceImpl newInstance(PageUsableData pageUsableData, RemoteLogger remoteLogger, InterfaceC72640c0 interfaceC72640c0, TnLEvaluator tnLEvaluator, FlightsInfoSiteKeyComponents flightsInfoSiteKeyComponents) {
        return new FlightsInfoSitePagePerformanceImpl(pageUsableData, remoteLogger, interfaceC72640c0, tnLEvaluator, flightsInfoSiteKeyComponents);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsInfoSitePagePerformanceImpl get() {
        return newInstance(this.pageUsableDataProvider.get(), this.remoteLoggerProvider.get(), this.rumTrackerProvider.get(), this.tnLEvaluatorProvider.get(), this.flightsInfoSiteKeyComponentsProvider.get());
    }
}
