package com.expedia.bookings.shaketoreport.service;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.BrandNameProvider;
import ws3.AbstractC80857y;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShakeToReportService_Factory implements InterfaceC86007c<ShakeToReportService> {
    private final InterfaceC83974a<String> appVersionProvider;
    private final InterfaceC83974a<BrandNameProvider> brandProvider;
    private final InterfaceC83974a<DirectWordApi> directWordApiProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<AbstractC80857y> observeOnProvider;
    private final InterfaceC83974a<AbstractC80857y> subscribeOnProvider;

    public ShakeToReportService_Factory(InterfaceC83974a<DirectWordApi> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<BrandNameProvider> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5, InterfaceC83974a<AbstractC80857y> interfaceC83974a6) {
        this.directWordApiProvider = interfaceC83974a;
        this.appVersionProvider = interfaceC83974a2;
        this.brandProvider = interfaceC83974a3;
        this.duaidProvider = interfaceC83974a4;
        this.observeOnProvider = interfaceC83974a5;
        this.subscribeOnProvider = interfaceC83974a6;
    }

    public static ShakeToReportService_Factory create(InterfaceC83974a<DirectWordApi> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<BrandNameProvider> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<AbstractC80857y> interfaceC83974a5, InterfaceC83974a<AbstractC80857y> interfaceC83974a6) {
        return new ShakeToReportService_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static ShakeToReportService newInstance(DirectWordApi directWordApi, String str, BrandNameProvider brandNameProvider, DeviceUserAgentIdProvider deviceUserAgentIdProvider, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2) {
        return new ShakeToReportService(directWordApi, str, brandNameProvider, deviceUserAgentIdProvider, abstractC80857y, abstractC80857y2);
    }

    @Override // xt3.InterfaceC83974a
    public ShakeToReportService get() {
        return newInstance(this.directWordApiProvider.get(), this.appVersionProvider.get(), this.brandProvider.get(), this.duaidProvider.get(), this.observeOnProvider.get(), this.subscribeOnProvider.get());
    }
}
