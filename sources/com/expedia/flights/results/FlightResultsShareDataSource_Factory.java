package com.expedia.flights.results;

import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatter;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FlightResultsShareDataSource_Factory implements InterfaceC86007c<FlightResultsShareDataSource> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<LocaleBasedDateFormatter> dateFormatterProvider;

    public FlightResultsShareDataSource_Factory(InterfaceC83974a<BrandNameSource> interfaceC83974a, InterfaceC83974a<LocaleBasedDateFormatter> interfaceC83974a2) {
        this.brandNameSourceProvider = interfaceC83974a;
        this.dateFormatterProvider = interfaceC83974a2;
    }

    public static FlightResultsShareDataSource_Factory create(InterfaceC83974a<BrandNameSource> interfaceC83974a, InterfaceC83974a<LocaleBasedDateFormatter> interfaceC83974a2) {
        return new FlightResultsShareDataSource_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightResultsShareDataSource newInstance(BrandNameSource brandNameSource, LocaleBasedDateFormatter localeBasedDateFormatter) {
        return new FlightResultsShareDataSource(brandNameSource, localeBasedDateFormatter);
    }

    @Override // xt3.InterfaceC83974a
    public FlightResultsShareDataSource get() {
        return newInstance(this.brandNameSourceProvider.get(), this.dateFormatterProvider.get());
    }
}
