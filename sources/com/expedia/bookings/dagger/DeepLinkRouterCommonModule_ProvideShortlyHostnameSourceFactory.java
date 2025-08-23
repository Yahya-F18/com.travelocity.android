package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.ShortlyHostnameSource;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideShortlyHostnameSourceFactory implements InterfaceC86007c<ShortlyHostnameSource> {
    private final InterfaceC83974a<BaseFeatureConfiguration> configProvider;
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvideShortlyHostnameSourceFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.configProvider = interfaceC83974a;
    }

    public static DeepLinkRouterCommonModule_ProvideShortlyHostnameSourceFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a) {
        return new DeepLinkRouterCommonModule_ProvideShortlyHostnameSourceFactory(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static ShortlyHostnameSource provideShortlyHostnameSource(DeepLinkRouterCommonModule deepLinkRouterCommonModule, BaseFeatureConfiguration baseFeatureConfiguration) {
        return (ShortlyHostnameSource) C86010f.m270122e(deepLinkRouterCommonModule.provideShortlyHostnameSource(baseFeatureConfiguration));
    }

    @Override // xt3.InterfaceC83974a
    public ShortlyHostnameSource get() {
        return provideShortlyHostnameSource(this.module, this.configProvider.get());
    }
}
