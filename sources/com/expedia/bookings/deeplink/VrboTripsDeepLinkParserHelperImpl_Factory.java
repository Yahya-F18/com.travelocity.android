package com.expedia.bookings.deeplink;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class VrboTripsDeepLinkParserHelperImpl_Factory implements InterfaceC86007c<VrboTripsDeepLinkParserHelperImpl> {

    public static final class InstanceHolder {
        private static final VrboTripsDeepLinkParserHelperImpl_Factory INSTANCE = new VrboTripsDeepLinkParserHelperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static VrboTripsDeepLinkParserHelperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static VrboTripsDeepLinkParserHelperImpl newInstance() {
        return new VrboTripsDeepLinkParserHelperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public VrboTripsDeepLinkParserHelperImpl get() {
        return newInstance();
    }
}
