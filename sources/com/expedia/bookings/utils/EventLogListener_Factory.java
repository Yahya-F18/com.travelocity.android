package com.expedia.bookings.utils;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import vt3.AbstractC78335e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class EventLogListener_Factory implements InterfaceC86007c<EventLogListener> {
    private final InterfaceC83974a<AbstractC78335e<AppEvent>> loggerSubjectProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;

    public EventLogListener_Factory(InterfaceC83974a<AbstractC78335e<AppEvent>> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        this.loggerSubjectProvider = interfaceC83974a;
        this.systemEventLoggerProvider = interfaceC83974a2;
    }

    public static EventLogListener_Factory create(InterfaceC83974a<AbstractC78335e<AppEvent>> interfaceC83974a, InterfaceC83974a<SystemEventLogger> interfaceC83974a2) {
        return new EventLogListener_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static EventLogListener newInstance(AbstractC78335e<AppEvent> abstractC78335e, SystemEventLogger systemEventLogger) {
        return new EventLogListener(abstractC78335e, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public EventLogListener get() {
        return newInstance(this.loggerSubjectProvider.get(), this.systemEventLoggerProvider.get());
    }
}
