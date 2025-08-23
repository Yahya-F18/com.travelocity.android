package com.expedia.shopping.flights.dagger;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.flights.tracking.FlightCalendarTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightModule_Companion_ProvideFlightCalendarTrackingFactory implements InterfaceC86007c<CalendarTracking> {
    private final InterfaceC83974a<FlightCalendarTracking> calendarTrackingProvider;

    public FlightModule_Companion_ProvideFlightCalendarTrackingFactory(InterfaceC83974a<FlightCalendarTracking> interfaceC83974a) {
        this.calendarTrackingProvider = interfaceC83974a;
    }

    public static FlightModule_Companion_ProvideFlightCalendarTrackingFactory create(InterfaceC83974a<FlightCalendarTracking> interfaceC83974a) {
        return new FlightModule_Companion_ProvideFlightCalendarTrackingFactory(interfaceC83974a);
    }

    public static CalendarTracking provideFlightCalendarTracking(FlightCalendarTracking flightCalendarTracking) {
        return (CalendarTracking) C86010f.m270122e(FlightModule.INSTANCE.provideFlightCalendarTracking(flightCalendarTracking));
    }

    @Override // xt3.InterfaceC83974a
    public CalendarTracking get() {
        return provideFlightCalendarTracking(this.calendarTrackingProvider.get());
    }
}
