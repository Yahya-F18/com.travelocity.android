package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.deeplink.DeeplinkRedirectResolver;
import com.expedia.bookings.deeplink.ShortlyHostnameSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.services.deeplinks.DeeplinkRedirectService;
import com.expedia.util.SystemTimeSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DeepLinkRouterModule_ProvideDeeplinkRedirectResolver$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10799x1971cfde implements InterfaceC86007c<DeeplinkRedirectResolver> {
    private final InterfaceC83974a<DeepLinkLogger> deepLinkLoggerProvider;
    private final InterfaceC83974a<DeeplinkRedirectService> deeplinkRedirectServiceProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final DeepLinkRouterModule module;
    private final InterfaceC83974a<ShortlyHostnameSource> shortlyHostnameSourceProvider;
    private final InterfaceC83974a<SystemTimeSource> systemTimeSourceProvider;

    public C10799x1971cfde(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<DeeplinkRedirectService> interfaceC83974a, InterfaceC83974a<SystemTimeSource> interfaceC83974a2, InterfaceC83974a<ShortlyHostnameSource> interfaceC83974a3, InterfaceC83974a<FeatureSource> interfaceC83974a4, InterfaceC83974a<DeepLinkLogger> interfaceC83974a5) {
        this.module = deepLinkRouterModule;
        this.deeplinkRedirectServiceProvider = interfaceC83974a;
        this.systemTimeSourceProvider = interfaceC83974a2;
        this.shortlyHostnameSourceProvider = interfaceC83974a3;
        this.featureSourceProvider = interfaceC83974a4;
        this.deepLinkLoggerProvider = interfaceC83974a5;
    }

    public static C10799x1971cfde create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<DeeplinkRedirectService> interfaceC83974a, InterfaceC83974a<SystemTimeSource> interfaceC83974a2, InterfaceC83974a<ShortlyHostnameSource> interfaceC83974a3, InterfaceC83974a<FeatureSource> interfaceC83974a4, InterfaceC83974a<DeepLinkLogger> interfaceC83974a5) {
        return new C10799x1971cfde(deepLinkRouterModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static DeeplinkRedirectResolver provideDeeplinkRedirectResolver$project_travelocityRelease(DeepLinkRouterModule deepLinkRouterModule, DeeplinkRedirectService deeplinkRedirectService, SystemTimeSource systemTimeSource, ShortlyHostnameSource shortlyHostnameSource, FeatureSource featureSource, DeepLinkLogger deepLinkLogger) {
        return (DeeplinkRedirectResolver) C86010f.m270122e(deepLinkRouterModule.provideDeeplinkRedirectResolver$project_travelocityRelease(deeplinkRedirectService, systemTimeSource, shortlyHostnameSource, featureSource, deepLinkLogger));
    }

    @Override // xt3.InterfaceC83974a
    public DeeplinkRedirectResolver get() {
        return provideDeeplinkRedirectResolver$project_travelocityRelease(this.module, this.deeplinkRedirectServiceProvider.get(), this.systemTimeSourceProvider.get(), this.shortlyHostnameSourceProvider.get(), this.featureSourceProvider.get(), this.deepLinkLoggerProvider.get());
    }
}
