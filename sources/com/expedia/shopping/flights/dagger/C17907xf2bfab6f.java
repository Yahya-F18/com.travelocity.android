package com.expedia.shopping.flights.dagger;

import com.expedia.flights.shared.tracking.FlightsPageNameProviderImpl;
import com.expedia.flights.shared.tracking.PageNameProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideResultsPageNameProvider$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17907xf2bfab6f implements InterfaceC86007c<PageNameProvider> {
    private final InterfaceC83974a<FlightsPageNameProviderImpl> implProvider;

    public C17907xf2bfab6f(InterfaceC83974a<FlightsPageNameProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C17907xf2bfab6f create(InterfaceC83974a<FlightsPageNameProviderImpl> interfaceC83974a) {
        return new C17907xf2bfab6f(interfaceC83974a);
    }

    public static PageNameProvider provideResultsPageNameProvider$project_travelocityRelease(FlightsPageNameProviderImpl flightsPageNameProviderImpl) {
        return (PageNameProvider) C86010f.m270122e(FlightModule.INSTANCE.provideResultsPageNameProvider$project_travelocityRelease(flightsPageNameProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PageNameProvider get() {
        return provideResultsPageNameProvider$project_travelocityRelease(this.implProvider.get());
    }
}
