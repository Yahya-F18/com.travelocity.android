package com.expedia.util;

import android.content.Context;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.util.LinkProperties;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class BranchShareUtil_Factory implements InterfaceC86007c<BranchShareUtil> {
    private final InterfaceC83974a<BranchUniversalObject> branchUniversalObjectProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<LinkProperties> linkPropertiesProvider;

    public BranchShareUtil_Factory(InterfaceC83974a<LinkProperties> interfaceC83974a, InterfaceC83974a<BranchUniversalObject> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4) {
        this.linkPropertiesProvider = interfaceC83974a;
        this.branchUniversalObjectProvider = interfaceC83974a2;
        this.contextProvider = interfaceC83974a3;
        this.deviceUserAgentIdProvider = interfaceC83974a4;
    }

    public static BranchShareUtil_Factory create(InterfaceC83974a<LinkProperties> interfaceC83974a, InterfaceC83974a<BranchUniversalObject> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4) {
        return new BranchShareUtil_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static BranchShareUtil newInstance(InterfaceC83974a<LinkProperties> interfaceC83974a, InterfaceC83974a<BranchUniversalObject> interfaceC83974a2, Context context, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return new BranchShareUtil(interfaceC83974a, interfaceC83974a2, context, deviceUserAgentIdProvider);
    }

    @Override // xt3.InterfaceC83974a
    public BranchShareUtil get() {
        return newInstance(this.linkPropertiesProvider, this.branchUniversalObjectProvider, this.contextProvider.get(), this.deviceUserAgentIdProvider.get());
    }
}
