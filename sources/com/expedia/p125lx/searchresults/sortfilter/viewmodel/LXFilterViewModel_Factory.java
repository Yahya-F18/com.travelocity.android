package com.expedia.p125lx.searchresults.sortfilter.viewmodel;

import com.expedia.bookings.androidcommon.filters.adapter.CompositeFilterAdapter;
import com.expedia.p125lx.mapper.LXResultsMapper;
import com.expedia.p125lx.tracking.LXFilterTrackingSource;
import p813zj.ShoppingSortAndFilters;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LXFilterViewModel_Factory implements InterfaceC86007c<LXFilterViewModel> {
    private final InterfaceC83974a<LXFilterTrackingSource> filterTrackingProvider;
    private final InterfaceC83974a<LXResultsMapper> resultsMapperProvider;
    private final InterfaceC83974a<CompositeFilterAdapter<ShoppingSortAndFilters>> shoppingCompositeFilterAdapterProvider;

    public LXFilterViewModel_Factory(InterfaceC83974a<LXResultsMapper> interfaceC83974a, InterfaceC83974a<LXFilterTrackingSource> interfaceC83974a2, InterfaceC83974a<CompositeFilterAdapter<ShoppingSortAndFilters>> interfaceC83974a3) {
        this.resultsMapperProvider = interfaceC83974a;
        this.filterTrackingProvider = interfaceC83974a2;
        this.shoppingCompositeFilterAdapterProvider = interfaceC83974a3;
    }

    public static LXFilterViewModel_Factory create(InterfaceC83974a<LXResultsMapper> interfaceC83974a, InterfaceC83974a<LXFilterTrackingSource> interfaceC83974a2, InterfaceC83974a<CompositeFilterAdapter<ShoppingSortAndFilters>> interfaceC83974a3) {
        return new LXFilterViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LXFilterViewModel newInstance(LXResultsMapper lXResultsMapper, LXFilterTrackingSource lXFilterTrackingSource, CompositeFilterAdapter<ShoppingSortAndFilters> compositeFilterAdapter) {
        return new LXFilterViewModel(lXResultsMapper, lXFilterTrackingSource, compositeFilterAdapter);
    }

    @Override // xt3.InterfaceC83974a
    public LXFilterViewModel get() {
        return newInstance(this.resultsMapperProvider.get(), this.filterTrackingProvider.get(), this.shoppingCompositeFilterAdapterProvider.get());
    }
}
