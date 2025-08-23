package com.expedia.flights.rateDetails.dagger;

import com.expedia.flights.shared.tracking.FlightsPageNameProviderImpl;
import com.expedia.flights.shared.tracking.PageNameProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonModule_ProvideResultsPageNameProvider$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C14721xb4b51d7a implements InterfaceC86007c<PageNameProvider> {
    private final InterfaceC83974a<FlightsPageNameProviderImpl> implProvider;
    private final FlightsRateDetailsCommonModule module;

    public C14721xb4b51d7a(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<FlightsPageNameProviderImpl> interfaceC83974a) {
        this.module = flightsRateDetailsCommonModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14721xb4b51d7a create(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, InterfaceC83974a<FlightsPageNameProviderImpl> interfaceC83974a) {
        return new C14721xb4b51d7a(flightsRateDetailsCommonModule, interfaceC83974a);
    }

    public static PageNameProvider provideResultsPageNameProvider$flights_release(FlightsRateDetailsCommonModule flightsRateDetailsCommonModule, FlightsPageNameProviderImpl flightsPageNameProviderImpl) {
        return (PageNameProvider) C86010f.m270122e(flightsRateDetailsCommonModule.provideResultsPageNameProvider$flights_release(flightsPageNameProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PageNameProvider get() {
        return provideResultsPageNameProvider$flights_release(this.module, this.implProvider.get());
    }
}
