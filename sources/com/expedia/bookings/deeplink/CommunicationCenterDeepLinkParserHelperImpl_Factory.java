package com.expedia.bookings.deeplink;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CommunicationCenterDeepLinkParserHelperImpl_Factory implements InterfaceC86007c<CommunicationCenterDeepLinkParserHelperImpl> {

    public static final class InstanceHolder {
        private static final CommunicationCenterDeepLinkParserHelperImpl_Factory INSTANCE = new CommunicationCenterDeepLinkParserHelperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static CommunicationCenterDeepLinkParserHelperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CommunicationCenterDeepLinkParserHelperImpl newInstance() {
        return new CommunicationCenterDeepLinkParserHelperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterDeepLinkParserHelperImpl get() {
        return newInstance();
    }
}
