package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.CachedEventPublisher;
import com.p063eg.clickstream.api.EventPublisher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.eg.clickstream.dagger.modules.TransportModule_ProvideCachedEventPublisher$clickstream_sdk_android_releaseFactory */
/* loaded from: classes12.dex */
public final class C8971xb2ff2cd8 implements InterfaceC86007c<EventPublisher> {
    private final TransportModule module;
    private final InterfaceC83974a<CachedEventPublisher> publisherProvider;

    public C8971xb2ff2cd8(TransportModule transportModule, InterfaceC83974a<CachedEventPublisher> interfaceC83974a) {
        this.module = transportModule;
        this.publisherProvider = interfaceC83974a;
    }

    public static C8971xb2ff2cd8 create(TransportModule transportModule, InterfaceC83974a<CachedEventPublisher> interfaceC83974a) {
        return new C8971xb2ff2cd8(transportModule, interfaceC83974a);
    }

    public static EventPublisher provideCachedEventPublisher$clickstream_sdk_android_release(TransportModule transportModule, CachedEventPublisher cachedEventPublisher) {
        return (EventPublisher) C86010f.m270122e(transportModule.provideCachedEventPublisher$clickstream_sdk_android_release(cachedEventPublisher));
    }

    @Override // xt3.InterfaceC83974a
    public EventPublisher get() {
        return provideCachedEventPublisher$clickstream_sdk_android_release(this.module, this.publisherProvider.get());
    }
}
