package com.expedia.communications.util;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterChannelImpl_Factory implements InterfaceC86007c<CommunicationCenterChannelImpl> {

    public static final class InstanceHolder {
        private static final CommunicationCenterChannelImpl_Factory INSTANCE = new CommunicationCenterChannelImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static CommunicationCenterChannelImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CommunicationCenterChannelImpl newInstance() {
        return new CommunicationCenterChannelImpl();
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterChannelImpl get() {
        return newInstance();
    }
}
