package com.expedia.packages.psr.dagger;

import com.expedia.packages.shared.PackagesNavigationSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_PackagesNavigationSourceFactory */
/* loaded from: classes6.dex */
public final class C16605x26114f0c implements InterfaceC86007c<PackagesNavigationSource> {
    private final PackagesSearchResultsFragmentModule module;

    public C16605x26114f0c(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        this.module = packagesSearchResultsFragmentModule;
    }

    public static C16605x26114f0c create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return new C16605x26114f0c(packagesSearchResultsFragmentModule);
    }

    public static PackagesNavigationSource packagesNavigationSource(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return (PackagesNavigationSource) C86010f.m270122e(packagesSearchResultsFragmentModule.packagesNavigationSource());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesNavigationSource get() {
        return packagesNavigationSource(this.module);
    }
}
