package com.expedia.packages.udp.dagger;

import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.packages.shared.PackagesSharedViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvideFlightsSharedViewModel$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16966xc38de4ef implements InterfaceC86007c<FlightsSharedViewModel> {
    private final PackagesUDPModule module;
    private final InterfaceC83974a<PackagesSharedViewModel> pkgSharedViewModelProvider;

    public C16966xc38de4ef(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.pkgSharedViewModelProvider = interfaceC83974a;
    }

    public static C16966xc38de4ef create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesSharedViewModel> interfaceC83974a) {
        return new C16966xc38de4ef(packagesUDPModule, interfaceC83974a);
    }

    public static FlightsSharedViewModel provideFlightsSharedViewModel$packages_release(PackagesUDPModule packagesUDPModule, PackagesSharedViewModel packagesSharedViewModel) {
        return (FlightsSharedViewModel) C86010f.m270122e(packagesUDPModule.provideFlightsSharedViewModel$packages_release(packagesSharedViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public FlightsSharedViewModel get() {
        return provideFlightsSharedViewModel$packages_release(this.module, this.pkgSharedViewModelProvider.get());
    }
}
