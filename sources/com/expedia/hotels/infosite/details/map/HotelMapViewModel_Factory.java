package com.expedia.hotels.infosite.details.map;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.androidcommon.utils.fetchresource.FetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.hotels.tracking.HotelTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelMapViewModel_Factory implements InterfaceC86007c<HotelMapViewModel> {
    private final InterfaceC83974a<DeviceTypeProvider> deviceTypeProvider;
    private final InterfaceC83974a<FetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<HotelTracking> hotelTrackingProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<IPOSInfoProvider> posInfoProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<SearchSuggestionRepository> searchSuggestionRepositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public HotelMapViewModel_Factory(InterfaceC83974a<HotelTracking> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<FetchResources> interfaceC83974a4, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a5, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a6, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a9) {
        this.hotelTrackingProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.fetchResourcesProvider = interfaceC83974a4;
        this.posInfoProvider = interfaceC83974a5;
        this.searchSuggestionRepositoryProvider = interfaceC83974a6;
        this.productFlavourFeatureConfigProvider = interfaceC83974a7;
        this.tnlEvaluatorProvider = interfaceC83974a8;
        this.deviceTypeProvider = interfaceC83974a9;
    }

    public static HotelMapViewModel_Factory create(InterfaceC83974a<HotelTracking> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<FetchResources> interfaceC83974a4, InterfaceC83974a<IPOSInfoProvider> interfaceC83974a5, InterfaceC83974a<SearchSuggestionRepository> interfaceC83974a6, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8, InterfaceC83974a<DeviceTypeProvider> interfaceC83974a9) {
        return new HotelMapViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static HotelMapViewModel newInstance(HotelTracking hotelTracking, StringSource stringSource, PointOfSaleSource pointOfSaleSource, FetchResources fetchResources, IPOSInfoProvider iPOSInfoProvider, SearchSuggestionRepository searchSuggestionRepository, ProductFlavourFeatureConfig productFlavourFeatureConfig, TnLEvaluator tnLEvaluator, DeviceTypeProvider deviceTypeProvider) {
        return new HotelMapViewModel(hotelTracking, stringSource, pointOfSaleSource, fetchResources, iPOSInfoProvider, searchSuggestionRepository, productFlavourFeatureConfig, tnLEvaluator, deviceTypeProvider);
    }

    @Override // xt3.InterfaceC83974a
    public HotelMapViewModel get() {
        return newInstance(this.hotelTrackingProvider.get(), this.stringSourceProvider.get(), this.pointOfSaleSourceProvider.get(), this.fetchResourcesProvider.get(), this.posInfoProvider.get(), this.searchSuggestionRepositoryProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.tnlEvaluatorProvider.get(), this.deviceTypeProvider.get());
    }
}
