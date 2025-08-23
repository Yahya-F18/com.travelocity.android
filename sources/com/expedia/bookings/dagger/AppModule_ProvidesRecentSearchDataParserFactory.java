package com.expedia.bookings.dagger;

import com.expedia.bookings.data.sdui.trips.RecentSearchesCarouselDataParser;
import com.expedia.bookings.data.sdui.trips.RecentSearchesCarouselDataParserImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesRecentSearchDataParserFactory implements InterfaceC86007c<RecentSearchesCarouselDataParser> {
    private final InterfaceC83974a<RecentSearchesCarouselDataParserImpl> implProvider;

    public AppModule_ProvidesRecentSearchDataParserFactory(InterfaceC83974a<RecentSearchesCarouselDataParserImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesRecentSearchDataParserFactory create(InterfaceC83974a<RecentSearchesCarouselDataParserImpl> interfaceC83974a) {
        return new AppModule_ProvidesRecentSearchDataParserFactory(interfaceC83974a);
    }

    public static RecentSearchesCarouselDataParser providesRecentSearchDataParser(RecentSearchesCarouselDataParserImpl recentSearchesCarouselDataParserImpl) {
        return (RecentSearchesCarouselDataParser) C86010f.m270122e(AppModule.INSTANCE.providesRecentSearchDataParser(recentSearchesCarouselDataParserImpl));
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchesCarouselDataParser get() {
        return providesRecentSearchDataParser(this.implProvider.get());
    }
}
