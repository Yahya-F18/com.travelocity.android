package com.expedia.bookings.itin.flight.details.summary.segment;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.IFlightStatsService;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightItinSegmentSummaryViewModelImpl_Factory implements InterfaceC86007c<FlightItinSegmentSummaryViewModelImpl> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<IFlightStatsService> flightStatsServiceProvider;
    private final InterfaceC83974a<StringSource> stringProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public FlightItinSegmentSummaryViewModelImpl_Factory(InterfaceC83974a<IFlightStatsService> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        this.flightStatsServiceProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
        this.stringProvider = interfaceC83974a3;
        this.systemEventLoggerProvider = interfaceC83974a4;
    }

    public static FlightItinSegmentSummaryViewModelImpl_Factory create(InterfaceC83974a<IFlightStatsService> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<SystemEventLogger> interfaceC83974a4) {
        return new FlightItinSegmentSummaryViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FlightItinSegmentSummaryViewModelImpl newInstance(IFlightStatsService iFlightStatsService, DateTimeSource dateTimeSource, StringSource stringSource, SystemEventLogger systemEventLogger) {
        return new FlightItinSegmentSummaryViewModelImpl(iFlightStatsService, dateTimeSource, stringSource, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinSegmentSummaryViewModelImpl get() {
        return newInstance(this.flightStatsServiceProvider.get(), this.dateTimeSourceProvider.get(), this.stringProvider.get(), this.systemEventLoggerProvider.get());
    }
}
