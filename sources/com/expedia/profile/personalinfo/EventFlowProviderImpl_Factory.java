package com.expedia.profile.personalinfo;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EventFlowProviderImpl_Factory implements InterfaceC86007c<EventFlowProviderImpl> {

    public static final class InstanceHolder {
        private static final EventFlowProviderImpl_Factory INSTANCE = new EventFlowProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static EventFlowProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EventFlowProviderImpl newInstance() {
        return new EventFlowProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public EventFlowProviderImpl get() {
        return newInstance();
    }
}
