package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.cookiemanagement.JDKCookieManagerWrapper;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.utils.ICookieManager;
import com.expedia.bookings.utils.PersistentCookieManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NetworkModule_ProvidePersistentCookieManagerFactory implements InterfaceC86007c<PersistentCookieManager> {
    private final InterfaceC83974a<ICookieManager> androidCookieManagerProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<NonFatalLogger> nonFatalLoggerProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> productFlavourFeatureConfigProvider;
    private final InterfaceC83974a<JDKCookieManagerWrapper> wrapperProvider;

    public NetworkModule_ProvidePersistentCookieManagerFactory(InterfaceC83974a<NonFatalLogger> interfaceC83974a, InterfaceC83974a<ICookieManager> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3, InterfaceC83974a<JDKCookieManagerWrapper> interfaceC83974a4, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a5) {
        this.nonFatalLoggerProvider = interfaceC83974a;
        this.androidCookieManagerProvider = interfaceC83974a2;
        this.productFlavourFeatureConfigProvider = interfaceC83974a3;
        this.wrapperProvider = interfaceC83974a4;
        this.deviceUserAgentIdProvider = interfaceC83974a5;
    }

    public static NetworkModule_ProvidePersistentCookieManagerFactory create(InterfaceC83974a<NonFatalLogger> interfaceC83974a, InterfaceC83974a<ICookieManager> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3, InterfaceC83974a<JDKCookieManagerWrapper> interfaceC83974a4, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a5) {
        return new NetworkModule_ProvidePersistentCookieManagerFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static PersistentCookieManager providePersistentCookieManager(NonFatalLogger nonFatalLogger, ICookieManager iCookieManager, ProductFlavourFeatureConfig productFlavourFeatureConfig, JDKCookieManagerWrapper jDKCookieManagerWrapper, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        return (PersistentCookieManager) C86010f.m270122e(NetworkModule.INSTANCE.providePersistentCookieManager(nonFatalLogger, iCookieManager, productFlavourFeatureConfig, jDKCookieManagerWrapper, deviceUserAgentIdProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PersistentCookieManager get() {
        return providePersistentCookieManager(this.nonFatalLoggerProvider.get(), this.androidCookieManagerProvider.get(), this.productFlavourFeatureConfigProvider.get(), this.wrapperProvider.get(), this.deviceUserAgentIdProvider.get());
    }
}
