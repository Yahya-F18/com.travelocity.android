package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RecentSearchesCarouselDataParserImpl_Factory implements InterfaceC86007c<RecentSearchesCarouselDataParserImpl> {
    private final InterfaceC83974a<SDUITripsRecentSearchesCarouselFactory> recentSearchesCarouselFactoryProvider;

    public RecentSearchesCarouselDataParserImpl_Factory(InterfaceC83974a<SDUITripsRecentSearchesCarouselFactory> interfaceC83974a) {
        this.recentSearchesCarouselFactoryProvider = interfaceC83974a;
    }

    public static RecentSearchesCarouselDataParserImpl_Factory create(InterfaceC83974a<SDUITripsRecentSearchesCarouselFactory> interfaceC83974a) {
        return new RecentSearchesCarouselDataParserImpl_Factory(interfaceC83974a);
    }

    public static RecentSearchesCarouselDataParserImpl newInstance(SDUITripsRecentSearchesCarouselFactory sDUITripsRecentSearchesCarouselFactory) {
        return new RecentSearchesCarouselDataParserImpl(sDUITripsRecentSearchesCarouselFactory);
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchesCarouselDataParserImpl get() {
        return newInstance(this.recentSearchesCarouselFactoryProvider.get());
    }
}
