package com.expedia.bookings.launch.propertytypes;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PropertyTypesCarouselItemFactoryImpl_Factory implements InterfaceC86007c<PropertyTypesCarouselItemFactoryImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PropertyTypesCarouselItemFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static PropertyTypesCarouselItemFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new PropertyTypesCarouselItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static PropertyTypesCarouselItemFactoryImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new PropertyTypesCarouselItemFactoryImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public PropertyTypesCarouselItemFactoryImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
