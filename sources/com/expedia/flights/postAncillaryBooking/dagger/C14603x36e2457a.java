package com.expedia.flights.postAncillaryBooking.dagger;

import com.expedia.flights.shared.tracking.FlightsPageNameProviderImpl;
import com.expedia.flights.shared.tracking.PageNameProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.flights.postAncillaryBooking.dagger.PostAncillaryMerchModule_ProvideResultsPageNameProvider$flights_releaseFactory */
/* loaded from: classes5.dex */
public final class C14603x36e2457a implements InterfaceC86007c<PageNameProvider> {
    private final InterfaceC83974a<FlightsPageNameProviderImpl> implProvider;
    private final PostAncillaryMerchModule module;

    public C14603x36e2457a(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<FlightsPageNameProviderImpl> interfaceC83974a) {
        this.module = postAncillaryMerchModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14603x36e2457a create(PostAncillaryMerchModule postAncillaryMerchModule, InterfaceC83974a<FlightsPageNameProviderImpl> interfaceC83974a) {
        return new C14603x36e2457a(postAncillaryMerchModule, interfaceC83974a);
    }

    public static PageNameProvider provideResultsPageNameProvider$flights_release(PostAncillaryMerchModule postAncillaryMerchModule, FlightsPageNameProviderImpl flightsPageNameProviderImpl) {
        return (PageNameProvider) C86010f.m270122e(postAncillaryMerchModule.provideResultsPageNameProvider$flights_release(flightsPageNameProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PageNameProvider get() {
        return provideResultsPageNameProvider$flights_release(this.module, this.implProvider.get());
    }
}
