package com.expedia.bookings.storefront.destinationtravelguide;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DestinationTravelGuideItemHelperImpl_Factory implements InterfaceC86007c<DestinationTravelGuideItemHelperImpl> {
    private final InterfaceC83974a<BrandNameProvider> brandNameProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public DestinationTravelGuideItemHelperImpl_Factory(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.brandNameProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static DestinationTravelGuideItemHelperImpl_Factory create(InterfaceC83974a<BrandNameProvider> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new DestinationTravelGuideItemHelperImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DestinationTravelGuideItemHelperImpl newInstance(BrandNameProvider brandNameProvider, TnLEvaluator tnLEvaluator) {
        return new DestinationTravelGuideItemHelperImpl(brandNameProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public DestinationTravelGuideItemHelperImpl get() {
        return newInstance(this.brandNameProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
