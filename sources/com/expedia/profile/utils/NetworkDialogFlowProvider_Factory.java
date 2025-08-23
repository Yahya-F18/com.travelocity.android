package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class NetworkDialogFlowProvider_Factory implements InterfaceC86007c<NetworkDialogFlowProvider> {

    public static final class InstanceHolder {
        private static final NetworkDialogFlowProvider_Factory INSTANCE = new NetworkDialogFlowProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static NetworkDialogFlowProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NetworkDialogFlowProvider newInstance() {
        return new NetworkDialogFlowProvider();
    }

    @Override // xt3.InterfaceC83974a
    public NetworkDialogFlowProvider get() {
        return newInstance();
    }
}
