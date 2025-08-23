package com.expedia.analytics.dagger;

import com.expedia.analytics.legacy.branch.BranchAnalyticsDataProvider;
import com.expedia.bookings.androidcommon.utils.BranchNameSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchAnalyticsModule_ProvidesBranchNameSourceFactory implements InterfaceC86007c<BranchNameSource> {
    private final InterfaceC83974a<BranchAnalyticsDataProvider> implProvider;
    private final BranchAnalyticsModule module;

    public BranchAnalyticsModule_ProvidesBranchNameSourceFactory(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<BranchAnalyticsDataProvider> interfaceC83974a) {
        this.module = branchAnalyticsModule;
        this.implProvider = interfaceC83974a;
    }

    public static BranchAnalyticsModule_ProvidesBranchNameSourceFactory create(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<BranchAnalyticsDataProvider> interfaceC83974a) {
        return new BranchAnalyticsModule_ProvidesBranchNameSourceFactory(branchAnalyticsModule, interfaceC83974a);
    }

    public static BranchNameSource providesBranchNameSource(BranchAnalyticsModule branchAnalyticsModule, BranchAnalyticsDataProvider branchAnalyticsDataProvider) {
        return (BranchNameSource) C86010f.m270122e(branchAnalyticsModule.providesBranchNameSource(branchAnalyticsDataProvider));
    }

    @Override // xt3.InterfaceC83974a
    public BranchNameSource get() {
        return providesBranchNameSource(this.module, this.implProvider.get());
    }
}
