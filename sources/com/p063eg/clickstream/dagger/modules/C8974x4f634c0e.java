package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.JsonMerger;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.eg.clickstream.dagger.modules.TransportModule_SchemaMerger$clickstream_sdk_android_releaseFactory */
/* loaded from: classes12.dex */
public final class C8974x4f634c0e implements InterfaceC86007c<JsonMerger> {
    private final TransportModule module;

    public C8974x4f634c0e(TransportModule transportModule) {
        this.module = transportModule;
    }

    public static C8974x4f634c0e create(TransportModule transportModule) {
        return new C8974x4f634c0e(transportModule);
    }

    public static JsonMerger schemaMerger$clickstream_sdk_android_release(TransportModule transportModule) {
        return (JsonMerger) C86010f.m270122e(transportModule.schemaMerger$clickstream_sdk_android_release());
    }

    @Override // xt3.InterfaceC83974a
    public JsonMerger get() {
        return schemaMerger$clickstream_sdk_android_release(this.module);
    }
}
