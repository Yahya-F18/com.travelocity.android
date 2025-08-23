package com.expedia.packages.psr.dagger;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.packages.psr.common.tracking.PackagesSearchResultsPageIdentityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePSRPageIdentityFactory */
/* loaded from: classes6.dex */
public final class C16622x2bbf640d implements InterfaceC86007c<UISPrimeData.PageIdentity> {
    private final InterfaceC83974a<PackagesSearchResultsPageIdentityProvider> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16622x2bbf640d(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackagesSearchResultsPageIdentityProvider> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16622x2bbf640d create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackagesSearchResultsPageIdentityProvider> interfaceC83974a) {
        return new C16622x2bbf640d(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static UISPrimeData.PageIdentity providePSRPageIdentity(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PackagesSearchResultsPageIdentityProvider packagesSearchResultsPageIdentityProvider) {
        return (UISPrimeData.PageIdentity) C86010f.m270122e(packagesSearchResultsFragmentModule.providePSRPageIdentity(packagesSearchResultsPageIdentityProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeData.PageIdentity get() {
        return providePSRPageIdentity(this.module, this.implProvider.get());
    }
}
