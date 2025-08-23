package com.expedia.analytics.dagger;

import com.expedia.analytics.legacy.branch.BranchEventProvider;
import com.expedia.analytics.legacy.branch.BranchEventSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchAnalyticsModule_ProvidesBranchEventSourceFactory implements InterfaceC86007c<BranchEventSource> {
    private final BranchAnalyticsModule module;
    private final InterfaceC83974a<BranchEventProvider> providerProvider;

    public BranchAnalyticsModule_ProvidesBranchEventSourceFactory(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<BranchEventProvider> interfaceC83974a) {
        this.module = branchAnalyticsModule;
        this.providerProvider = interfaceC83974a;
    }

    public static BranchAnalyticsModule_ProvidesBranchEventSourceFactory create(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<BranchEventProvider> interfaceC83974a) {
        return new BranchAnalyticsModule_ProvidesBranchEventSourceFactory(branchAnalyticsModule, interfaceC83974a);
    }

    public static BranchEventSource providesBranchEventSource(BranchAnalyticsModule branchAnalyticsModule, BranchEventProvider branchEventProvider) {
        return (BranchEventSource) C86010f.m270122e(branchAnalyticsModule.providesBranchEventSource(branchEventProvider));
    }

    @Override // xt3.InterfaceC83974a
    public BranchEventSource get() {
        return providesBranchEventSource(this.module, this.providerProvider.get());
    }
}
