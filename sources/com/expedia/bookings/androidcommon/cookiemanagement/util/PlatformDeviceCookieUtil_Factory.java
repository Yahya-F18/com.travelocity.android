package com.expedia.bookings.androidcommon.cookiemanagement.util;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PlatformDeviceCookieUtil_Factory implements InterfaceC86007c<PlatformDeviceCookieUtil> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<EGCookieHandler> egCookieHandlerProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> featureConfigurationProvider;

    public PlatformDeviceCookieUtil_Factory(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<EGCookieHandler> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3) {
        this.deviceUserAgentIdProvider = interfaceC83974a;
        this.egCookieHandlerProvider = interfaceC83974a2;
        this.featureConfigurationProvider = interfaceC83974a3;
    }

    public static PlatformDeviceCookieUtil_Factory create(InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a, InterfaceC83974a<EGCookieHandler> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3) {
        return new PlatformDeviceCookieUtil_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PlatformDeviceCookieUtil newInstance(DeviceUserAgentIdProvider deviceUserAgentIdProvider, EGCookieHandler eGCookieHandler, ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        return new PlatformDeviceCookieUtil(deviceUserAgentIdProvider, eGCookieHandler, productFlavourFeatureConfig);
    }

    @Override // xt3.InterfaceC83974a
    public PlatformDeviceCookieUtil get() {
        return newInstance(this.deviceUserAgentIdProvider.get(), this.egCookieHandlerProvider.get(), this.featureConfigurationProvider.get());
    }
}
