package com.expedia.analytics.legacy.branch;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchAnalyticsDataProvider_Factory implements InterfaceC86007c<BranchAnalyticsDataProvider> {
    private final InterfaceC83974a<String> brandProvider;

    public BranchAnalyticsDataProvider_Factory(InterfaceC83974a<String> interfaceC83974a) {
        this.brandProvider = interfaceC83974a;
    }

    public static BranchAnalyticsDataProvider_Factory create(InterfaceC83974a<String> interfaceC83974a) {
        return new BranchAnalyticsDataProvider_Factory(interfaceC83974a);
    }

    public static BranchAnalyticsDataProvider newInstance(String str) {
        return new BranchAnalyticsDataProvider(str);
    }

    @Override // xt3.InterfaceC83974a
    public BranchAnalyticsDataProvider get() {
        return newInstance(this.brandProvider.get());
    }
}
