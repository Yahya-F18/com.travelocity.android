package com.expedia.search.utils;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormHelper_Factory implements InterfaceC86007c<SearchFormHelper> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SearchFormHelper_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
    }

    public static SearchFormHelper_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3) {
        return new SearchFormHelper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static SearchFormHelper newInstance(TnLEvaluator tnLEvaluator, BuildConfigProvider buildConfigProvider, PointOfSaleSource pointOfSaleSource) {
        return new SearchFormHelper(tnLEvaluator, buildConfigProvider, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormHelper get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.buildConfigProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
