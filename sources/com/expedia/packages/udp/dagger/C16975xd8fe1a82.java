package com.expedia.packages.udp.dagger;

import com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragmentViewModel;
import com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragmentViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvidePackagesPriceSummaryFragmentViewModelFactory */
/* loaded from: classes6.dex */
public final class C16975xd8fe1a82 implements InterfaceC86007c<PackagesPriceSummaryFragmentViewModel> {
    private final InterfaceC83974a<PackagesPriceSummaryFragmentViewModelImpl> implProvider;
    private final PackagesUDPModule module;

    public C16975xd8fe1a82(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesPriceSummaryFragmentViewModelImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16975xd8fe1a82 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesPriceSummaryFragmentViewModelImpl> interfaceC83974a) {
        return new C16975xd8fe1a82(packagesUDPModule, interfaceC83974a);
    }

    public static PackagesPriceSummaryFragmentViewModel providePackagesPriceSummaryFragmentViewModel(PackagesUDPModule packagesUDPModule, PackagesPriceSummaryFragmentViewModelImpl packagesPriceSummaryFragmentViewModelImpl) {
        return (PackagesPriceSummaryFragmentViewModel) C86010f.m270122e(packagesUDPModule.providePackagesPriceSummaryFragmentViewModel(packagesPriceSummaryFragmentViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesPriceSummaryFragmentViewModel get() {
        return providePackagesPriceSummaryFragmentViewModel(this.module, this.implProvider.get());
    }
}
