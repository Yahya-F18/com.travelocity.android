package com.expedia.bookings.storefront.action;

import com.expedia.bookings.analytics.AnalyticsLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class StorefrontImpressionActionHandlerImpl_Factory implements InterfaceC86007c<StorefrontImpressionActionHandlerImpl> {
    private final InterfaceC83974a<AnalyticsLogger> loggerProvider;

    public StorefrontImpressionActionHandlerImpl_Factory(InterfaceC83974a<AnalyticsLogger> interfaceC83974a) {
        this.loggerProvider = interfaceC83974a;
    }

    public static StorefrontImpressionActionHandlerImpl_Factory create(InterfaceC83974a<AnalyticsLogger> interfaceC83974a) {
        return new StorefrontImpressionActionHandlerImpl_Factory(interfaceC83974a);
    }

    public static StorefrontImpressionActionHandlerImpl newInstance(AnalyticsLogger analyticsLogger) {
        return new StorefrontImpressionActionHandlerImpl(analyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public StorefrontImpressionActionHandlerImpl get() {
        return newInstance(this.loggerProvider.get());
    }
}
