package com.expedia.flights.results.dagger;

import com.expedia.flights.results.common.ListingActionFlowProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsResultModule_ProvidesListingClickedFlowProviderFactory implements InterfaceC86007c<ListingActionFlowProvider> {
    private final FlightsResultModule module;

    public FlightsResultModule_ProvidesListingClickedFlowProviderFactory(FlightsResultModule flightsResultModule) {
        this.module = flightsResultModule;
    }

    public static FlightsResultModule_ProvidesListingClickedFlowProviderFactory create(FlightsResultModule flightsResultModule) {
        return new FlightsResultModule_ProvidesListingClickedFlowProviderFactory(flightsResultModule);
    }

    public static ListingActionFlowProvider providesListingClickedFlowProvider(FlightsResultModule flightsResultModule) {
        return (ListingActionFlowProvider) C86010f.m270122e(flightsResultModule.providesListingClickedFlowProvider());
    }

    @Override // xt3.InterfaceC83974a
    public ListingActionFlowProvider get() {
        return providesListingClickedFlowProvider(this.module);
    }
}
