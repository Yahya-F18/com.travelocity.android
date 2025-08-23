package com.expedia.bookings.dagger;

import com.expedia.analytics.tracking.helpers.AnalyticsFactory;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.HotelModule_ProvideAnalyticsFactory$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10809xaa3b60ff implements InterfaceC86007c<AnalyticsFactory> {
    private final HotelModule module;
    private final InterfaceC83974a<UISPrimeService> uisPrimeServiceProvider;

    public C10809xaa3b60ff(HotelModule hotelModule, InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        this.module = hotelModule;
        this.uisPrimeServiceProvider = interfaceC83974a;
    }

    public static C10809xaa3b60ff create(HotelModule hotelModule, InterfaceC83974a<UISPrimeService> interfaceC83974a) {
        return new C10809xaa3b60ff(hotelModule, interfaceC83974a);
    }

    public static AnalyticsFactory provideAnalyticsFactory$project_travelocityRelease(HotelModule hotelModule, UISPrimeService uISPrimeService) {
        return (AnalyticsFactory) C86010f.m270122e(hotelModule.provideAnalyticsFactory$project_travelocityRelease(uISPrimeService));
    }

    @Override // xt3.InterfaceC83974a
    public AnalyticsFactory get() {
        return provideAnalyticsFactory$project_travelocityRelease(this.module, this.uisPrimeServiceProvider.get());
    }
}
