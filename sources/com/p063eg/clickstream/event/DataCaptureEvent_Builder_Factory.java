package com.p063eg.clickstream.event;

import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.event.DataCaptureEvent;
import com.p063eg.clickstream.time.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes13.dex */
public final class DataCaptureEvent_Builder_Factory implements InterfaceC86007c<DataCaptureEvent.Builder> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<EventPublisher> eventPublisherProvider;

    public DataCaptureEvent_Builder_Factory(InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        this.eventPublisherProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
    }

    public static DataCaptureEvent_Builder_Factory create(InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        return new DataCaptureEvent_Builder_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static DataCaptureEvent.Builder newInstance(EventPublisher eventPublisher, DateTimeSource dateTimeSource) {
        return new DataCaptureEvent.Builder(eventPublisher, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public DataCaptureEvent.Builder get() {
        return newInstance(this.eventPublisherProvider.get(), this.dateTimeSourceProvider.get());
    }
}
