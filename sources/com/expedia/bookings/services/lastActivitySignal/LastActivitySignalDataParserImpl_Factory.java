package com.expedia.bookings.services.lastActivitySignal;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LastActivitySignalDataParserImpl_Factory implements InterfaceC86007c<LastActivitySignalDataParserImpl> {

    public static final class InstanceHolder {
        private static final LastActivitySignalDataParserImpl_Factory INSTANCE = new LastActivitySignalDataParserImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static LastActivitySignalDataParserImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LastActivitySignalDataParserImpl newInstance() {
        return new LastActivitySignalDataParserImpl();
    }

    @Override // xt3.InterfaceC83974a
    public LastActivitySignalDataParserImpl get() {
        return newInstance();
    }
}
