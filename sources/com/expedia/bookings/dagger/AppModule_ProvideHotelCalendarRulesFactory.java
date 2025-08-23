package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.hotels.utils.PostMidnightBookingSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideHotelCalendarRulesFactory implements InterfaceC86007c<CalendarRules> {
    private final InterfaceC83974a<PostMidnightBookingSource> postMidnightBookingSourceProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;

    public AppModule_ProvideHotelCalendarRulesFactory(InterfaceC83974a<PostMidnightBookingSource> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2) {
        this.postMidnightBookingSourceProvider = interfaceC83974a;
        this.productFlavourFeatureConfigProvider = interfaceC83974a2;
    }

    public static AppModule_ProvideHotelCalendarRulesFactory create(InterfaceC83974a<PostMidnightBookingSource> interfaceC83974a, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a2) {
        return new AppModule_ProvideHotelCalendarRulesFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static CalendarRules provideHotelCalendarRules(PostMidnightBookingSource postMidnightBookingSource, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return (CalendarRules) C86010f.m270122e(AppModule.INSTANCE.provideHotelCalendarRules(postMidnightBookingSource, productFlavourFeatureConfig));
    }

    @Override // xt3.InterfaceC83974a
    public CalendarRules get() {
        return provideHotelCalendarRules(this.postMidnightBookingSourceProvider.get(), this.productFlavourFeatureConfigProvider.get());
    }
}
