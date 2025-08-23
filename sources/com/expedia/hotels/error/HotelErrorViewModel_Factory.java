package com.expedia.hotels.error;

import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.hotels.tracking.HotelErrorTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelErrorViewModel_Factory implements InterfaceC86007c<HotelErrorViewModel> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<HotelErrorTracking> errorTrackingProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public HotelErrorViewModel_Factory(InterfaceC83974a<HotelErrorTracking> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<BrandNameSource> interfaceC83974a3, InterfaceC83974a<IFetchResources> interfaceC83974a4, InterfaceC83974a<BuildConfigProvider> interfaceC83974a5) {
        this.errorTrackingProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.brandNameSourceProvider = interfaceC83974a3;
        this.fetchResourcesProvider = interfaceC83974a4;
        this.buildConfigProvider = interfaceC83974a5;
    }

    public static HotelErrorViewModel_Factory create(InterfaceC83974a<HotelErrorTracking> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<BrandNameSource> interfaceC83974a3, InterfaceC83974a<IFetchResources> interfaceC83974a4, InterfaceC83974a<BuildConfigProvider> interfaceC83974a5) {
        return new HotelErrorViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static HotelErrorViewModel newInstance(HotelErrorTracking hotelErrorTracking, StringSource stringSource, BrandNameSource brandNameSource, IFetchResources iFetchResources, BuildConfigProvider buildConfigProvider) {
        return new HotelErrorViewModel(hotelErrorTracking, stringSource, brandNameSource, iFetchResources, buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public HotelErrorViewModel get() {
        return newInstance(this.errorTrackingProvider.get(), this.stringSourceProvider.get(), this.brandNameSourceProvider.get(), this.fetchResourcesProvider.get(), this.buildConfigProvider.get());
    }
}
