package com.expedia.productsearchresults.presentation.components.lodging;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LodgingListSearchResults_Factory implements InterfaceC86007c<LodgingListSearchResults> {
    private final InterfaceC83974a<LodgingListBaseDataProvider> lodgingListBaseDataProvider;
    private final InterfaceC83974a<LodgingListConfigProvider> lodgingListConfigProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public LodgingListSearchResults_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<LodgingListConfigProvider> interfaceC83974a2, InterfaceC83974a<LodgingListBaseDataProvider> interfaceC83974a3) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.lodgingListConfigProvider = interfaceC83974a2;
        this.lodgingListBaseDataProvider = interfaceC83974a3;
    }

    public static LodgingListSearchResults_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<LodgingListConfigProvider> interfaceC83974a2, InterfaceC83974a<LodgingListBaseDataProvider> interfaceC83974a3) {
        return new LodgingListSearchResults_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LodgingListSearchResults newInstance(TnLEvaluator tnLEvaluator, LodgingListConfigProvider lodgingListConfigProvider, LodgingListBaseDataProvider lodgingListBaseDataProvider) {
        return new LodgingListSearchResults(tnLEvaluator, lodgingListConfigProvider, lodgingListBaseDataProvider);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingListSearchResults get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.lodgingListConfigProvider.get(), this.lodgingListBaseDataProvider.get());
    }
}
