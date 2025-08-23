package com.expedia.hotels.searchresults.helpers;

import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.hotels.search.tracking.HotelSearchTrackingDataBuilder;
import com.expedia.hotels.tracking.HotelTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SearchTrackingHelper_Factory implements InterfaceC86007c<SearchTrackingHelper> {
    private final InterfaceC83974a<CarnivalTracking> carnivalTrackingProvider;
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;
    private final InterfaceC83974a<HotelSearchTrackingDataBuilder> searchTrackingBuilderProvider;

    public SearchTrackingHelper_Factory(InterfaceC83974a<HotelSearchTrackingDataBuilder> interfaceC83974a, InterfaceC83974a<CarnivalTracking> interfaceC83974a2, InterfaceC83974a<HotelTracking> interfaceC83974a3) {
        this.searchTrackingBuilderProvider = interfaceC83974a;
        this.carnivalTrackingProvider = interfaceC83974a2;
        this.hotelTrackingProvider = interfaceC83974a3;
    }

    public static SearchTrackingHelper_Factory create(InterfaceC83974a<HotelSearchTrackingDataBuilder> interfaceC83974a, InterfaceC83974a<CarnivalTracking> interfaceC83974a2, InterfaceC83974a<HotelTracking> interfaceC83974a3) {
        return new SearchTrackingHelper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SearchTrackingHelper newInstance(HotelSearchTrackingDataBuilder hotelSearchTrackingDataBuilder, CarnivalTracking carnivalTracking, HotelTracking hotelTracking) {
        return new SearchTrackingHelper(hotelSearchTrackingDataBuilder, carnivalTracking, hotelTracking);
    }

    @Override // xt3.InterfaceC83974a
    public SearchTrackingHelper get() {
        return newInstance(this.searchTrackingBuilderProvider.get(), this.carnivalTrackingProvider.get(), this.hotelTrackingProvider.get());
    }
}
