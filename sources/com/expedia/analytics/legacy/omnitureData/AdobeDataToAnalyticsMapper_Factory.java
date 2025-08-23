package com.expedia.analytics.legacy.omnitureData;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AdobeDataToAnalyticsMapper_Factory implements InterfaceC86007c<AdobeDataToAnalyticsMapper> {
    private final InterfaceC83974a<AppAnalyticsFactory> analyticsFactoryProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;

    public AdobeDataToAnalyticsMapper_Factory(InterfaceC83974a<AppAnalyticsFactory> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        this.analyticsFactoryProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
    }

    public static AdobeDataToAnalyticsMapper_Factory create(InterfaceC83974a<AppAnalyticsFactory> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        return new AdobeDataToAnalyticsMapper_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static AdobeDataToAnalyticsMapper newInstance(AppAnalyticsFactory appAnalyticsFactory, PointOfSaleSource pointOfSaleSource) {
        return new AdobeDataToAnalyticsMapper(appAnalyticsFactory, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public AdobeDataToAnalyticsMapper get() {
        return newInstance(this.analyticsFactoryProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
