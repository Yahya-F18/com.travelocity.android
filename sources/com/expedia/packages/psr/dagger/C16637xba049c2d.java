package com.expedia.packages.psr.dagger;

import com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePackagesSearchParamsHistoryUtil$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16637xba049c2d implements InterfaceC86007c<PackagesSearchParamsHistoryUtil> {
    private final PackagesSearchResultsFragmentModule module;

    public C16637xba049c2d(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        this.module = packagesSearchResultsFragmentModule;
    }

    public static C16637xba049c2d create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return new C16637xba049c2d(packagesSearchResultsFragmentModule);
    }

    public static PackagesSearchParamsHistoryUtil providePackagesSearchParamsHistoryUtil$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return (PackagesSearchParamsHistoryUtil) C86010f.m270122e(packagesSearchResultsFragmentModule.providePackagesSearchParamsHistoryUtil$packages_release());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSearchParamsHistoryUtil get() {
        return providePackagesSearchParamsHistoryUtil$packages_release(this.module);
    }
}
