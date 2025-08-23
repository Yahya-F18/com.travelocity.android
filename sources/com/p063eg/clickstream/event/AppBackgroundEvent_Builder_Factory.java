package com.p063eg.clickstream.event;

import com.p063eg.clickstream.ClickstreamPayloadFactory;
import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.event.AppBackgroundEvent;
import com.p063eg.clickstream.time.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes13.dex */
public final class AppBackgroundEvent_Builder_Factory implements InterfaceC86007c<AppBackgroundEvent.Builder> {
    private final InterfaceC83974a<ClickstreamPayloadFactory> clickstreamPayloadFactoryProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<EventPublisher> eventPublisherProvider;

    public AppBackgroundEvent_Builder_Factory(InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<ClickstreamPayloadFactory> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        this.eventPublisherProvider = interfaceC83974a;
        this.clickstreamPayloadFactoryProvider = interfaceC83974a2;
        this.dateTimeSourceProvider = interfaceC83974a3;
    }

    public static AppBackgroundEvent_Builder_Factory create(InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<ClickstreamPayloadFactory> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        return new AppBackgroundEvent_Builder_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AppBackgroundEvent.Builder newInstance(EventPublisher eventPublisher, ClickstreamPayloadFactory clickstreamPayloadFactory, DateTimeSource dateTimeSource) {
        return new AppBackgroundEvent.Builder(eventPublisher, clickstreamPayloadFactory, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public AppBackgroundEvent.Builder get() {
        return newInstance(this.eventPublisherProvider.get(), this.clickstreamPayloadFactoryProvider.get(), this.dateTimeSourceProvider.get());
    }
}
