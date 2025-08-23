package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.hotels.deeplink.HotelIntentBuilder;
import com.expedia.hotels.utils.IHotelSWPAvailabilityProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideHotelIntentBuilderFactory implements InterfaceC86007c<HotelIntentBuilder> {
    private final InterfaceC83974a<CalendarRules> calendarRulesProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<IHotelSWPAvailabilityProvider> swpAvailabilityProvider;

    public AppModule_ProvideHotelIntentBuilderFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<IHotelSWPAvailabilityProvider> interfaceC83974a2, InterfaceC83974a<CalendarRules> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a5) {
        this.contextProvider = interfaceC83974a;
        this.swpAvailabilityProvider = interfaceC83974a2;
        this.calendarRulesProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.productFlavourFeatureConfigProvider = interfaceC83974a5;
    }

    public static AppModule_ProvideHotelIntentBuilderFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<IHotelSWPAvailabilityProvider> interfaceC83974a2, InterfaceC83974a<CalendarRules> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a5) {
        return new AppModule_ProvideHotelIntentBuilderFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static HotelIntentBuilder provideHotelIntentBuilder(Context context, IHotelSWPAvailabilityProvider iHotelSWPAvailabilityProvider, CalendarRules calendarRules, StringSource stringSource, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return (HotelIntentBuilder) C86010f.m270122e(AppModule.INSTANCE.provideHotelIntentBuilder(context, iHotelSWPAvailabilityProvider, calendarRules, stringSource, productFlavourFeatureConfig));
    }

    @Override // xt3.InterfaceC83974a
    public HotelIntentBuilder get() {
        return provideHotelIntentBuilder(this.contextProvider.get(), this.swpAvailabilityProvider.get(), this.calendarRulesProvider.get(), this.stringSourceProvider.get(), this.productFlavourFeatureConfigProvider.get());
    }
}
