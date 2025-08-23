package com.expedia.bookings.interceptors;

import com.expedia.bookings.androidcommon.ads.AdvertisingIdSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator;
import com.expedia.bookings.server.EndpointProviderInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AdditionalInformationInterceptor_Factory implements InterfaceC86007c<AdditionalInformationInterceptor> {
    private final InterfaceC83974a<AdvertisingIdSource> advertisingIdSourceProvider;
    private final InterfaceC83974a<ApiInterceptorHeaderValueGenerator> apiInterceptorHeaderValueGeneratorProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<ServerXDebugTraceController> serverXDebugTraceControllerProvider;

    public AdditionalInformationInterceptor_Factory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<ApiInterceptorHeaderValueGenerator> interfaceC83974a2, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a3, InterfaceC83974a<AppTestingStateSource> interfaceC83974a4, InterfaceC83974a<AdvertisingIdSource> interfaceC83974a5) {
        this.endpointProvider = interfaceC83974a;
        this.apiInterceptorHeaderValueGeneratorProvider = interfaceC83974a2;
        this.serverXDebugTraceControllerProvider = interfaceC83974a3;
        this.appTestingStateSourceProvider = interfaceC83974a4;
        this.advertisingIdSourceProvider = interfaceC83974a5;
    }

    public static AdditionalInformationInterceptor_Factory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<ApiInterceptorHeaderValueGenerator> interfaceC83974a2, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a3, InterfaceC83974a<AppTestingStateSource> interfaceC83974a4, InterfaceC83974a<AdvertisingIdSource> interfaceC83974a5) {
        return new AdditionalInformationInterceptor_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static AdditionalInformationInterceptor newInstance(EndpointProviderInterface endpointProviderInterface, ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator, ServerXDebugTraceController serverXDebugTraceController, AppTestingStateSource appTestingStateSource, AdvertisingIdSource advertisingIdSource) {
        return new AdditionalInformationInterceptor(endpointProviderInterface, apiInterceptorHeaderValueGenerator, serverXDebugTraceController, appTestingStateSource, advertisingIdSource);
    }

    @Override // xt3.InterfaceC83974a
    public AdditionalInformationInterceptor get() {
        return newInstance(this.endpointProvider.get(), this.apiInterceptorHeaderValueGeneratorProvider.get(), this.serverXDebugTraceControllerProvider.get(), this.appTestingStateSourceProvider.get(), this.advertisingIdSourceProvider.get());
    }
}
