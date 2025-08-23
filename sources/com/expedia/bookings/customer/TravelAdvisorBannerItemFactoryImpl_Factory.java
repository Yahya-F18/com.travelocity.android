package com.expedia.bookings.customer;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TravelAdvisorBannerItemFactoryImpl_Factory implements InterfaceC86007c<TravelAdvisorBannerItemFactoryImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnlTestEvaluatorProvider;

    public TravelAdvisorBannerItemFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnlTestEvaluatorProvider = interfaceC83974a;
    }

    public static TravelAdvisorBannerItemFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new TravelAdvisorBannerItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static TravelAdvisorBannerItemFactoryImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new TravelAdvisorBannerItemFactoryImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public TravelAdvisorBannerItemFactoryImpl get() {
        return newInstance(this.tnlTestEvaluatorProvider.get());
    }
}
