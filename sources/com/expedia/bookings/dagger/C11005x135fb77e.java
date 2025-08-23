package com.expedia.bookings.dagger;

import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesNetworkDataSource;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.PackageModuleV2_Companion_ProvidePSRSelectPackagesRepository$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C11005x135fb77e implements InterfaceC86007c<PSRSelectPackagesRepository> {
    private final InterfaceC83974a<PSRSelectPackagesNetworkDataSource> networkDataSourceProvider;

    public C11005x135fb77e(InterfaceC83974a<PSRSelectPackagesNetworkDataSource> interfaceC83974a) {
        this.networkDataSourceProvider = interfaceC83974a;
    }

    public static C11005x135fb77e create(InterfaceC83974a<PSRSelectPackagesNetworkDataSource> interfaceC83974a) {
        return new C11005x135fb77e(interfaceC83974a);
    }

    public static PSRSelectPackagesRepository providePSRSelectPackagesRepository$project_travelocityRelease(PSRSelectPackagesNetworkDataSource pSRSelectPackagesNetworkDataSource) {
        return (PSRSelectPackagesRepository) C86010f.m270122e(PackageModuleV2.INSTANCE.providePSRSelectPackagesRepository$project_travelocityRelease(pSRSelectPackagesNetworkDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public PSRSelectPackagesRepository get() {
        return providePSRSelectPackagesRepository$project_travelocityRelease(this.networkDataSourceProvider.get());
    }
}
