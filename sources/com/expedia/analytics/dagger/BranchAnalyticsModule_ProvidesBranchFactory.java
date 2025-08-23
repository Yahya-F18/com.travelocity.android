package com.expedia.analytics.dagger;

import android.content.Context;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import io.branch.referral.C35122c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchAnalyticsModule_ProvidesBranchFactory implements InterfaceC86007c<C35122c> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<String> keyProvider;
    private final BranchAnalyticsModule module;

    public BranchAnalyticsModule_ProvidesBranchFactory(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3) {
        this.module = branchAnalyticsModule;
        this.contextProvider = interfaceC83974a;
        this.keyProvider = interfaceC83974a2;
        this.duaidProvider = interfaceC83974a3;
    }

    public static BranchAnalyticsModule_ProvidesBranchFactory create(BranchAnalyticsModule branchAnalyticsModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3) {
        return new BranchAnalyticsModule_ProvidesBranchFactory(branchAnalyticsModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static C35122c providesBranch(BranchAnalyticsModule branchAnalyticsModule, Context context, String str, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return (C35122c) C86010f.m270122e(branchAnalyticsModule.providesBranch(context, str, deviceUserAgentIdProvider));
    }

    @Override // xt3.InterfaceC83974a
    public C35122c get() {
        return providesBranch(this.module, this.contextProvider.get(), this.keyProvider.get(), this.duaidProvider.get());
    }
}
