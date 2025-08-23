package com.expedia.bookings.hmac;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.DateTimeSource;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NTPDateTimeSource_Factory implements InterfaceC86007c<NTPDateTimeSource> {
    private final InterfaceC83974a<NTPUDPClientFactory> clientFactoryProvider;
    private final InterfaceC83974a<DateTimeSource> deviceDateTimeSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> eventLoggerProvider;

    public NTPDateTimeSource_Factory(InterfaceC83974a<NTPUDPClientFactory> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        this.clientFactoryProvider = interfaceC83974a;
        this.deviceDateTimeSourceProvider = interfaceC83974a2;
        this.eventLoggerProvider = interfaceC83974a3;
    }

    public static NTPDateTimeSource_Factory create(InterfaceC83974a<NTPUDPClientFactory> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3) {
        return new NTPDateTimeSource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static NTPDateTimeSource newInstance(NTPUDPClientFactory nTPUDPClientFactory, DateTimeSource dateTimeSource, InterfaceC53109a<SystemEventLogger> interfaceC53109a) {
        return new NTPDateTimeSource(nTPUDPClientFactory, dateTimeSource, interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public NTPDateTimeSource get() {
        return newInstance(this.clientFactoryProvider.get(), this.deviceDateTimeSourceProvider.get(), C86006b.m270108a(this.eventLoggerProvider));
    }
}
