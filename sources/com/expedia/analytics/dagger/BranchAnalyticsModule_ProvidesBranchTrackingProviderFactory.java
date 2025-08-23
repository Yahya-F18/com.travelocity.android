package com.expedia.analytics.dagger;

import com.expedia.analytics.legacy.branch.BranchTrackingProvider;
import com.expedia.analytics.legacy.branch.BranchTrackingProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchAnalyticsModule_ProvidesBranchTrackingProviderFactory implements InterfaceC86007c<BranchTrackingProvider> {
    private final InterfaceC83974a<BranchTrackingProviderImpl> implProvider;
    private final BranchAnalyticsModule module;

    public BranchAnalyticsModule_ProvidesBranchTrackingProviderFactory(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<BranchTrackingProviderImpl> interfaceC83974a) {
        this.module = branchAnalyticsModule;
        this.implProvider = interfaceC83974a;
    }

    public static BranchAnalyticsModule_ProvidesBranchTrackingProviderFactory create(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<BranchTrackingProviderImpl> interfaceC83974a) {
        return new BranchAnalyticsModule_ProvidesBranchTrackingProviderFactory(branchAnalyticsModule, interfaceC83974a);
    }

    public static BranchTrackingProvider providesBranchTrackingProvider(BranchAnalyticsModule branchAnalyticsModule, BranchTrackingProviderImpl branchTrackingProviderImpl) {
        return (BranchTrackingProvider) C86010f.m270122e(branchAnalyticsModule.providesBranchTrackingProvider(branchTrackingProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public BranchTrackingProvider get() {
        return providesBranchTrackingProvider(this.module, this.implProvider.get());
    }
}
