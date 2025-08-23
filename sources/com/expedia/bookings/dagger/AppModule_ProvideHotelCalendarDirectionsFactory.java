package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.calendar.CalendarDateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.LocalDateTimeSource;
import com.expedia.hotels.utils.HotelCalendarDirections;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideHotelCalendarDirectionsFactory implements InterfaceC86007c<HotelCalendarDirections> {
    private final InterfaceC83974a<CalendarDateSource> calendarDateSourceProvider;
    private final InterfaceC83974a<LocalDateTimeSource> localDateTimeSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public AppModule_ProvideHotelCalendarDirectionsFactory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<CalendarDateSource> interfaceC83974a2, InterfaceC83974a<LocalDateTimeSource> interfaceC83974a3) {
        this.stringSourceProvider = interfaceC83974a;
        this.calendarDateSourceProvider = interfaceC83974a2;
        this.localDateTimeSourceProvider = interfaceC83974a3;
    }

    public static AppModule_ProvideHotelCalendarDirectionsFactory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<CalendarDateSource> interfaceC83974a2, InterfaceC83974a<LocalDateTimeSource> interfaceC83974a3) {
        return new AppModule_ProvideHotelCalendarDirectionsFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HotelCalendarDirections provideHotelCalendarDirections(StringSource stringSource, CalendarDateSource calendarDateSource, LocalDateTimeSource localDateTimeSource) {
        return (HotelCalendarDirections) C86010f.m270122e(AppModule.INSTANCE.provideHotelCalendarDirections(stringSource, calendarDateSource, localDateTimeSource));
    }

    @Override // xt3.InterfaceC83974a
    public HotelCalendarDirections get() {
        return provideHotelCalendarDirections(this.stringSourceProvider.get(), this.calendarDateSourceProvider.get(), this.localDateTimeSourceProvider.get());
    }
}
