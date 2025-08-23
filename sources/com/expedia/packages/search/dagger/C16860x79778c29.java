package com.expedia.packages.search.dagger;

import com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.search.dagger.PackagesSearchModule_ProvidePackagesSearchParamsHistoryUtil$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16860x79778c29 implements InterfaceC86007c<PackagesSearchParamsHistoryUtil> {
    private final PackagesSearchModule module;

    public C16860x79778c29(PackagesSearchModule packagesSearchModule) {
        this.module = packagesSearchModule;
    }

    public static C16860x79778c29 create(PackagesSearchModule packagesSearchModule) {
        return new C16860x79778c29(packagesSearchModule);
    }

    public static PackagesSearchParamsHistoryUtil providePackagesSearchParamsHistoryUtil$packages_release(PackagesSearchModule packagesSearchModule) {
        return (PackagesSearchParamsHistoryUtil) C86010f.m270122e(packagesSearchModule.providePackagesSearchParamsHistoryUtil$packages_release());
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSearchParamsHistoryUtil get() {
        return providePackagesSearchParamsHistoryUtil$packages_release(this.module);
    }
}
