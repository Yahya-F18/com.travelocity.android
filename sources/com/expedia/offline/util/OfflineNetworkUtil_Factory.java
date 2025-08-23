package com.expedia.offline.util;

import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class OfflineNetworkUtil_Factory implements InterfaceC86007c<OfflineNetworkUtil> {
    private final InterfaceC83974a<NetworkUtil> networkUtilProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public OfflineNetworkUtil_Factory(InterfaceC83974a<NetworkUtil> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.networkUtilProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static OfflineNetworkUtil_Factory create(InterfaceC83974a<NetworkUtil> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new OfflineNetworkUtil_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static OfflineNetworkUtil newInstance(NetworkUtil networkUtil, TnLEvaluator tnLEvaluator) {
        return new OfflineNetworkUtil(networkUtil, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public OfflineNetworkUtil get() {
        return newInstance(this.networkUtilProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
