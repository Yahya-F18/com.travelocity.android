package com.expedia.bookings.interceptors;

import com.expedia.bookings.androidcommon.ads.AdvertisingIdSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UISPrimeInterceptor_Factory implements InterfaceC86007c<UISPrimeInterceptor> {
    private final InterfaceC83974a<AdvertisingIdSource> advertisingIdSourceProvider;
    private final InterfaceC83974a<ApiInterceptorHeaderValueGenerator> apiInterceptorHeaderValueGeneratorProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<ServerXDebugTraceController> serverXDebugTraceControllerProvider;

    public UISPrimeInterceptor_Factory(InterfaceC83974a<AppTestingStateSource> interfaceC83974a, InterfaceC83974a<ApiInterceptorHeaderValueGenerator> interfaceC83974a2, InterfaceC83974a<AdvertisingIdSource> interfaceC83974a3, InterfaceC83974a<BuildConfigProvider> interfaceC83974a4, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a5) {
        this.appTestingStateSourceProvider = interfaceC83974a;
        this.apiInterceptorHeaderValueGeneratorProvider = interfaceC83974a2;
        this.advertisingIdSourceProvider = interfaceC83974a3;
        this.buildConfigProvider = interfaceC83974a4;
        this.serverXDebugTraceControllerProvider = interfaceC83974a5;
    }

    public static UISPrimeInterceptor_Factory create(InterfaceC83974a<AppTestingStateSource> interfaceC83974a, InterfaceC83974a<ApiInterceptorHeaderValueGenerator> interfaceC83974a2, InterfaceC83974a<AdvertisingIdSource> interfaceC83974a3, InterfaceC83974a<BuildConfigProvider> interfaceC83974a4, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a5) {
        return new UISPrimeInterceptor_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static UISPrimeInterceptor newInstance(AppTestingStateSource appTestingStateSource, ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator, AdvertisingIdSource advertisingIdSource, BuildConfigProvider buildConfigProvider, ServerXDebugTraceController serverXDebugTraceController) {
        return new UISPrimeInterceptor(appTestingStateSource, apiInterceptorHeaderValueGenerator, advertisingIdSource, buildConfigProvider, serverXDebugTraceController);
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeInterceptor get() {
        return newInstance(this.appTestingStateSourceProvider.get(), this.apiInterceptorHeaderValueGeneratorProvider.get(), this.advertisingIdSourceProvider.get(), this.buildConfigProvider.get(), this.serverXDebugTraceControllerProvider.get());
    }
}
