package com.expedia.productsearchresults.presentation.components.lodging;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.data.hotels.SearchFormHelperAdapter;
import tz2.InterfaceC74589u;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LodgingSearchFormPlayback_Factory implements InterfaceC86007c<LodgingSearchFormPlayback> {
    private final InterfaceC83974a<ProductFlavourFeatureConfig> flavourFeatureConfigProvider;
    private final InterfaceC83974a<SearchFormHelperAdapter> searchFormAdapterProvider;
    private final InterfaceC83974a<InterfaceC74589u> telemetryProvider;

    public LodgingSearchFormPlayback_Factory(InterfaceC83974a<InterfaceC74589u> interfaceC83974a, InterfaceC83974a<SearchFormHelperAdapter> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3) {
        this.telemetryProvider = interfaceC83974a;
        this.searchFormAdapterProvider = interfaceC83974a2;
        this.flavourFeatureConfigProvider = interfaceC83974a3;
    }

    public static LodgingSearchFormPlayback_Factory create(InterfaceC83974a<InterfaceC74589u> interfaceC83974a, InterfaceC83974a<SearchFormHelperAdapter> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3) {
        return new LodgingSearchFormPlayback_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LodgingSearchFormPlayback newInstance(InterfaceC74589u interfaceC74589u, SearchFormHelperAdapter searchFormHelperAdapter, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new LodgingSearchFormPlayback(interfaceC74589u, searchFormHelperAdapter, productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingSearchFormPlayback get() {
        return newInstance(this.telemetryProvider.get(), this.searchFormAdapterProvider.get(), this.flavourFeatureConfigProvider.get());
    }
}
