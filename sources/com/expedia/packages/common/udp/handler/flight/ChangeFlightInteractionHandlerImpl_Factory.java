package com.expedia.packages.common.udp.handler.flight;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ChangeFlightInteractionHandlerImpl_Factory implements InterfaceC86007c<ChangeFlightInteractionHandlerImpl> {

    public static final class InstanceHolder {
        private static final ChangeFlightInteractionHandlerImpl_Factory INSTANCE = new ChangeFlightInteractionHandlerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ChangeFlightInteractionHandlerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ChangeFlightInteractionHandlerImpl newInstance() {
        return new ChangeFlightInteractionHandlerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ChangeFlightInteractionHandlerImpl get() {
        return newInstance();
    }
}
