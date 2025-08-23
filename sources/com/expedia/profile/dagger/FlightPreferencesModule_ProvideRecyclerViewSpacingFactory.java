package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightPreferencesModule_ProvideRecyclerViewSpacingFactory implements InterfaceC86007c<Integer> {
    private final FlightPreferencesModule module;
    private final InterfaceC83974a<IFetchResources> resourcesSourceProvider;

    public FlightPreferencesModule_ProvideRecyclerViewSpacingFactory(FlightPreferencesModule flightPreferencesModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.module = flightPreferencesModule;
        this.resourcesSourceProvider = interfaceC83974a;
    }

    public static FlightPreferencesModule_ProvideRecyclerViewSpacingFactory create(FlightPreferencesModule flightPreferencesModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new FlightPreferencesModule_ProvideRecyclerViewSpacingFactory(flightPreferencesModule, interfaceC83974a);
    }

    public static int provideRecyclerViewSpacing(FlightPreferencesModule flightPreferencesModule, IFetchResources iFetchResources) {
        return flightPreferencesModule.provideRecyclerViewSpacing(iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(provideRecyclerViewSpacing(this.module, this.resourcesSourceProvider.get()));
    }
}
