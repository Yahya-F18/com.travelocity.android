package com.p063eg.clickstream;

import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.time.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class BaseDelegatedTrackableFactory_Factory implements InterfaceC86007c<BaseDelegatedTrackableFactory> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<EventPublisher> publisherProvider;

    public BaseDelegatedTrackableFactory_Factory(InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        this.publisherProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
    }

    public static BaseDelegatedTrackableFactory_Factory create(InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        return new BaseDelegatedTrackableFactory_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static BaseDelegatedTrackableFactory newInstance(EventPublisher eventPublisher, DateTimeSource dateTimeSource) {
        return new BaseDelegatedTrackableFactory(eventPublisher, dateTimeSource);
    }

    @Override // xt3.InterfaceC83974a
    public BaseDelegatedTrackableFactory get() {
        return newInstance(this.publisherProvider.get(), this.dateTimeSourceProvider.get());
    }
}
