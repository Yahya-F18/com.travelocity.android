package com.expedia.packages.udp.dagger;

import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductNetworkDataSource;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.udp.dagger.PackagesUDPModule_ProvidePSRMishopUIUpdateProductRepositoryFactory */
/* loaded from: classes6.dex */
public final class C16969xd2a5feed implements InterfaceC86007c<PSRMishopUIUpdateProductRepository> {
    private final PackagesUDPModule module;
    private final InterfaceC83974a<PSRMishopUIUpdateProductNetworkDataSource> networkDataSourceProvider;

    public C16969xd2a5feed(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PSRMishopUIUpdateProductNetworkDataSource> interfaceC83974a) {
        this.module = packagesUDPModule;
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C16969xd2a5feed create(PackagesUDPModule packagesUDPModule, InterfaceC83974a<PSRMishopUIUpdateProductNetworkDataSource> interfaceC83974a) {
        return new C16969xd2a5feed(packagesUDPModule, interfaceC83974a);
    }

    public static PSRMishopUIUpdateProductRepository providePSRMishopUIUpdateProductRepository(PackagesUDPModule packagesUDPModule, PSRMishopUIUpdateProductNetworkDataSource pSRMishopUIUpdateProductNetworkDataSource) {
        return (PSRMishopUIUpdateProductRepository) C86010f.m270122e(packagesUDPModule.providePSRMishopUIUpdateProductRepository(pSRMishopUIUpdateProductNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PSRMishopUIUpdateProductRepository get() {
        return providePSRMishopUIUpdateProductRepository(this.module, this.networkDataSourceProvider.get());
    }
}
