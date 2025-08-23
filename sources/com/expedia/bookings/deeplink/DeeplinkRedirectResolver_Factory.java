package com.expedia.bookings.deeplink;

import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.services.deeplinks.DeeplinkRedirectService;
import com.expedia.util.SystemTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeeplinkRedirectResolver_Factory implements InterfaceC86007c<DeeplinkRedirectResolver> {
    private final InterfaceC83974a<DeepLinkLogger> deepLinkLoggerProvider;
    private final InterfaceC83974a<DeeplinkRedirectService> deeplinkRedirectServiceProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<ShortlyHostnameSource> shortlyHostnameSourceProvider;
    private final InterfaceC83974a<SystemTimeSource> systemTimeSourceProvider;

    public DeeplinkRedirectResolver_Factory(InterfaceC83974a<DeeplinkRedirectService> interfaceC83974a, InterfaceC83974a<SystemTimeSource> interfaceC83974a2, InterfaceC83974a<ShortlyHostnameSource> interfaceC83974a3, InterfaceC83974a<FeatureSource> interfaceC83974a4, InterfaceC83974a<DeepLinkLogger> interfaceC83974a5) {
        this.deeplinkRedirectServiceProvider = interfaceC83974a;
        this.systemTimeSourceProvider = interfaceC83974a2;
        this.shortlyHostnameSourceProvider = interfaceC83974a3;
        this.featureSourceProvider = interfaceC83974a4;
        this.deepLinkLoggerProvider = interfaceC83974a5;
    }

    public static DeeplinkRedirectResolver_Factory create(InterfaceC83974a<DeeplinkRedirectService> interfaceC83974a, InterfaceC83974a<SystemTimeSource> interfaceC83974a2, InterfaceC83974a<ShortlyHostnameSource> interfaceC83974a3, InterfaceC83974a<FeatureSource> interfaceC83974a4, InterfaceC83974a<DeepLinkLogger> interfaceC83974a5) {
        return new DeeplinkRedirectResolver_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static DeeplinkRedirectResolver newInstance(DeeplinkRedirectService deeplinkRedirectService, SystemTimeSource systemTimeSource, ShortlyHostnameSource shortlyHostnameSource, FeatureSource featureSource, DeepLinkLogger deepLinkLogger) {
        return new DeeplinkRedirectResolver(deeplinkRedirectService, systemTimeSource, shortlyHostnameSource, featureSource, deepLinkLogger);
    }

    @Override // xt3.InterfaceC83974a
    public DeeplinkRedirectResolver get() {
        return newInstance(this.deeplinkRedirectServiceProvider.get(), this.systemTimeSourceProvider.get(), this.shortlyHostnameSourceProvider.get(), this.featureSourceProvider.get(), this.deepLinkLoggerProvider.get());
    }
}
