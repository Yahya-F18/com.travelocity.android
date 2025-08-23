package com.expedia.bookings.storefront.sponsoredcontent.marquee;

import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class MarqueeItemFactoryImpl_Factory implements InterfaceC86007c<MarqueeItemFactoryImpl> {
    private final InterfaceC83974a<PrivacyTrackingAllowedProvider> privacyTrackingAllowedProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public MarqueeItemFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<PrivacyTrackingAllowedProvider> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.privacyTrackingAllowedProvider = interfaceC83974a2;
    }

    public static MarqueeItemFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<PrivacyTrackingAllowedProvider> interfaceC83974a2) {
        return new MarqueeItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static MarqueeItemFactoryImpl newInstance(TnLEvaluator tnLEvaluator, PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider) {
        return new MarqueeItemFactoryImpl(tnLEvaluator, privacyTrackingAllowedProvider);
    }

    @Override // xt3.InterfaceC83974a
    public MarqueeItemFactoryImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.privacyTrackingAllowedProvider.get());
    }
}
