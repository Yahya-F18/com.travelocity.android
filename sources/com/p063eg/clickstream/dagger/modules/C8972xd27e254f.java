package com.p063eg.clickstream.dagger.modules;

import android.content.Context;
import android.net.NetworkRequest;
import com.p063eg.clickstream.android.ConnectivityObserver;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.eg.clickstream.dagger.modules.TransportModule_ProvideConnectivityObserver$clickstream_sdk_android_releaseFactory */
/* loaded from: classes12.dex */
public final class C8972xd27e254f implements InterfaceC86007c<ConnectivityObserver> {
    private final InterfaceC83974a<Context> contextProvider;
    private final TransportModule module;
    private final InterfaceC83974a<NetworkRequest> networkRequestProvider;

    public C8972xd27e254f(TransportModule transportModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<NetworkRequest> interfaceC83974a2) {
        this.module = transportModule;
        this.contextProvider = interfaceC83974a;
        this.networkRequestProvider = interfaceC83974a2;
    }

    public static C8972xd27e254f create(TransportModule transportModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<NetworkRequest> interfaceC83974a2) {
        return new C8972xd27e254f(transportModule, interfaceC83974a, interfaceC83974a2);
    }

    public static ConnectivityObserver provideConnectivityObserver$clickstream_sdk_android_release(TransportModule transportModule, Context context, NetworkRequest networkRequest) {
        return (ConnectivityObserver) C86010f.m270122e(transportModule.provideConnectivityObserver$clickstream_sdk_android_release(context, networkRequest));
    }

    @Override // xt3.InterfaceC83974a
    public ConnectivityObserver get() {
        return provideConnectivityObserver$clickstream_sdk_android_release(this.module, this.contextProvider.get(), this.networkRequestProvider.get());
    }
}
