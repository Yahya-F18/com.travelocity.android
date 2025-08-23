package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.api.EventPublisher;
import com.p063eg.clickstream.event.DataCaptureEvent;
import com.p063eg.clickstream.time.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.eg.clickstream.dagger.modules.TransportModule_ExternalEventBuilder$clickstream_sdk_android_releaseFactory */
/* loaded from: classes12.dex */
public final class C8970xee2b321d implements InterfaceC86007c<DataCaptureEvent.Builder> {
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<EventPublisher> eventPublisherProvider;
    private final TransportModule module;

    public C8970xee2b321d(TransportModule transportModule, InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        this.module = transportModule;
        this.eventPublisherProvider = interfaceC83974a;
        this.dateTimeSourceProvider = interfaceC83974a2;
    }

    public static C8970xee2b321d create(TransportModule transportModule, InterfaceC83974a<EventPublisher> interfaceC83974a, InterfaceC83974a<DateTimeSource> interfaceC83974a2) {
        return new C8970xee2b321d(transportModule, interfaceC83974a, interfaceC83974a2);
    }

    public static DataCaptureEvent.Builder externalEventBuilder$clickstream_sdk_android_release(TransportModule transportModule, EventPublisher eventPublisher, DateTimeSource dateTimeSource) {
        return (DataCaptureEvent.Builder) C86010f.m270122e(transportModule.externalEventBuilder$clickstream_sdk_android_release(eventPublisher, dateTimeSource));
    }

    @Override // xt3.InterfaceC83974a
    public DataCaptureEvent.Builder get() {
        return externalEventBuilder$clickstream_sdk_android_release(this.module, this.eventPublisherProvider.get(), this.dateTimeSourceProvider.get());
    }
}
