package com.expedia.packages.psr.dagger;

import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.packages.psr.common.tracking.PackagesSearchResultsExtensionProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvideExtensionProviderFactory */
/* loaded from: classes6.dex */
public final class C16609x766d3b59 implements InterfaceC86007c<ExtensionProvider> {
    private final InterfaceC83974a<PackagesSearchResultsExtensionProviderImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16609x766d3b59(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackagesSearchResultsExtensionProviderImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16609x766d3b59 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PackagesSearchResultsExtensionProviderImpl> interfaceC83974a) {
        return new C16609x766d3b59(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static ExtensionProvider provideExtensionProvider(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PackagesSearchResultsExtensionProviderImpl packagesSearchResultsExtensionProviderImpl) {
        return (ExtensionProvider) C86010f.m270122e(packagesSearchResultsFragmentModule.provideExtensionProvider(packagesSearchResultsExtensionProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ExtensionProvider get() {
        return provideExtensionProvider(this.module, this.implProvider.get());
    }
}
