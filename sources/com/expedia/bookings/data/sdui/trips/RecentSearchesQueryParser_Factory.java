package com.expedia.bookings.data.sdui.trips;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RecentSearchesQueryParser_Factory implements InterfaceC86007c<RecentSearchesQueryParser> {
    private final InterfaceC83974a<SDUITripsRecentSearchesFactory> recentSearchesFactoryProvider;

    public RecentSearchesQueryParser_Factory(InterfaceC83974a<SDUITripsRecentSearchesFactory> interfaceC83974a) {
        this.recentSearchesFactoryProvider = interfaceC83974a;
    }

    public static RecentSearchesQueryParser_Factory create(InterfaceC83974a<SDUITripsRecentSearchesFactory> interfaceC83974a) {
        return new RecentSearchesQueryParser_Factory(interfaceC83974a);
    }

    public static RecentSearchesQueryParser newInstance(SDUITripsRecentSearchesFactory sDUITripsRecentSearchesFactory) {
        return new RecentSearchesQueryParser(sDUITripsRecentSearchesFactory);
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchesQueryParser get() {
        return newInstance(this.recentSearchesFactoryProvider.get());
    }
}
