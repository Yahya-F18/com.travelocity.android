package com.expedia.offline.template;

import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.offline.TripsOfflineDataFetchHandler;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class OfflineTripsTemplateManagerImpl_Factory implements InterfaceC86007c<OfflineTripsTemplateManagerImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<TripsOfflineDataFetchHandler> legacyDataFetchHandlerProvider;
    private final InterfaceC83974a<LocationProvider> locationProvider;

    public OfflineTripsTemplateManagerImpl_Factory(InterfaceC83974a<TripsOfflineDataFetchHandler> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<LocationProvider> interfaceC83974a3) {
        this.legacyDataFetchHandlerProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
        this.locationProvider = interfaceC83974a3;
    }

    public static OfflineTripsTemplateManagerImpl_Factory create(InterfaceC83974a<TripsOfflineDataFetchHandler> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<LocationProvider> interfaceC83974a3) {
        return new OfflineTripsTemplateManagerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static OfflineTripsTemplateManagerImpl newInstance(TripsOfflineDataFetchHandler tripsOfflineDataFetchHandler, BuildConfigProvider buildConfigProvider, LocationProvider locationProvider) {
        return new OfflineTripsTemplateManagerImpl(tripsOfflineDataFetchHandler, buildConfigProvider, locationProvider);
    }

    @Override // xt3.InterfaceC83974a
    public OfflineTripsTemplateManagerImpl get() {
        return newInstance(this.legacyDataFetchHandlerProvider.get(), this.buildConfigProvider.get(), this.locationProvider.get());
    }
}
