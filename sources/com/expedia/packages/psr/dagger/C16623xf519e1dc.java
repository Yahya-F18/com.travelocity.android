package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.common.tracking.PackagesSearchResultsPageIdentityProvider;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePSRPageIdentityProviderFactory */
/* loaded from: classes6.dex */
public final class C16623xf519e1dc implements InterfaceC86007c<PackagesSearchResultsPageIdentityProvider> {
    private final PackagesSearchResultsFragmentModule module;

    public C16623xf519e1dc(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        this.module = packagesSearchResultsFragmentModule;
    }

    public static C16623xf519e1dc create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return new C16623xf519e1dc(packagesSearchResultsFragmentModule);
    }

    public static PackagesSearchResultsPageIdentityProvider providePSRPageIdentityProvider(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return (PackagesSearchResultsPageIdentityProvider) C86010f.m270122e(packagesSearchResultsFragmentModule.providePSRPageIdentityProvider());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSearchResultsPageIdentityProvider get() {
        return providePSRPageIdentityProvider(this.module);
    }
}
