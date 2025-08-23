package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.CustomDeepLinkParser;
import com.expedia.bookings.deeplink.DeepLinkParser;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideCustomDeepLinkParserFactory implements InterfaceC86007c<DeepLinkParser> {
    private final InterfaceC83974a<CustomDeepLinkParser> customParserProvider;
    private final DeepLinkRouterCommonModule module;

    public DeepLinkRouterCommonModule_ProvideCustomDeepLinkParserFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<CustomDeepLinkParser> interfaceC83974a) {
        this.module = deepLinkRouterCommonModule;
        this.customParserProvider = interfaceC83974a;
    }

    public static DeepLinkRouterCommonModule_ProvideCustomDeepLinkParserFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<CustomDeepLinkParser> interfaceC83974a) {
        return new DeepLinkRouterCommonModule_ProvideCustomDeepLinkParserFactory(deepLinkRouterCommonModule, interfaceC83974a);
    }

    public static DeepLinkParser provideCustomDeepLinkParser(DeepLinkRouterCommonModule deepLinkRouterCommonModule, CustomDeepLinkParser customDeepLinkParser) {
        return (DeepLinkParser) C86010f.m270122e(deepLinkRouterCommonModule.provideCustomDeepLinkParser(customDeepLinkParser));
    }

    @Override // xt3.InterfaceC83974a
    public DeepLinkParser get() {
        return provideCustomDeepLinkParser(this.module, this.customParserProvider.get());
    }
}
