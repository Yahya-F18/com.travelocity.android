package com.expedia.packages.psr.dagger;

import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideChangeFareLoaderSubjectFactory */
/* loaded from: classes6.dex */
public final class C16607x1e9cd2ce implements InterfaceC86007c<C78332b<Boolean>> {
    private final PackagesSearchResultsFragmentModule module;

    public C16607x1e9cd2ce(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        this.module = packagesSearchResultsFragmentModule;
    }

    public static C16607x1e9cd2ce create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return new C16607x1e9cd2ce(packagesSearchResultsFragmentModule);
    }

    public static C78332b<Boolean> provideChangeFareLoaderSubject(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return (C78332b) C86010f.m270122e(packagesSearchResultsFragmentModule.provideChangeFareLoaderSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<Boolean> get() {
        return provideChangeFareLoaderSubject(this.module);
    }
}
