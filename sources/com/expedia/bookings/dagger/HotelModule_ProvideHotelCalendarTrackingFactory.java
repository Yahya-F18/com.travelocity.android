package com.expedia.bookings.dagger;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.hotels.tracking.HotelCalendarTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideHotelCalendarTrackingFactory implements InterfaceC86007c<CalendarTracking> {
    private final InterfaceC83974a<HotelCalendarTracking> calendarTrackingProvider;
    private final HotelModule module;

    public HotelModule_ProvideHotelCalendarTrackingFactory(HotelModule hotelModule, InterfaceC83974a<HotelCalendarTracking> interfaceC83974a) {
        this.module = hotelModule;
        this.calendarTrackingProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideHotelCalendarTrackingFactory create(HotelModule hotelModule, InterfaceC83974a<HotelCalendarTracking> interfaceC83974a) {
        return new HotelModule_ProvideHotelCalendarTrackingFactory(hotelModule, interfaceC83974a);
    }

    public static CalendarTracking provideHotelCalendarTracking(HotelModule hotelModule, HotelCalendarTracking hotelCalendarTracking) {
        return (CalendarTracking) C86010f.m270122e(hotelModule.provideHotelCalendarTracking(hotelCalendarTracking));
    }

    @Override // xt3.InterfaceC83974a
    public CalendarTracking get() {
        return provideHotelCalendarTracking(this.module, this.calendarTrackingProvider.get());
    }
}
