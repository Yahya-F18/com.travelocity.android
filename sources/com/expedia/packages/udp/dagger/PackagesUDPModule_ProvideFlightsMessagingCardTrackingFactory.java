package com.expedia.packages.udp.dagger;

import com.expedia.flights.rateDetails.messagingcard.tracking.FlightsMessagingCardTracking;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvideFlightsMessagingCardTrackingFactory implements InterfaceC86007c<FlightsMessagingCardTracking> {
    private final InterfaceC83974a<PackagesUDPTracking> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvideFlightsMessagingCardTrackingFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvideFlightsMessagingCardTrackingFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUDPTracking> interfaceC83974a) {
        return new PackagesUDPModule_ProvideFlightsMessagingCardTrackingFactory(packagesUDPModule, interfaceC83974a);
    }

    public static FlightsMessagingCardTracking provideFlightsMessagingCardTracking(PackagesUDPModule packagesUDPModule, PackagesUDPTracking packagesUDPTracking) {
        return (FlightsMessagingCardTracking) C86010f.m270122e(packagesUDPModule.provideFlightsMessagingCardTracking(packagesUDPTracking));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsMessagingCardTracking get() {
        return provideFlightsMessagingCardTracking(this.module, this.implProvider.get());
    }
}
