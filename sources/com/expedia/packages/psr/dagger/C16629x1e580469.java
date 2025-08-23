package com.expedia.packages.psr.dagger;

import com.expedia.packages.psr.sortAndFilter.tracking.PSRSortAndFilterTracking;
import com.expedia.packages.psr.sortAndFilter.tracking.PSRSortAndFilterTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.psr.dagger.PackagesSearchResultsFragmentModule_ProvidePSRSortAndFilterTrackingImpl$packages_releaseFactory */
/* loaded from: classes6.dex */
public final class C16629x1e580469 implements InterfaceC86007c<PSRSortAndFilterTracking> {
    private final InterfaceC83974a<PSRSortAndFilterTrackingImpl> implProvider;
    private final PackagesSearchResultsFragmentModule module;

    public C16629x1e580469(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRSortAndFilterTrackingImpl> interfaceC83974a) {
        this.module = packagesSearchResultsFragmentModule;
        this.implProvider = interfaceC83974a;
    }

    public static C16629x1e580469 create(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, InterfaceC83974a<PSRSortAndFilterTrackingImpl> interfaceC83974a) {
        return new C16629x1e580469(packagesSearchResultsFragmentModule, interfaceC83974a);
    }

    public static PSRSortAndFilterTracking providePSRSortAndFilterTrackingImpl$packages_release(PackagesSearchResultsFragmentModule packagesSearchResultsFragmentModule, PSRSortAndFilterTrackingImpl pSRSortAndFilterTrackingImpl) {
        return (PSRSortAndFilterTracking) C86010f.m270122e(packagesSearchResultsFragmentModule.providePSRSortAndFilterTrackingImpl$packages_release(pSRSortAndFilterTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PSRSortAndFilterTracking get() {
        return providePSRSortAndFilterTrackingImpl$packages_release(this.module, this.implProvider.get());
    }
}
