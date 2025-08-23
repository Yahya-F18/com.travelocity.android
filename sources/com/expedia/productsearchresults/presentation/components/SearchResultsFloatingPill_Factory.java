package com.expedia.productsearchresults.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchResultsFloatingPill_Factory implements InterfaceC86007c<SearchResultsFloatingPill> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SearchResultsFloatingPill_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static SearchResultsFloatingPill_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new SearchResultsFloatingPill_Factory(interfaceC83974a);
    }

    public static SearchResultsFloatingPill newInstance(TnLEvaluator tnLEvaluator) {
        return new SearchResultsFloatingPill(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SearchResultsFloatingPill get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
