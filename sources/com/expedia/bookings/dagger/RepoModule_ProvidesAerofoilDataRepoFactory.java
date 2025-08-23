package com.expedia.bookings.dagger;

import com.expedia.bookings.aerofoil.AerofoilApi;
import com.expedia.bookings.aerofoil.AerofoilRepo;
import com.expedia.bookings.androidcommon.cookiemanagement.util.ABOVCookieUtil;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.graphql.ContextInputProvider;
import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvidesAerofoilDataRepoFactory implements InterfaceC86007c<AerofoilRepo> {
    private final InterfaceC83974a<ABOVCookieUtil> abovCookieUtilProvider;
    private final InterfaceC83974a<AerofoilApi> aerofoilApiProvider;
    private final InterfaceC83974a<ContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<SDUIMojoDataFactory> mojoFactoryProvider;
    private final InterfaceC83974a<ServerXDebugTraceController> serverXDebugTraceControllerProvider;

    public RepoModule_ProvidesAerofoilDataRepoFactory(InterfaceC83974a<ContextInputProvider> interfaceC83974a, InterfaceC83974a<SDUIMojoDataFactory> interfaceC83974a2, InterfaceC83974a<ABOVCookieUtil> interfaceC83974a3, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a4, InterfaceC83974a<AerofoilApi> interfaceC83974a5) {
        this.contextInputProvider = interfaceC83974a;
        this.mojoFactoryProvider = interfaceC83974a2;
        this.abovCookieUtilProvider = interfaceC83974a3;
        this.serverXDebugTraceControllerProvider = interfaceC83974a4;
        this.aerofoilApiProvider = interfaceC83974a5;
    }

    public static RepoModule_ProvidesAerofoilDataRepoFactory create(InterfaceC83974a<ContextInputProvider> interfaceC83974a, InterfaceC83974a<SDUIMojoDataFactory> interfaceC83974a2, InterfaceC83974a<ABOVCookieUtil> interfaceC83974a3, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a4, InterfaceC83974a<AerofoilApi> interfaceC83974a5) {
        return new RepoModule_ProvidesAerofoilDataRepoFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AerofoilRepo providesAerofoilDataRepo(ContextInputProvider contextInputProvider, SDUIMojoDataFactory sDUIMojoDataFactory, ABOVCookieUtil aBOVCookieUtil, ServerXDebugTraceController serverXDebugTraceController, AerofoilApi aerofoilApi) {
        return (AerofoilRepo) C86010f.m270122e(RepoModule.INSTANCE.providesAerofoilDataRepo(contextInputProvider, sDUIMojoDataFactory, aBOVCookieUtil, serverXDebugTraceController, aerofoilApi));
    }

    @Override // xt3.InterfaceC83974a
    public AerofoilRepo get() {
        return providesAerofoilDataRepo(this.contextInputProvider.get(), this.mojoFactoryProvider.get(), this.abovCookieUtilProvider.get(), this.serverXDebugTraceControllerProvider.get(), this.aerofoilApiProvider.get());
    }
}
