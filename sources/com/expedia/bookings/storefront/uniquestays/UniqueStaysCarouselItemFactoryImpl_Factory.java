package com.expedia.bookings.storefront.uniquestays;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class UniqueStaysCarouselItemFactoryImpl_Factory implements InterfaceC86007c<UniqueStaysCarouselItemFactoryImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public UniqueStaysCarouselItemFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static UniqueStaysCarouselItemFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new UniqueStaysCarouselItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static UniqueStaysCarouselItemFactoryImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new UniqueStaysCarouselItemFactoryImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public UniqueStaysCarouselItemFactoryImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
