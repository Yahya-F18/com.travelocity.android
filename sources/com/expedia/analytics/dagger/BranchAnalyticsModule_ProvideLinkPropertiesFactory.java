package com.expedia.analytics.dagger;

import io.branch.referral.util.LinkProperties;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchAnalyticsModule_ProvideLinkPropertiesFactory implements InterfaceC86007c<LinkProperties> {
    private final BranchAnalyticsModule module;

    public BranchAnalyticsModule_ProvideLinkPropertiesFactory(BranchAnalyticsModule branchAnalyticsModule) {
        this.module = branchAnalyticsModule;
    }

    public static BranchAnalyticsModule_ProvideLinkPropertiesFactory create(BranchAnalyticsModule branchAnalyticsModule) {
        return new BranchAnalyticsModule_ProvideLinkPropertiesFactory(branchAnalyticsModule);
    }

    public static LinkProperties provideLinkProperties(BranchAnalyticsModule branchAnalyticsModule) {
        return (LinkProperties) C86010f.m270122e(branchAnalyticsModule.provideLinkProperties());
    }

    @Override // xt3.InterfaceC83974a
    public LinkProperties get() {
        return provideLinkProperties(this.module);
    }
}
