package com.expedia.bookings.engagement;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TravelShopFactoryImpl_Factory implements InterfaceC86007c<TravelShopFactoryImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnlTestEvaluatorProvider;

    public TravelShopFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnlTestEvaluatorProvider = interfaceC83974a;
    }

    public static TravelShopFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new TravelShopFactoryImpl_Factory(interfaceC83974a);
    }

    public static TravelShopFactoryImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new TravelShopFactoryImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public TravelShopFactoryImpl get() {
        return newInstance(this.tnlTestEvaluatorProvider.get());
    }
}
