package com.expedia.bookings.notification;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsDeepLinkGenerator_Factory implements InterfaceC86007c<TripsDeepLinkGenerator> {
    private final InterfaceC83974a<String> schemeProvider;

    public TripsDeepLinkGenerator_Factory(InterfaceC83974a<String> interfaceC83974a) {
        this.schemeProvider = interfaceC83974a;
    }

    public static TripsDeepLinkGenerator_Factory create(InterfaceC83974a<String> interfaceC83974a) {
        return new TripsDeepLinkGenerator_Factory(interfaceC83974a);
    }

    public static TripsDeepLinkGenerator newInstance(String str) {
        return new TripsDeepLinkGenerator(str);
    }

    @Override // xt3.InterfaceC83974a
    public TripsDeepLinkGenerator get() {
        return newInstance(this.schemeProvider.get());
    }
}
