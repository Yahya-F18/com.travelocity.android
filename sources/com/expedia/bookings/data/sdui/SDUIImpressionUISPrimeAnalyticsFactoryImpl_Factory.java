package com.expedia.bookings.data.sdui;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUIImpressionUISPrimeAnalyticsFactoryImpl_Factory implements InterfaceC86007c<SDUIImpressionUISPrimeAnalyticsFactoryImpl> {

    public static final class InstanceHolder {
        private static final SDUIImpressionUISPrimeAnalyticsFactoryImpl_Factory INSTANCE = new SDUIImpressionUISPrimeAnalyticsFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUIImpressionUISPrimeAnalyticsFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUIImpressionUISPrimeAnalyticsFactoryImpl newInstance() {
        return new SDUIImpressionUISPrimeAnalyticsFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public SDUIImpressionUISPrimeAnalyticsFactoryImpl get() {
        return newInstance();
    }
}
