package com.expedia.bookings.storefront.collections;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightsCollectionCarouselItemFactoryImpl_Factory implements InterfaceC86007c<FlightsCollectionCarouselItemFactoryImpl> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public FlightsCollectionCarouselItemFactoryImpl_Factory(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.brandNameProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static FlightsCollectionCarouselItemFactoryImpl_Factory create(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new FlightsCollectionCarouselItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightsCollectionCarouselItemFactoryImpl newInstance(BrandNameProvider brandNameProvider, TnLEvaluator tnLEvaluator) {
        return new FlightsCollectionCarouselItemFactoryImpl(brandNameProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsCollectionCarouselItemFactoryImpl get() {
        return newInstance(this.brandNameProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
