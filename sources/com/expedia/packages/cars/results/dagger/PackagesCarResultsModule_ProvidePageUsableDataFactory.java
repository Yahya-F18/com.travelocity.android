package com.expedia.packages.cars.results.dagger;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesCarResultsModule_ProvidePageUsableDataFactory implements InterfaceC86007c<PageUsableData> {
    private final PackagesCarResultsModule module;

    public PackagesCarResultsModule_ProvidePageUsableDataFactory(PackagesCarResultsModule packagesCarResultsModule) {
        this.module = packagesCarResultsModule;
    }

    public static PackagesCarResultsModule_ProvidePageUsableDataFactory create(PackagesCarResultsModule packagesCarResultsModule) {
        return new PackagesCarResultsModule_ProvidePageUsableDataFactory(packagesCarResultsModule);
    }

    public static PageUsableData providePageUsableData(PackagesCarResultsModule packagesCarResultsModule) {
        return (PageUsableData) C86010f.m270122e(packagesCarResultsModule.providePageUsableData());
    }

    @Override // xt3.InterfaceC83974a
    public PageUsableData get() {
        return providePageUsableData(this.module);
    }
}
