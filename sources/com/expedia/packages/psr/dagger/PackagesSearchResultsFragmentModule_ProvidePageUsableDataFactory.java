package com.expedia.packages.psr.dagger;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSearchResultsFragmentModule_ProvidePageUsableDataFactory implements InterfaceC86007c<PageUsableData> {
    private final PackagesSearchResultsFragmentModule module;

    public PackagesSearchResultsFragmentModule_ProvidePageUsableDataFactory(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        this.module = packagesSearchResultsFragmentModule;
    }

    public static PackagesSearchResultsFragmentModule_ProvidePageUsableDataFactory create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return new PackagesSearchResultsFragmentModule_ProvidePageUsableDataFactory(packagesSearchResultsFragmentModule);
    }

    public static PageUsableData providePageUsableData(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return (PageUsableData) C86010f.m270122e(packagesSearchResultsFragmentModule.providePageUsableData());
    }

    @Override // xt3.InterfaceC83974a
    public PageUsableData get() {
        return providePageUsableData(this.module);
    }
}
