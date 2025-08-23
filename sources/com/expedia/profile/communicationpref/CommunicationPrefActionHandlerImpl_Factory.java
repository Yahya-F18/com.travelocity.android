package com.expedia.profile.communicationpref;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CommunicationPrefActionHandlerImpl_Factory implements InterfaceC86007c<CommunicationPrefActionHandlerImpl> {

    public static final class InstanceHolder {
        private static final CommunicationPrefActionHandlerImpl_Factory INSTANCE = new CommunicationPrefActionHandlerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static CommunicationPrefActionHandlerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CommunicationPrefActionHandlerImpl newInstance() {
        return new CommunicationPrefActionHandlerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationPrefActionHandlerImpl get() {
        return newInstance();
    }
}
