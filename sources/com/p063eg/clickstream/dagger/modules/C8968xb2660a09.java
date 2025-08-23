package com.p063eg.clickstream.dagger.modules;

import com.google.gson.C19427e;
import com.p063eg.clickstream.JsonMerger;
import com.p063eg.clickstream.event_merger.EventMerger;
import com.p063eg.clickstream.serde.Packer;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.eg.clickstream.dagger.modules.TransportModule_EventMerger$clickstream_sdk_android_releaseFactory */
/* loaded from: classes12.dex */
public final class C8968xb2660a09 implements InterfaceC86007c<EventMerger> {
    private final InterfaceC83974a<Packer> eventPackerProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<JsonMerger> mergerProvider;
    private final TransportModule module;

    public C8968xb2660a09(TransportModule transportModule, InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<JsonMerger> interfaceC83974a2, InterfaceC83974a<Packer> interfaceC83974a3) {
        this.module = transportModule;
        this.gsonProvider = interfaceC83974a;
        this.mergerProvider = interfaceC83974a2;
        this.eventPackerProvider = interfaceC83974a3;
    }

    public static C8968xb2660a09 create(TransportModule transportModule, InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<JsonMerger> interfaceC83974a2, InterfaceC83974a<Packer> interfaceC83974a3) {
        return new C8968xb2660a09(transportModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static EventMerger eventMerger$clickstream_sdk_android_release(TransportModule transportModule, C19427e c19427e, JsonMerger jsonMerger, Packer packer) {
        return (EventMerger) C86010f.m270122e(transportModule.eventMerger$clickstream_sdk_android_release(c19427e, jsonMerger, packer));
    }

    @Override // xt3.InterfaceC83974a
    public EventMerger get() {
        return eventMerger$clickstream_sdk_android_release(this.module, this.gsonProvider.get(), this.mergerProvider.get(), this.eventPackerProvider.get());
    }
}
