package com.expedia.analytics.dagger;

import com.expedia.analytics.legacy.branch.BranchProxy;
import com.expedia.analytics.legacy.branch.data.BranchProxyImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchAnalyticsModule_ProvidesBranchProxyFactory implements InterfaceC86007c<BranchProxy> {
    private final InterfaceC83974a<BranchProxyImpl> branchProxyProvider;
    private final BranchAnalyticsModule module;

    public BranchAnalyticsModule_ProvidesBranchProxyFactory(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<BranchProxyImpl> interfaceC83974a) {
        this.module = branchAnalyticsModule;
        this.branchProxyProvider = interfaceC83974a;
    }

    public static BranchAnalyticsModule_ProvidesBranchProxyFactory create(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<BranchProxyImpl> interfaceC83974a) {
        return new BranchAnalyticsModule_ProvidesBranchProxyFactory(branchAnalyticsModule, interfaceC83974a);
    }

    public static BranchProxy providesBranchProxy(BranchAnalyticsModule branchAnalyticsModule, BranchProxyImpl branchProxyImpl) {
        return (BranchProxy) C86010f.m270122e(branchAnalyticsModule.providesBranchProxy(branchProxyImpl));
    }

    @Override // xt3.InterfaceC83974a
    public BranchProxy get() {
        return providesBranchProxy(this.module, this.branchProxyProvider.get());
    }
}
