package com.expedia.bookings.storefront.categoricalrecommendations;

import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CategoricalRecommendationsItemFactoryImpl_Factory implements InterfaceC86007c<CategoricalRecommendationsItemFactoryImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CategoricalRecommendationsItemFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static CategoricalRecommendationsItemFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new CategoricalRecommendationsItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static CategoricalRecommendationsItemFactoryImpl newInstance(InterfaceC53109a<TnLEvaluator> interfaceC53109a) {
        return new CategoricalRecommendationsItemFactoryImpl(interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public CategoricalRecommendationsItemFactoryImpl get() {
        return newInstance(C86006b.m270108a(this.tnLEvaluatorProvider));
    }
}
