package com.expedia.analytics.dagger;

import com.expedia.analytics.legacy.branch.data.BranchLoggingHelper;
import com.expedia.analytics.legacy.branch.data.BranchLoggingHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchAnalyticsModule_ProvideBranchLoggingFactory implements InterfaceC86007c<BranchLoggingHelper> {
    private final InterfaceC83974a<BranchLoggingHelperImpl> implProvider;
    private final BranchAnalyticsModule module;

    public BranchAnalyticsModule_ProvideBranchLoggingFactory(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<BranchLoggingHelperImpl> interfaceC83974a) {
        this.module = branchAnalyticsModule;
        this.implProvider = interfaceC83974a;
    }

    public static BranchAnalyticsModule_ProvideBranchLoggingFactory create(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<BranchLoggingHelperImpl> interfaceC83974a) {
        return new BranchAnalyticsModule_ProvideBranchLoggingFactory(branchAnalyticsModule, interfaceC83974a);
    }

    public static BranchLoggingHelper provideBranchLogging(BranchAnalyticsModule branchAnalyticsModule, BranchLoggingHelperImpl branchLoggingHelperImpl) {
        return (BranchLoggingHelper) C86010f.m270122e(branchAnalyticsModule.provideBranchLogging(branchLoggingHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public BranchLoggingHelper get() {
        return provideBranchLogging(this.module, this.implProvider.get());
    }
}
