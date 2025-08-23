package com.p063eg.clickstream.dagger.modules;

import com.google.gson.C19427e;
import com.p063eg.clickstream.ApplicationDataProvider;
import com.p063eg.clickstream.ClickstreamPayloadFactory2;
import com.p063eg.clickstream.JsonMerger;
import com.p063eg.clickstream.android.AndroidSdkDataProvider;
import com.p063eg.clickstream.event_merger.EventMerger;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.eg.clickstream.dagger.modules.TransportModule_ClickstreamPayloadFactory$clickstream_sdk_android_releaseFactory */
/* loaded from: classes12.dex */
public final class C8965x9b133439 implements InterfaceC86007c<ClickstreamPayloadFactory2> {
    private final InterfaceC83974a<ApplicationDataProvider> applicationDataProvider;
    private final InterfaceC83974a<EventMerger> eventMergerProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<JsonMerger> mergerProvider;
    private final TransportModule module;
    private final InterfaceC83974a<AndroidSdkDataProvider> sdkDataProvider;

    public C8965x9b133439(TransportModule transportModule, InterfaceC83974a<ApplicationDataProvider> interfaceC83974a, InterfaceC83974a<AndroidSdkDataProvider> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3, InterfaceC83974a<EventMerger> interfaceC83974a4, InterfaceC83974a<JsonMerger> interfaceC83974a5) {
        this.module = transportModule;
        this.applicationDataProvider = interfaceC83974a;
        this.sdkDataProvider = interfaceC83974a2;
        this.gsonProvider = interfaceC83974a3;
        this.eventMergerProvider = interfaceC83974a4;
        this.mergerProvider = interfaceC83974a5;
    }

    public static ClickstreamPayloadFactory2 clickstreamPayloadFactory$clickstream_sdk_android_release(TransportModule transportModule, ApplicationDataProvider applicationDataProvider, AndroidSdkDataProvider androidSdkDataProvider, C19427e c19427e, EventMerger eventMerger, JsonMerger jsonMerger) {
        return (ClickstreamPayloadFactory2) C86010f.m270122e(transportModule.clickstreamPayloadFactory$clickstream_sdk_android_release(applicationDataProvider, androidSdkDataProvider, c19427e, eventMerger, jsonMerger));
    }

    public static C8965x9b133439 create(TransportModule transportModule, InterfaceC83974a<ApplicationDataProvider> interfaceC83974a, InterfaceC83974a<AndroidSdkDataProvider> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3, InterfaceC83974a<EventMerger> interfaceC83974a4, InterfaceC83974a<JsonMerger> interfaceC83974a5) {
        return new C8965x9b133439(transportModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamPayloadFactory2 get() {
        return clickstreamPayloadFactory$clickstream_sdk_android_release(this.module, this.applicationDataProvider.get(), this.sdkDataProvider.get(), this.gsonProvider.get(), this.eventMergerProvider.get(), this.mergerProvider.get());
    }
}
