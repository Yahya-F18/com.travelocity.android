package com.expedia.bookings.launch.valueprop;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ValuePropCarouselItemFactoryImpl_Factory implements InterfaceC86007c<ValuePropCarouselItemFactoryImpl> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ValuePropCarouselItemFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<BrandNameProvider> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.brandNameProvider = interfaceC83974a2;
    }

    public static ValuePropCarouselItemFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<BrandNameProvider> interfaceC83974a2) {
        return new ValuePropCarouselItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ValuePropCarouselItemFactoryImpl newInstance(TnLEvaluator tnLEvaluator, BrandNameProvider brandNameProvider) {
        return new ValuePropCarouselItemFactoryImpl(tnLEvaluator, brandNameProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ValuePropCarouselItemFactoryImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.brandNameProvider.get());
    }
}
