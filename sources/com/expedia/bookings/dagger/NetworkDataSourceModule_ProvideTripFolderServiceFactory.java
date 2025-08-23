package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.TripFolderService;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkDataSourceModule_ProvideTripFolderServiceFactory implements InterfaceC86007c<TripFolderService> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<Interceptor> interceptorProvider;
    private final InterfaceC83974a<Interceptor> satelliteInterceptorProvider;

    public NetworkDataSourceModule_ProvideTripFolderServiceFactory(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5, InterfaceC83974a<Context> interfaceC83974a6) {
        this.endpointProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.satelliteInterceptorProvider = interfaceC83974a4;
        this.abTestEvaluatorProvider = interfaceC83974a5;
        this.contextProvider = interfaceC83974a6;
    }

    public static NetworkDataSourceModule_ProvideTripFolderServiceFactory create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<Interceptor> interfaceC83974a3, InterfaceC83974a<Interceptor> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5, InterfaceC83974a<Context> interfaceC83974a6) {
        return new NetworkDataSourceModule_ProvideTripFolderServiceFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static TripFolderService provideTripFolderService(EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2, ABTestEvaluator aBTestEvaluator, Context context) {
        return (TripFolderService) C86010f.m270122e(NetworkDataSourceModule.INSTANCE.provideTripFolderService(endpointProviderInterface, okHttpClient, interceptor, interceptor2, aBTestEvaluator, context));
    }

    @Override // xt3.InterfaceC83974a
    public TripFolderService get() {
        return provideTripFolderService(this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get(), this.satelliteInterceptorProvider.get(), this.abTestEvaluatorProvider.get(), this.contextProvider.get());
    }
}
