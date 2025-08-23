package com.p063eg.clickstream;

import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.time.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamDelegatedTrackableFactory_Factory implements InterfaceC86007c<ClickstreamDelegatedTrackableFactory> {
    private final InterfaceC83974a<ClickstreamPayloadFactory> clickstreamPayloadFactoryProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<EventPublisher> publisherProvider;

    public ClickstreamDelegatedTrackableFactory_Factory(InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<ClickstreamPayloadFactory> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        this.publisherProvider = interfaceC83974a;
        this.clickstreamPayloadFactoryProvider = interfaceC83974a2;
        this.dateTimeSourceProvider = interfaceC83974a3;
    }

    public static ClickstreamDelegatedTrackableFactory_Factory create(InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<ClickstreamPayloadFactory> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3) {
        return new ClickstreamDelegatedTrackableFactory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ClickstreamDelegatedTrackableFactory newInstance(EventPublisher eventPublisher, ClickstreamPayloadFactory clickstreamPayloadFactory, DateTimeSource dateTimeSource) {
        return new ClickstreamDelegatedTrackableFactory(eventPublisher, clickstreamPayloadFactory, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamDelegatedTrackableFactory get() {
        return newInstance(this.publisherProvider.get(), this.clickstreamPayloadFactoryProvider.get(), this.dateTimeSourceProvider.get());
    }
}
