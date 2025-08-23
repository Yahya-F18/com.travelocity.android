package com.expedia.hotels.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.hotels.constants.HotelsSharedTrackingConstants;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelTracking_Factory implements InterfaceC86007c<HotelTracking> {
    private final InterfaceC83974a<AppAnalytics> appAnalyticsProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<DefaultHotelsPageIdentityProvider> hotelsPageIdentityProvider;
    private final InterfaceC83974a<HotelsSharedTrackingConstants> hotelsTrackingConstantsProvider;

    public HotelTracking_Factory(InterfaceC83974a<HotelsSharedTrackingConstants> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<AppAnalytics> interfaceC83974a3, InterfaceC83974a<DefaultHotelsPageIdentityProvider> interfaceC83974a4) {
        this.hotelsTrackingConstantsProvider = interfaceC83974a;
        this.duaidProvider = interfaceC83974a2;
        this.appAnalyticsProvider = interfaceC83974a3;
        this.hotelsPageIdentityProvider = interfaceC83974a4;
    }

    public static HotelTracking_Factory create(InterfaceC83974a<HotelsSharedTrackingConstants> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<AppAnalytics> interfaceC83974a3, InterfaceC83974a<DefaultHotelsPageIdentityProvider> interfaceC83974a4) {
        return new HotelTracking_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static HotelTracking newInstance(HotelsSharedTrackingConstants hotelsSharedTrackingConstants, DeviceUserAgentIdProvider deviceUserAgentIdProvider, AppAnalytics appAnalytics, DefaultHotelsPageIdentityProvider defaultHotelsPageIdentityProvider) {
        return new HotelTracking(hotelsSharedTrackingConstants, deviceUserAgentIdProvider, appAnalytics, defaultHotelsPageIdentityProvider);
    }

    @Override // xt3.InterfaceC83974a
    public HotelTracking get() {
        return newInstance(this.hotelsTrackingConstantsProvider.get(), this.duaidProvider.get(), this.appAnalyticsProvider.get(), this.hotelsPageIdentityProvider.get());
    }
}
