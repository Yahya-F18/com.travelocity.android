package com.p063eg.clickstream;

import com.google.gson.C19427e;
import com.p063eg.clickstream.api.SdkContextProvider;
import com.p063eg.clickstream.event_merger.EventMerger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamPayloadFactory2_Factory implements InterfaceC86007c<ClickstreamPayloadFactory2> {
    private final InterfaceC83974a<ApplicationDataProvider> applicationDataProvider;
    private final InterfaceC83974a<EventMerger> eventMergerProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<JsonMerger> mergerProvider;
    private final InterfaceC83974a<SdkContextProvider> sdkContextProvider;

    public ClickstreamPayloadFactory2_Factory(InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<JsonMerger> interfaceC83974a2, InterfaceC83974a<ApplicationDataProvider> interfaceC83974a3, InterfaceC83974a<SdkContextProvider> interfaceC83974a4, InterfaceC83974a<EventMerger> interfaceC83974a5) {
        this.gsonProvider = interfaceC83974a;
        this.mergerProvider = interfaceC83974a2;
        this.applicationDataProvider = interfaceC83974a3;
        this.sdkContextProvider = interfaceC83974a4;
        this.eventMergerProvider = interfaceC83974a5;
    }

    public static ClickstreamPayloadFactory2_Factory create(InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<JsonMerger> interfaceC83974a2, InterfaceC83974a<ApplicationDataProvider> interfaceC83974a3, InterfaceC83974a<SdkContextProvider> interfaceC83974a4, InterfaceC83974a<EventMerger> interfaceC83974a5) {
        return new ClickstreamPayloadFactory2_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ClickstreamPayloadFactory2 newInstance(C19427e c19427e, JsonMerger jsonMerger, ApplicationDataProvider applicationDataProvider, SdkContextProvider sdkContextProvider, EventMerger eventMerger) {
        return new ClickstreamPayloadFactory2(c19427e, jsonMerger, applicationDataProvider, sdkContextProvider, eventMerger);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamPayloadFactory2 get() {
        return newInstance(this.gsonProvider.get(), this.mergerProvider.get(), this.applicationDataProvider.get(), this.sdkContextProvider.get(), this.eventMergerProvider.get());
    }
}
