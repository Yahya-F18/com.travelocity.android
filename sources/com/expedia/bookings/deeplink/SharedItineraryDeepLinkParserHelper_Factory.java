package com.expedia.bookings.deeplink;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SharedItineraryDeepLinkParserHelper_Factory implements InterfaceC86007c<SharedItineraryDeepLinkParserHelper> {

    public static final class InstanceHolder {
        private static final SharedItineraryDeepLinkParserHelper_Factory INSTANCE = new SharedItineraryDeepLinkParserHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static SharedItineraryDeepLinkParserHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SharedItineraryDeepLinkParserHelper newInstance() {
        return new SharedItineraryDeepLinkParserHelper();
    }

    @Override // xt3.InterfaceC83974a
    public SharedItineraryDeepLinkParserHelper get() {
        return newInstance();
    }
}
