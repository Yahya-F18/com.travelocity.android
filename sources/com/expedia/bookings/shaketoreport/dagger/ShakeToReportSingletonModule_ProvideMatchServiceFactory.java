package com.expedia.bookings.shaketoreport.dagger;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.shaketoreport.service.DirectWordApi;
import com.expedia.bookings.shaketoreport.service.ShakeToReportService;
import com.expedia.bookings.utils.BrandNameProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShakeToReportSingletonModule_ProvideMatchServiceFactory implements InterfaceC86007c<ShakeToReportService> {
    private final InterfaceC83974a<String> appVersionProvider;
    private final InterfaceC83974a<BrandNameProvider> brandProvider;
    private final InterfaceC83974a<DirectWordApi> directWordApiProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final ShakeToReportSingletonModule module;

    public ShakeToReportSingletonModule_ProvideMatchServiceFactory(ShakeToReportSingletonModule shakeToReportSingletonModule, InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<BrandNameProvider> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<DirectWordApi> interfaceC83974a4) {
        this.module = shakeToReportSingletonModule;
        this.appVersionProvider = interfaceC83974a;
        this.brandProvider = interfaceC83974a2;
        this.duaidProvider = interfaceC83974a3;
        this.directWordApiProvider = interfaceC83974a4;
    }

    public static ShakeToReportSingletonModule_ProvideMatchServiceFactory create(ShakeToReportSingletonModule shakeToReportSingletonModule, InterfaceC83974a<String> interfaceC83974a, InterfaceC83974a<BrandNameProvider> interfaceC83974a2, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a3, InterfaceC83974a<DirectWordApi> interfaceC83974a4) {
        return new ShakeToReportSingletonModule_ProvideMatchServiceFactory(shakeToReportSingletonModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ShakeToReportService provideMatchService(ShakeToReportSingletonModule shakeToReportSingletonModule, String str, BrandNameProvider brandNameProvider, DeviceUserAgentIdProvider deviceUserAgentIdProvider, DirectWordApi directWordApi) {
        return (ShakeToReportService) C86010f.m270122e(shakeToReportSingletonModule.provideMatchService(str, brandNameProvider, deviceUserAgentIdProvider, directWordApi));
    }

    @Override // xt3.InterfaceC83974a
    public ShakeToReportService get() {
        return provideMatchService(this.module, this.appVersionProvider.get(), this.brandProvider.get(), this.duaidProvider.get(), this.directWordApiProvider.get());
    }
}
