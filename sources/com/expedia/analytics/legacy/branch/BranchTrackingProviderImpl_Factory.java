package com.expedia.analytics.legacy.branch;

import android.content.Context;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import io.branch.referral.C35122c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchTrackingProviderImpl_Factory implements InterfaceC86007c<BranchTrackingProviderImpl> {
    private final InterfaceC83974a<C35122c> branchProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<UserState> userStateManagerProvider;

    public BranchTrackingProviderImpl_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<C35122c> interfaceC83974a4) {
        this.contextProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.deviceUserAgentIdProvider = interfaceC83974a3;
        this.branchProvider = interfaceC83974a4;
    }

    public static BranchTrackingProviderImpl_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<C35122c> interfaceC83974a4) {
        return new BranchTrackingProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static BranchTrackingProviderImpl newInstance(Context context, UserState userState, DeviceUserAgentIdProvider deviceUserAgentIdProvider, C35122c c35122c) {
        return new BranchTrackingProviderImpl(context, userState, deviceUserAgentIdProvider, c35122c);
    }

    @Override // xt3.InterfaceC83974a
    public BranchTrackingProviderImpl get() {
        return newInstance(this.contextProvider.get(), this.userStateManagerProvider.get(), this.deviceUserAgentIdProvider.get(), this.branchProvider.get());
    }
}
