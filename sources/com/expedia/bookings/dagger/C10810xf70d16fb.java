package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.helpers.TrackingProviders;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.HotelModule_ProvideTrackingBuilder$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10810xf70d16fb implements InterfaceC86007c<TrackingProviders> {
    private final InterfaceC83974a<AnalyticsFactory> analyticsFactoryProvider;
    private final HotelModule module;

    public C10810xf70d16fb(HotelModule hotelModule, InterfaceC83974a<AnalyticsFactory> interfaceC83974a) {
        this.module = hotelModule;
        this.analyticsFactoryProvider = interfaceC83974a;
    }

    public static C10810xf70d16fb create(HotelModule hotelModule, InterfaceC83974a<AnalyticsFactory> interfaceC83974a) {
        return new C10810xf70d16fb(hotelModule, interfaceC83974a);
    }

    public static TrackingProviders provideTrackingBuilder$project_travelocityRelease(HotelModule hotelModule, AnalyticsFactory analyticsFactory) {
        return (TrackingProviders) C86010f.m270122e(hotelModule.provideTrackingBuilder$project_travelocityRelease(analyticsFactory));
    }

    @Override // xt3.InterfaceC83974a
    public TrackingProviders get() {
        return provideTrackingBuilder$project_travelocityRelease(this.module, this.analyticsFactoryProvider.get());
    }
}
