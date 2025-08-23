package com.expedia.packages.psr.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSearchResultsFragmentModule_ProvideDeviceIdStringFactory implements InterfaceC86007c<String> {
    private final PackagesSearchResultsFragmentModule module;

    public PackagesSearchResultsFragmentModule_ProvideDeviceIdStringFactory(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        this.module = packagesSearchResultsFragmentModule;
    }

    public static PackagesSearchResultsFragmentModule_ProvideDeviceIdStringFactory create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return new PackagesSearchResultsFragmentModule_ProvideDeviceIdStringFactory(packagesSearchResultsFragmentModule);
    }

    public static String provideDeviceIdString(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule) {
        return (String) C86010f.m270122e(packagesSearchResultsFragmentModule.provideDeviceIdString());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideDeviceIdString(this.module);
    }
}
