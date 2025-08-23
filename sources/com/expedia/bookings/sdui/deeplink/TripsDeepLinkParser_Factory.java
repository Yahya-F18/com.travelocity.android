package com.expedia.bookings.sdui.deeplink;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsDeepLinkParser_Factory implements InterfaceC86007c<TripsDeepLinkParser> {
    private final InterfaceC83974a<TripsDeepLinkFactory> deepLinkFactoryProvider;

    public TripsDeepLinkParser_Factory(InterfaceC83974a<TripsDeepLinkFactory> interfaceC83974a) {
        this.deepLinkFactoryProvider = interfaceC83974a;
    }

    public static TripsDeepLinkParser_Factory create(InterfaceC83974a<TripsDeepLinkFactory> interfaceC83974a) {
        return new TripsDeepLinkParser_Factory(interfaceC83974a);
    }

    public static TripsDeepLinkParser newInstance(TripsDeepLinkFactory tripsDeepLinkFactory) {
        return new TripsDeepLinkParser(tripsDeepLinkFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsDeepLinkParser get() {
        return newInstance(this.deepLinkFactoryProvider.get());
    }
}
