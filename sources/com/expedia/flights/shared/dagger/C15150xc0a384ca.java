package com.expedia.flights.shared.dagger;

import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.shared.dagger.FlightsLibSharedModule_ProvideAnalyticsFactory$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C15150xc0a384ca implements InterfaceC86007c<AnalyticsFactory> {
    private final FlightsLibSharedModule module;
    private final InterfaceC83974a<UISPrimeService> uisPrimeServiceProvider;

    public C15150xc0a384ca(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        this.module = flightsLibSharedModule;
        this.uisPrimeServiceProvider = interfaceC83974a;
    }

    public static C15150xc0a384ca create(FlightsLibSharedModule flightsLibSharedModule, InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        return new C15150xc0a384ca(flightsLibSharedModule, interfaceC83974a);
    }

    public static AnalyticsFactory provideAnalyticsFactory$flights_release(FlightsLibSharedModule flightsLibSharedModule, UISPrimeService uISPrimeService) {
        return (AnalyticsFactory) C86010f.m270122e(flightsLibSharedModule.provideAnalyticsFactory$flights_release(uISPrimeService));
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsFactory get() {
        return provideAnalyticsFactory$flights_release(this.module, this.uisPrimeServiceProvider.get());
    }
}
