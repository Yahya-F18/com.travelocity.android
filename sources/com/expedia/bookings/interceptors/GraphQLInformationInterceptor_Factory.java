package com.expedia.bookings.interceptors;

import com.expedia.bookings.androidcommon.ads.AdvertisingIdSource;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GraphQLInformationInterceptor_Factory implements InterfaceC86007c<GraphQLInformationInterceptor> {
    private final InterfaceC83974a<AdvertisingIdSource> advertisingIdSourceProvider;
    private final InterfaceC83974a<ApiInterceptorHeaderValueGenerator> apiInterceptorHeaderValueGeneratorProvider;
    private final InterfaceC83974a<AppTestingStateSource> appTestingStateSourceProvider;
    private final InterfaceC83974a<ServerXDebugTraceController> serverXDebugTraceControllerProvider;

    public GraphQLInformationInterceptor_Factory(InterfaceC83974a<ApiInterceptorHeaderValueGenerator> interfaceC83974a, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a2, InterfaceC83974a<AppTestingStateSource> interfaceC83974a3, InterfaceC83974a<AdvertisingIdSource> interfaceC83974a4) {
        this.apiInterceptorHeaderValueGeneratorProvider = interfaceC83974a;
        this.serverXDebugTraceControllerProvider = interfaceC83974a2;
        this.appTestingStateSourceProvider = interfaceC83974a3;
        this.advertisingIdSourceProvider = interfaceC83974a4;
    }

    public static GraphQLInformationInterceptor_Factory create(InterfaceC83974a<ApiInterceptorHeaderValueGenerator> interfaceC83974a, InterfaceC83974a<ServerXDebugTraceController> interfaceC83974a2, InterfaceC83974a<AppTestingStateSource> interfaceC83974a3, InterfaceC83974a<AdvertisingIdSource> interfaceC83974a4) {
        return new GraphQLInformationInterceptor_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static GraphQLInformationInterceptor newInstance(ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator, ServerXDebugTraceController serverXDebugTraceController, AppTestingStateSource appTestingStateSource, AdvertisingIdSource advertisingIdSource) {
        return new GraphQLInformationInterceptor(apiInterceptorHeaderValueGenerator, serverXDebugTraceController, appTestingStateSource, advertisingIdSource);
    }

    @Override // xt3.InterfaceC83974a
    public GraphQLInformationInterceptor get() {
        return newInstance(this.apiInterceptorHeaderValueGeneratorProvider.get(), this.serverXDebugTraceControllerProvider.get(), this.appTestingStateSourceProvider.get(), this.advertisingIdSourceProvider.get());
    }
}
