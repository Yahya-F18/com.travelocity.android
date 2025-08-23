package com.expedia.p125lx.searchresults.sortfilter.sharedui;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.p125lx.mapper.LXResultsMapper;
import com.expedia.p125lx.tracking.LXFilterTrackingSource;
import tz2.InterfaceC74591w;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LXSortAndFilterSharedUIViewModel_Factory implements InterfaceC86007c<LXSortAndFilterSharedUIViewModel> {
    private final InterfaceC83974a<LXFilterTrackingSource> filterTrackingProvider;
    private final InterfaceC83974a<LXResultsMapper> resultsMapperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<InterfaceC74591w> trackingProvider;

    public LXSortAndFilterSharedUIViewModel_Factory(InterfaceC83974a<LXResultsMapper> interfaceC83974a, InterfaceC83974a<LXFilterTrackingSource> interfaceC83974a2, InterfaceC83974a<InterfaceC74591w> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.resultsMapperProvider = interfaceC83974a;
        this.filterTrackingProvider = interfaceC83974a2;
        this.trackingProvider = interfaceC83974a3;
        this.tnlEvaluatorProvider = interfaceC83974a4;
    }

    public static LXSortAndFilterSharedUIViewModel_Factory create(InterfaceC83974a<LXResultsMapper> interfaceC83974a, InterfaceC83974a<LXFilterTrackingSource> interfaceC83974a2, InterfaceC83974a<InterfaceC74591w> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new LXSortAndFilterSharedUIViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static LXSortAndFilterSharedUIViewModel newInstance(LXResultsMapper lXResultsMapper, LXFilterTrackingSource lXFilterTrackingSource, InterfaceC74591w interfaceC74591w, TnLEvaluator tnLEvaluator) {
        return new LXSortAndFilterSharedUIViewModel(lXResultsMapper, lXFilterTrackingSource, interfaceC74591w, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public LXSortAndFilterSharedUIViewModel get() {
        return newInstance(this.resultsMapperProvider.get(), this.filterTrackingProvider.get(), this.trackingProvider.get(), this.tnlEvaluatorProvider.get());
    }
}
