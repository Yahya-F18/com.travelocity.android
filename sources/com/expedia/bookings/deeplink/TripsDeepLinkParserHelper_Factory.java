package com.expedia.bookings.deeplink;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsDeepLinkParserHelper_Factory implements InterfaceC86007c<TripsDeepLinkParserHelper> {

    public static final class InstanceHolder {
        private static final TripsDeepLinkParserHelper_Factory INSTANCE = new TripsDeepLinkParserHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsDeepLinkParserHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsDeepLinkParserHelper newInstance() {
        return new TripsDeepLinkParserHelper();
    }

    @Override // xt3.InterfaceC83974a
    public TripsDeepLinkParserHelper get() {
        return newInstance();
    }
}
