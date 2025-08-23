package com.expedia.bookings.dagger;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.hotels.tracking.HotelCalendarTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideHotelCalenderTrackingFactory implements InterfaceC86007c<CalendarTracking> {
    private final InterfaceC83974a<HotelCalendarTracking> implProvider;

    public AppModule_ProvideHotelCalenderTrackingFactory(InterfaceC83974a<HotelCalendarTracking> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideHotelCalenderTrackingFactory create(InterfaceC83974a<HotelCalendarTracking> interfaceC83974a) {
        return new AppModule_ProvideHotelCalenderTrackingFactory(interfaceC83974a);
    }

    public static CalendarTracking provideHotelCalenderTracking(HotelCalendarTracking hotelCalendarTracking) {
        return (CalendarTracking) C86010f.m270122e(AppModule.INSTANCE.provideHotelCalenderTracking(hotelCalendarTracking));
    }

    @Override // xt3.InterfaceC83974a
    public CalendarTracking get() {
        return provideHotelCalenderTracking(this.implProvider.get());
    }
}
