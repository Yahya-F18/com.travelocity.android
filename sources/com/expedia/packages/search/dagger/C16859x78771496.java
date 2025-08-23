package com.expedia.packages.search.dagger;

import com.expedia.legacy.tracking.PackageSearchClickStreamTracking;
import com.expedia.legacy.tracking.PackageSearchClickStreamTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.search.dagger.PackagesSearchModule_ProvidePackageSearchClickStreamTrackingFactory */
/* loaded from: classes6.dex */
public final class C16859x78771496 implements InterfaceC86007c<PackageSearchClickStreamTracking> {
    private final InterfaceC83974a<PackageSearchClickStreamTrackingImpl> implProvider;
    private final PackagesSearchModule module;

    public C16859x78771496(PackagesSearchModule packagesSearchModule, InterfaceC83974a<PackageSearchClickStreamTrackingImpl> interfaceC83974a) {
        this.module = packagesSearchModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16859x78771496 create(PackagesSearchModule packagesSearchModule, InterfaceC83974a<PackageSearchClickStreamTrackingImpl> interfaceC83974a) {
        return new C16859x78771496(packagesSearchModule, interfaceC83974a);
    }

    public static PackageSearchClickStreamTracking providePackageSearchClickStreamTracking(PackagesSearchModule packagesSearchModule, PackageSearchClickStreamTrackingImpl packageSearchClickStreamTrackingImpl) {
        return (PackageSearchClickStreamTracking) C86010f.m270122e(packagesSearchModule.providePackageSearchClickStreamTracking(packageSearchClickStreamTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PackageSearchClickStreamTracking get() {
        return providePackageSearchClickStreamTracking(this.module, this.implProvider.get());
    }
}
