package com.p063eg.clickstream.dagger.modules;

import android.net.NetworkRequest;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.eg.clickstream.dagger.modules.TransportModule_ProvideNetworkRequest$clickstream_sdk_android_releaseFactory */
/* loaded from: classes12.dex */
public final class C8973x8369abb implements InterfaceC86007c<NetworkRequest> {
    private final TransportModule module;

    public C8973x8369abb(TransportModule transportModule) {
        this.module = transportModule;
    }

    public static C8973x8369abb create(TransportModule transportModule) {
        return new C8973x8369abb(transportModule);
    }

    public static NetworkRequest provideNetworkRequest$clickstream_sdk_android_release(TransportModule transportModule) {
        return (NetworkRequest) C86010f.m270122e(transportModule.provideNetworkRequest$clickstream_sdk_android_release());
    }

    @Override // xt3.InterfaceC83974a
    public NetworkRequest get() {
        return provideNetworkRequest$clickstream_sdk_android_release(this.module);
    }
}
