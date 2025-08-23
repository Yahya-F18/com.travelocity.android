package com.expedia.packages.udp.dagger;

import com.expedia.packages.udp.sponsoredcontent.PackagesUDPSponsoredContentMapper;
import com.expedia.packages.udp.sponsoredcontent.PackagesUDPSponsoredContentMapperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvidePackageUDPSponsoredContentContextMapperFactory */
/* loaded from: classes6.dex */
public final class C16971xc2a61c57 implements InterfaceC86007c<PackagesUDPSponsoredContentMapper> {
    private final InterfaceC83974a<PackagesUDPSponsoredContentMapperImpl> implProvider;
    private final PackagesUDPModule module;

    public C16971xc2a61c57(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUDPSponsoredContentMapperImpl> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16971xc2a61c57 create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PackagesUDPSponsoredContentMapperImpl> interfaceC83974a) {
        return new C16971xc2a61c57(packagesUDPModule, interfaceC83974a);
    }

    public static PackagesUDPSponsoredContentMapper providePackageUDPSponsoredContentContextMapper(PackagesUDPModule packagesUDPModule, PackagesUDPSponsoredContentMapperImpl packagesUDPSponsoredContentMapperImpl) {
        return (PackagesUDPSponsoredContentMapper) C86010f.m270122e(packagesUDPModule.providePackageUDPSponsoredContentContextMapper(packagesUDPSponsoredContentMapperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackagesUDPSponsoredContentMapper get() {
        return providePackageUDPSponsoredContentContextMapper(this.module, this.implProvider.get());
    }
}
