package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.serde.Packer;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.eg.clickstream.dagger.modules.TransportModule_EventPacker$clickstream_sdk_android_releaseFactory */
/* loaded from: classes12.dex */
public final class C8969x2556033d implements InterfaceC86007c<Packer> {
    private final TransportModule module;

    public C8969x2556033d(TransportModule transportModule) {
        this.module = transportModule;
    }

    public static C8969x2556033d create(TransportModule transportModule) {
        return new C8969x2556033d(transportModule);
    }

    public static Packer eventPacker$clickstream_sdk_android_release(TransportModule transportModule) {
        return (Packer) C86010f.m270122e(transportModule.eventPacker$clickstream_sdk_android_release());
    }

    @Override // xt3.InterfaceC83974a
    public Packer get() {
        return eventPacker$clickstream_sdk_android_release(this.module);
    }
}
