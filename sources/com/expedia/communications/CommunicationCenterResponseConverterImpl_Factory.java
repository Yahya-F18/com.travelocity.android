package com.expedia.communications;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterResponseConverterImpl_Factory implements InterfaceC86007c<CommunicationCenterResponseConverterImpl> {

    public static final class InstanceHolder {
        private static final CommunicationCenterResponseConverterImpl_Factory INSTANCE = new CommunicationCenterResponseConverterImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static CommunicationCenterResponseConverterImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CommunicationCenterResponseConverterImpl newInstance() {
        return new CommunicationCenterResponseConverterImpl();
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterResponseConverterImpl get() {
        return newInstance();
    }
}
