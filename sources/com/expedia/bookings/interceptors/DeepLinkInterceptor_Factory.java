package com.expedia.bookings.interceptors;

import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.androidcommon.utils.DeeplinkTraceIdProvider;
import com.expedia.bookings.platformfeatures.user.ApiInterceptorHeaderValueGenerator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkInterceptor_Factory implements InterfaceC86007c<DeepLinkInterceptor> {
    private final InterfaceC83974a<ApiInterceptorHeaderValueGenerator> apiInterceptorHeaderValueGeneratorProvider;
    private final InterfaceC83974a<DeeplinkTraceIdProvider> deeplinkTraceIdProvider;
    private final InterfaceC83974a<PlatformEntryDataCollector> platformEntryDataCollectorProvider;

    public DeepLinkInterceptor_Factory(InterfaceC83974a<ApiInterceptorHeaderValueGenerator> interfaceC83974a, InterfaceC83974a<DeeplinkTraceIdProvider> interfaceC83974a2, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a3) {
        this.apiInterceptorHeaderValueGeneratorProvider = interfaceC83974a;
        this.deeplinkTraceIdProvider = interfaceC83974a2;
        this.platformEntryDataCollectorProvider = interfaceC83974a3;
    }

    public static DeepLinkInterceptor_Factory create(InterfaceC83974a<ApiInterceptorHeaderValueGenerator> interfaceC83974a, InterfaceC83974a<DeeplinkTraceIdProvider> interfaceC83974a2, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a3) {
        return new DeepLinkInterceptor_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static DeepLinkInterceptor newInstance(ApiInterceptorHeaderValueGenerator apiInterceptorHeaderValueGenerator, DeeplinkTraceIdProvider deeplinkTraceIdProvider, PlatformEntryDataCollector platformEntryDataCollector) {
        return new DeepLinkInterceptor(apiInterceptorHeaderValueGenerator, deeplinkTraceIdProvider, platformEntryDataCollector);
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkInterceptor get() {
        return newInstance(this.apiInterceptorHeaderValueGeneratorProvider.get(), this.deeplinkTraceIdProvider.get(), this.platformEntryDataCollectorProvider.get());
    }
}
