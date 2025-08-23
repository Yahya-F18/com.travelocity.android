package com.expedia.bookings.androidcommon.calendar;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CalendarDateProvider_Factory implements InterfaceC86007c<CalendarDateProvider> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public CalendarDateProvider_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static CalendarDateProvider_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new CalendarDateProvider_Factory(interfaceC83974a);
    }

    public static CalendarDateProvider newInstance(StringSource stringSource) {
        return new CalendarDateProvider(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public CalendarDateProvider get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
