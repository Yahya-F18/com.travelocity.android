package com.expedia.bookings.androidcommon.composer;

import com.expedia.bookings.data.sdui.trips.TripsSlimCardSubTextFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class RecentSearchesCarouselBlockComposer_Factory implements InterfaceC86007c<RecentSearchesCarouselBlockComposer> {
    private final InterfaceC83974a<TripsSlimCardSubTextFactory> tripsSlimCardSubTextFactoryProvider;

    public RecentSearchesCarouselBlockComposer_Factory(InterfaceC83974a<TripsSlimCardSubTextFactory> interfaceC83974a) {
        this.tripsSlimCardSubTextFactoryProvider = interfaceC83974a;
    }

    public static RecentSearchesCarouselBlockComposer_Factory create(InterfaceC83974a<TripsSlimCardSubTextFactory> interfaceC83974a) {
        return new RecentSearchesCarouselBlockComposer_Factory(interfaceC83974a);
    }

    public static RecentSearchesCarouselBlockComposer newInstance(TripsSlimCardSubTextFactory tripsSlimCardSubTextFactory) {
        return new RecentSearchesCarouselBlockComposer(tripsSlimCardSubTextFactory);
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchesCarouselBlockComposer get() {
        return newInstance(this.tripsSlimCardSubTextFactoryProvider.get());
    }
}
