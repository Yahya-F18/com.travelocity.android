package com.expedia.packages.udp.dagger;

import com.expedia.flights.rateDetails.banners.tracking.FlightsBannerCardTracking;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideFlightsBannerCardTrackingFactory implements InterfaceC86007c<FlightsBannerCardTracking> {
    private final InterfaceC83974a<PackagesUDPTracking> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideFlightsBannerCardTrackingFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideFlightsBannerCardTrackingFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a) {
        return new PackagesUDPModule_ProvideFlightsBannerCardTrackingFactory(packagesUDPModule, interfaceC83974a);
    }

    public static FlightsBannerCardTracking provideFlightsBannerCardTracking(PackagesUDPModule packagesUDPModule, PackagesUDPTracking packagesUDPTracking) {
        return (FlightsBannerCardTracking) C86010f.m270122e(packagesUDPModule.provideFlightsBannerCardTracking(packagesUDPTracking));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsBannerCardTracking get() {
        return provideFlightsBannerCardTracking(this.module, this.implProvider.get());
    }
}
