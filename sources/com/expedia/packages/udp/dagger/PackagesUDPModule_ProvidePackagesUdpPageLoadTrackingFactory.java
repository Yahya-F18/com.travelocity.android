package com.expedia.packages.udp.dagger;

import com.expedia.packages.udp.tracking.PackagesUdpPageLoadTracking;
import com.expedia.packages.udp.tracking.PackagesUdpPageLoadTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesUDPModule_ProvidePackagesUdpPageLoadTrackingFactory implements InterfaceC86007c<PackagesUdpPageLoadTracking> {
    private final InterfaceC83974a<PackagesUdpPageLoadTrackingImpl> implProvider;
    private final PackagesUDPModule module;

    public PackagesUDPModule_ProvidePackagesUdpPageLoadTrackingFactory(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUdpPageLoadTrackingImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static PackagesUDPModule_ProvidePackagesUdpPageLoadTrackingFactory create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUdpPageLoadTrackingImpl> interfaceC83974a) {
        return new PackagesUDPModule_ProvidePackagesUdpPageLoadTrackingFactory(packagesUDPModule, interfaceC83974a);
    }

    public static PackagesUdpPageLoadTracking providePackagesUdpPageLoadTracking(PackagesUDPModule packagesUDPModule, PackagesUdpPageLoadTrackingImpl packagesUdpPageLoadTrackingImpl) {
        return (PackagesUdpPageLoadTracking) C86010f.m270122e(packagesUDPModule.providePackagesUdpPageLoadTracking(packagesUdpPageLoadTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesUdpPageLoadTracking get() {
        return providePackagesUdpPageLoadTracking(this.module, this.implProvider.get());
    }
}
