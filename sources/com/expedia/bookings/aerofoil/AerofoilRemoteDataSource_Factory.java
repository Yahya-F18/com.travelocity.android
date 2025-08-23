package com.expedia.bookings.aerofoil;

import com.expedia.bookings.androidcommon.cookiemanagement.util.ABOVCookieUtil;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.graphql.ContextInputProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AerofoilRemoteDataSource_Factory implements InterfaceC86007c<AerofoilRemoteDataSource> {
    private final InterfaceC83974a<ABOVCookieUtil> abovCookieUtilProvider;
    private final InterfaceC83974a<AerofoilApi> apiProvider;
    private final InterfaceC83974a<ContextInputProvider> contextProvider;
    private final InterfaceC83974a<ServerXDebugTraceController> serverXDebugTraceControllerProvider;

    public AerofoilRemoteDataSource_Factory(InterfaceC83974a<AerofoilApi> interfaceC83974a, InterfaceC83974a<ContextInputProvider> interfaceC83974a2, InterfaceC83974a<ABOVCookieUtil> interfaceC83974a3, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a4) {
        this.apiProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
        this.abovCookieUtilProvider = interfaceC83974a3;
        this.serverXDebugTraceControllerProvider = interfaceC83974a4;
    }

    public static AerofoilRemoteDataSource_Factory create(InterfaceC83974a<AerofoilApi> interfaceC83974a, InterfaceC83974a<ContextInputProvider> interfaceC83974a2, InterfaceC83974a<ABOVCookieUtil> interfaceC83974a3, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a4) {
        return new AerofoilRemoteDataSource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AerofoilRemoteDataSource newInstance(AerofoilApi aerofoilApi, ContextInputProvider contextInputProvider, ABOVCookieUtil aBOVCookieUtil, ServerXDebugTraceController serverXDebugTraceController) {
        return new AerofoilRemoteDataSource(aerofoilApi, contextInputProvider, aBOVCookieUtil, serverXDebugTraceController);
    }

    @Override // xt3.InterfaceC83974a
    public AerofoilRemoteDataSource get() {
        return newInstance(this.apiProvider.get(), this.contextProvider.get(), this.abovCookieUtilProvider.get(), this.serverXDebugTraceControllerProvider.get());
    }
}
