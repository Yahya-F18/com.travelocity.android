package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.ClickstreamPayloadFactory2;
import com.p063eg.clickstream.ClickstreamTracker;
import com.p063eg.clickstream.api.EventPublisher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.eg.clickstream.dagger.modules.TransportModule_ClickstreamTracker$clickstream_sdk_android_releaseFactory */
/* loaded from: classes12.dex */
public final class C8966x36dc6719 implements InterfaceC86007c<ClickstreamTracker> {
    private final InterfaceC83974a<EventPublisher> eventPublisherProvider;
    private final TransportModule module;
    private final InterfaceC83974a<ClickstreamPayloadFactory2> payloadFactoryProvider;

    public C8966x36dc6719(TransportModule transportModule, InterfaceC83974a<ClickstreamPayloadFactory2> interfaceC83974a, InterfaceC83974a<EventPublisher> interfaceC83974a2) {
        this.module = transportModule;
        this.payloadFactoryProvider = interfaceC83974a;
        this.eventPublisherProvider = interfaceC83974a2;
    }

    public static ClickstreamTracker clickstreamTracker$clickstream_sdk_android_release(TransportModule transportModule, ClickstreamPayloadFactory2 clickstreamPayloadFactory2, EventPublisher eventPublisher) {
        return (ClickstreamTracker) C86010f.m270122e(transportModule.clickstreamTracker$clickstream_sdk_android_release(clickstreamPayloadFactory2, eventPublisher));
    }

    public static C8966x36dc6719 create(TransportModule transportModule, InterfaceC83974a<ClickstreamPayloadFactory2> interfaceC83974a, InterfaceC83974a<EventPublisher> interfaceC83974a2) {
        return new C8966x36dc6719(transportModule, interfaceC83974a, interfaceC83974a2);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamTracker get() {
        return clickstreamTracker$clickstream_sdk_android_release(this.module, this.payloadFactoryProvider.get(), this.eventPublisherProvider.get());
    }
}
