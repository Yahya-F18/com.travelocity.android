package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.DataCaptureTracker;
import com.p063eg.clickstream.event.DataCaptureEvent;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.eg.clickstream.dagger.modules.TransportModule_DataCaptureTracker$clickstream_sdk_android_releaseFactory */
/* loaded from: classes12.dex */
public final class C8967x8f80f94d implements InterfaceC86007c<DataCaptureTracker> {
    private final InterfaceC83974a<DataCaptureEvent.Builder> dataCaptureEventBuilderProvider;
    private final TransportModule module;

    public C8967x8f80f94d(TransportModule transportModule, InterfaceC83974a<DataCaptureEvent.Builder> interfaceC83974a) {
        this.module = transportModule;
        this.dataCaptureEventBuilderProvider = interfaceC83974a;
    }

    public static C8967x8f80f94d create(TransportModule transportModule, InterfaceC83974a<DataCaptureEvent.Builder> interfaceC83974a) {
        return new C8967x8f80f94d(transportModule, interfaceC83974a);
    }

    public static DataCaptureTracker dataCaptureTracker$clickstream_sdk_android_release(TransportModule transportModule, DataCaptureEvent.Builder builder) {
        return (DataCaptureTracker) C86010f.m270122e(transportModule.dataCaptureTracker$clickstream_sdk_android_release(builder));
    }

    @Override // xt3.InterfaceC83974a
    public DataCaptureTracker get() {
        return dataCaptureTracker$clickstream_sdk_android_release(this.module, this.dataCaptureEventBuilderProvider.get());
    }
}
