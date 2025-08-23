package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsFittedImageCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsFittedImageCardFactoryImpl> {
    private final InterfaceC83974a<SDUIImpressionAnalyticsFactory> impressionAnalyticsFactoryProvider;

    public SDUITripsFittedImageCardFactoryImpl_Factory(InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a) {
        this.impressionAnalyticsFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsFittedImageCardFactoryImpl_Factory create(InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a) {
        return new SDUITripsFittedImageCardFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsFittedImageCardFactoryImpl newInstance(SDUIImpressionAnalyticsFactory sDUIImpressionAnalyticsFactory) {
        return new SDUITripsFittedImageCardFactoryImpl(sDUIImpressionAnalyticsFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsFittedImageCardFactoryImpl get() {
        return newInstance(this.impressionAnalyticsFactoryProvider.get());
    }
}
