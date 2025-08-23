package com.expedia.performance.analytics.collector.p134v1.p135di;

import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.performance.analytics.collector.p134v1.service.DataStreamCollectorService;
import com.expedia.performance.providers.RumInstanceIdProvider;
import mr3.InterfaceC53109a;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.performance.analytics.collector.v1.di.PerformanceAnalyticsServiceModule_ProvideDataStreamCollectorServiceFactory */
/* loaded from: classes6.dex */
public final class C17115x90667acb implements InterfaceC86007c<DataStreamCollectorService> {
    private final InterfaceC83974a<AndroidNetworkConnectivity> androidNetworkConnectivityProvider;
    private final InterfaceC83974a<String> appVersionProvider;
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<PermissionsCheckProvider> permissionsCheckProvider;
    private final InterfaceC83974a<RumInstanceIdProvider> rumInstanceIdProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public C17115x90667acb(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<AndroidNetworkConnectivity> interfaceC83974a5, InterfaceC83974a<RumInstanceIdProvider> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<PermissionsCheckProvider> interfaceC83974a9) {
        this.endpointProvider = interfaceC83974a;
        this.appVersionProvider = interfaceC83974a2;
        this.clientProvider = interfaceC83974a3;
        this.deviceUserAgentIdProvider = interfaceC83974a4;
        this.androidNetworkConnectivityProvider = interfaceC83974a5;
        this.rumInstanceIdProvider = interfaceC83974a6;
        this.tnLEvaluatorProvider = interfaceC83974a7;
        this.systemEventLoggerProvider = interfaceC83974a8;
        this.permissionsCheckProvider = interfaceC83974a9;
    }

    public static C17115x90667acb create(InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<OkHttpClient> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<AndroidNetworkConnectivity> interfaceC83974a5, InterfaceC83974a<RumInstanceIdProvider> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7, InterfaceC83974a<SystemEventLogger> interfaceC83974a8, InterfaceC83974a<PermissionsCheckProvider> interfaceC83974a9) {
        return new C17115x90667acb(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static DataStreamCollectorService provideDataStreamCollectorService(EndpointProviderInterface endpointProviderInterface, String str, OkHttpClient okHttpClient, DeviceUserAgentIdProvider deviceUserAgentIdProvider, AndroidNetworkConnectivity androidNetworkConnectivity, RumInstanceIdProvider rumInstanceIdProvider, InterfaceC53109a<TnLEvaluator> interfaceC53109a, InterfaceC53109a<SystemEventLogger> interfaceC53109a2, PermissionsCheckProvider permissionsCheckProvider) {
        return (DataStreamCollectorService) C86010f.m270122e(PerformanceAnalyticsServiceModule.INSTANCE.provideDataStreamCollectorService(endpointProviderInterface, str, okHttpClient, deviceUserAgentIdProvider, androidNetworkConnectivity, rumInstanceIdProvider, interfaceC53109a, interfaceC53109a2, permissionsCheckProvider));
    }

    @Override // xt3.InterfaceC83974a
    public DataStreamCollectorService get() {
        return provideDataStreamCollectorService(this.endpointProvider.get(), this.appVersionProvider.get(), this.clientProvider.get(), this.deviceUserAgentIdProvider.get(), this.androidNetworkConnectivityProvider.get(), this.rumInstanceIdProvider.get(), C86006b.m270108a(this.tnLEvaluatorProvider), C86006b.m270108a(this.systemEventLoggerProvider), this.permissionsCheckProvider.get());
    }
}
