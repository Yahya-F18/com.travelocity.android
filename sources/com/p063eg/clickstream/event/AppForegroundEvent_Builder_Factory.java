package com.p063eg.clickstream.event;

import com.p063eg.clickstream.ClickstreamPayloadFactory;
import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.event.AppForegroundEvent;
import com.p063eg.clickstream.time.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes13.dex */
public final class AppForegroundEvent_Builder_Factory implements InterfaceC86007c<AppForegroundEvent.Builder> {
    private final InterfaceC83974a<ClickstreamPayloadFactory> clickstreamPayloadFactoryProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<EventPublisher> eventPublisherProvider;

    public AppForegroundEvent_Builder_Factory(InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<ClickstreamPayloadFactory> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        this.eventPublisherProvider = interfaceC83974a;
        this.clickstreamPayloadFactoryProvider = interfaceC83974a2;
        this.dateTimeSourceProvider = interfaceC83974a3;
    }

    public static AppForegroundEvent_Builder_Factory create(InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<ClickstreamPayloadFactory> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        return new AppForegroundEvent_Builder_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AppForegroundEvent.Builder newInstance(EventPublisher eventPublisher, ClickstreamPayloadFactory clickstreamPayloadFactory, DateTimeSource dateTimeSource) {
        return new AppForegroundEvent.Builder(eventPublisher, clickstreamPayloadFactory, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public AppForegroundEvent.Builder get() {
        return newInstance(this.eventPublisherProvider.get(), this.clickstreamPayloadFactoryProvider.get(), this.dateTimeSourceProvider.get());
    }
}
