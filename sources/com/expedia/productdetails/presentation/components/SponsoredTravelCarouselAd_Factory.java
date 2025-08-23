package com.expedia.productdetails.presentation.components;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SponsoredTravelCarouselAd_Factory implements InterfaceC86007c<SponsoredTravelCarouselAd> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SponsoredTravelCarouselAd_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static SponsoredTravelCarouselAd_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new SponsoredTravelCarouselAd_Factory(interfaceC83974a);
    }

    public static SponsoredTravelCarouselAd newInstance(TnLEvaluator tnLEvaluator) {
        return new SponsoredTravelCarouselAd(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SponsoredTravelCarouselAd get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
