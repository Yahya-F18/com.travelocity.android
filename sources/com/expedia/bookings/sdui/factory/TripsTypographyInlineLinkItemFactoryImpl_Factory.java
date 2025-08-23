package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.analytics.AnalyticsLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsTypographyInlineLinkItemFactoryImpl_Factory implements InterfaceC86007c<TripsTypographyInlineLinkItemFactoryImpl> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;

    public TripsTypographyInlineLinkItemFactoryImpl_Factory(InterfaceC83974a<AnalyticsLogger> interfaceC83974a) {
        this.analyticsLoggerProvider = interfaceC83974a;
    }

    public static TripsTypographyInlineLinkItemFactoryImpl_Factory create(InterfaceC83974a<AnalyticsLogger> interfaceC83974a) {
        return new TripsTypographyInlineLinkItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static TripsTypographyInlineLinkItemFactoryImpl newInstance(AnalyticsLogger analyticsLogger) {
        return new TripsTypographyInlineLinkItemFactoryImpl(analyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTypographyInlineLinkItemFactoryImpl get() {
        return newInstance(this.analyticsLoggerProvider.get());
    }
}
