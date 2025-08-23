package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.search.shared.PSRSortAndFilterSharedStateHandler;
import com.expedia.packages.psr.search.shared.PSRSortAndFilterSharedStateHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePackagesSearchResultsFragmentSharedStateHandlerFactory */
/* loaded from: classes6.dex */
public final class C16638x3b4b227a implements InterfaceC86007c<PSRSortAndFilterSharedStateHandler> {
    private final InterfaceC83974a<PSRSortAndFilterSharedStateHandlerImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16638x3b4b227a(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRSortAndFilterSharedStateHandlerImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16638x3b4b227a create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRSortAndFilterSharedStateHandlerImpl> interfaceC83974a) {
        return new C16638x3b4b227a(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PSRSortAndFilterSharedStateHandler providePackagesSearchResultsFragmentSharedStateHandler(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PSRSortAndFilterSharedStateHandlerImpl pSRSortAndFilterSharedStateHandlerImpl) {
        return (PSRSortAndFilterSharedStateHandler) C86010f.m270122e(packagesSearchResultsFragmentModule.providePackagesSearchResultsFragmentSharedStateHandler(pSRSortAndFilterSharedStateHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PSRSortAndFilterSharedStateHandler get() {
        return providePackagesSearchResultsFragmentSharedStateHandler(this.module, this.implProvider.get());
    }
}
