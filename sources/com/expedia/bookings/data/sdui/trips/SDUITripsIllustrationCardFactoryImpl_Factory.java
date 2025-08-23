package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITripsIllustrationCardFactoryImpl_Factory implements InterfaceC86007c<SDUITripsIllustrationCardFactoryImpl> {
    private final InterfaceC83974a<SDUIImpressionAnalyticsFactory> impressionAnalyticsFactoryProvider;

    public SDUITripsIllustrationCardFactoryImpl_Factory(InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a) {
        this.impressionAnalyticsFactoryProvider = interfaceC83974a;
    }

    public static SDUITripsIllustrationCardFactoryImpl_Factory create(InterfaceC83974a<SDUIImpressionAnalyticsFactory> interfaceC83974a) {
        return new SDUITripsIllustrationCardFactoryImpl_Factory(interfaceC83974a);
    }

    public static SDUITripsIllustrationCardFactoryImpl newInstance(SDUIImpressionAnalyticsFactory sDUIImpressionAnalyticsFactory) {
        return new SDUITripsIllustrationCardFactoryImpl(sDUIImpressionAnalyticsFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITripsIllustrationCardFactoryImpl get() {
        return newInstance(this.impressionAnalyticsFactoryProvider.get());
    }
}
