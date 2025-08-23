package com.expedia.trips.provider;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsBuildConfigProviderViewModel_Factory implements InterfaceC86007c<TripsBuildConfigProviderViewModel> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;

    public TripsBuildConfigProviderViewModel_Factory(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        this.buildConfigProvider = interfaceC83974a;
    }

    public static TripsBuildConfigProviderViewModel_Factory create(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        return new TripsBuildConfigProviderViewModel_Factory(interfaceC83974a);
    }

    public static TripsBuildConfigProviderViewModel newInstance(BuildConfigProvider buildConfigProvider) {
        return new TripsBuildConfigProviderViewModel(buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public TripsBuildConfigProviderViewModel get() {
        return newInstance(this.buildConfigProvider.get());
    }
}
