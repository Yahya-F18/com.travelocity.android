package com.expedia.packages.udp.dagger;

import com.expedia.flights.details.tracking.FlightsDetailsViewTracking;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideFlightsDetailsViewTrackingFactory implements InterfaceC86007c<FlightsDetailsViewTracking> {
    private final InterfaceC83974a<PackagesUDPTracking> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideFlightsDetailsViewTrackingFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideFlightsDetailsViewTrackingFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a) {
        return new PackagesUDPModule_ProvideFlightsDetailsViewTrackingFactory(packagesUDPModule, interfaceC83974a);
    }

    public static FlightsDetailsViewTracking provideFlightsDetailsViewTracking(PackagesUDPModule packagesUDPModule, PackagesUDPTracking packagesUDPTracking) {
        return (FlightsDetailsViewTracking) C86010f.m270122e(packagesUDPModule.provideFlightsDetailsViewTracking(packagesUDPTracking));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsDetailsViewTracking get() {
        return provideFlightsDetailsViewTracking(this.module, this.implProvider.get());
    }
}
