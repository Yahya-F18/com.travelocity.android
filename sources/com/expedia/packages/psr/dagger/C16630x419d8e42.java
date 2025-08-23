package com.expedia.packages.psr.dagger;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.packages.psr.common.tracking.PackagesSearchResultsPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePackageDetailsPageIdentityFactory */
/* loaded from: classes6.dex */
public final class C16630x419d8e42 implements InterfaceC86007c<UISPrimeData.PageIdentity> {
    private final InterfaceC83974a<PackagesSearchResultsPageIdentityProvider> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16630x419d8e42(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackagesSearchResultsPageIdentityProvider> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16630x419d8e42 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackagesSearchResultsPageIdentityProvider> interfaceC83974a) {
        return new C16630x419d8e42(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static UISPrimeData.PageIdentity providePackageDetailsPageIdentity(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PackagesSearchResultsPageIdentityProvider packagesSearchResultsPageIdentityProvider) {
        return (UISPrimeData.PageIdentity) C86010f.m270122e(packagesSearchResultsFragmentModule.providePackageDetailsPageIdentity(packagesSearchResultsPageIdentityProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeData.PageIdentity get() {
        return providePackageDetailsPageIdentity(this.module, this.implProvider.get());
    }
}
