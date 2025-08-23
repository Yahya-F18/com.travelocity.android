package com.expedia.analytics.dagger;

import io.branch.indexing.BranchUniversalObject;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchAnalyticsModule_ProvideBranchUniversalObjectFactory implements InterfaceC86007c<BranchUniversalObject> {
    private final BranchAnalyticsModule module;

    public BranchAnalyticsModule_ProvideBranchUniversalObjectFactory(BranchAnalyticsModule branchAnalyticsModule) {
        this.module = branchAnalyticsModule;
    }

    public static BranchAnalyticsModule_ProvideBranchUniversalObjectFactory create(BranchAnalyticsModule branchAnalyticsModule) {
        return new BranchAnalyticsModule_ProvideBranchUniversalObjectFactory(branchAnalyticsModule);
    }

    public static BranchUniversalObject provideBranchUniversalObject(BranchAnalyticsModule branchAnalyticsModule) {
        return (BranchUniversalObject) C86010f.m270122e(branchAnalyticsModule.provideBranchUniversalObject());
    }

    @Override // xt3.InterfaceC83974a
    public BranchUniversalObject get() {
        return provideBranchUniversalObject(this.module);
    }
}
