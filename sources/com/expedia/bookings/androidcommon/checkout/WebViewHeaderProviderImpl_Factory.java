package com.expedia.bookings.androidcommon.checkout;

import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class WebViewHeaderProviderImpl_Factory implements InterfaceC86007c<WebViewHeaderProviderImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<ServerXDebugTraceController> serverXDebugTraceControllerProvider;

    public WebViewHeaderProviderImpl_Factory(InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2) {
        this.serverXDebugTraceControllerProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
    }

    public static WebViewHeaderProviderImpl_Factory create(InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2) {
        return new WebViewHeaderProviderImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static WebViewHeaderProviderImpl newInstance(ServerXDebugTraceController serverXDebugTraceController, BuildConfigProvider buildConfigProvider) {
        return new WebViewHeaderProviderImpl(serverXDebugTraceController, buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public WebViewHeaderProviderImpl get() {
        return newInstance(this.serverXDebugTraceControllerProvider.get(), this.buildConfigProvider.get());
    }
}
