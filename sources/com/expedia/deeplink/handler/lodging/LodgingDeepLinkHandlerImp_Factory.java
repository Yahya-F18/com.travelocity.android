package com.expedia.deeplink.handler.lodging;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import tz2.InterfaceC74589u;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LodgingDeepLinkHandlerImp_Factory implements InterfaceC86007c<LodgingDeepLinkHandlerImp> {
    private final InterfaceC83974a<CalendarRules> calendarRulesProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> flavourFeatureConfigProvider;
    private final InterfaceC83974a<InterfaceC74589u> telemetryProvider;

    public LodgingDeepLinkHandlerImp_Factory(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a, InterfaceC83974a<CalendarRules> interfaceC83974a2, InterfaceC83974a<InterfaceC74589u> interfaceC83974a3) {
        this.flavourFeatureConfigProvider = interfaceC83974a;
        this.calendarRulesProvider = interfaceC83974a2;
        this.telemetryProvider = interfaceC83974a3;
    }

    public static LodgingDeepLinkHandlerImp_Factory create(InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a, InterfaceC83974a<CalendarRules> interfaceC83974a2, InterfaceC83974a<InterfaceC74589u> interfaceC83974a3) {
        return new LodgingDeepLinkHandlerImp_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static LodgingDeepLinkHandlerImp newInstance(ProductFlavourFeatureConfig productFlavourFeatureConfig, CalendarRules calendarRules, InterfaceC74589u interfaceC74589u) {
        return new LodgingDeepLinkHandlerImp(productFlavourFeatureConfig, calendarRules, interfaceC74589u);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingDeepLinkHandlerImp get() {
        return newInstance(this.flavourFeatureConfigProvider.get(), this.calendarRulesProvider.get(), this.telemetryProvider.get());
    }
}
