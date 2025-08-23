package com.expedia.creditcard.utils;

import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.deeplink.HomeDeepLinkParserHelper;
import com.expedia.bookings.deeplink.UniversalDeepLinkParser;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CreditCardInternalLinkRouter_Factory implements InterfaceC86007c<CreditCardInternalLinkRouter> {
    private final InterfaceC83974a<String> brandProvider;
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<HomeDeepLinkParserHelper> homeDeepLinkParserHelperProvider;
    private final InterfaceC83974a<UniversalDeepLinkParser> universalDeepLinkParserProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;
    private final InterfaceC83974a<EGWebViewLauncher> webViewLauncherProvider;

    public CreditCardInternalLinkRouter_Factory(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2, InterfaceC83974a<UniversalDeepLinkParser> interfaceC83974a3, InterfaceC83974a<HomeDeepLinkParserHelper> interfaceC83974a4, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a5, InterfaceC83974a<String> interfaceC83974a6) {
        this.deepLinkIntentFactoryProvider = interfaceC83974a;
        this.uriProvider = interfaceC83974a2;
        this.universalDeepLinkParserProvider = interfaceC83974a3;
        this.homeDeepLinkParserHelperProvider = interfaceC83974a4;
        this.webViewLauncherProvider = interfaceC83974a5;
        this.brandProvider = interfaceC83974a6;
    }

    public static CreditCardInternalLinkRouter_Factory create(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<UriProvider> interfaceC83974a2, InterfaceC83974a<UniversalDeepLinkParser> interfaceC83974a3, InterfaceC83974a<HomeDeepLinkParserHelper> interfaceC83974a4, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a5, InterfaceC83974a<String> interfaceC83974a6) {
        return new CreditCardInternalLinkRouter_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static CreditCardInternalLinkRouter newInstance(DeepLinkIntentFactory deepLinkIntentFactory, UriProvider uriProvider, UniversalDeepLinkParser universalDeepLinkParser, HomeDeepLinkParserHelper homeDeepLinkParserHelper, EGWebViewLauncher eGWebViewLauncher, String str) {
        return new CreditCardInternalLinkRouter(deepLinkIntentFactory, uriProvider, universalDeepLinkParser, homeDeepLinkParserHelper, eGWebViewLauncher, str);
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardInternalLinkRouter get() {
        return newInstance(this.deepLinkIntentFactoryProvider.get(), this.uriProvider.get(), this.universalDeepLinkParserProvider.get(), this.homeDeepLinkParserHelperProvider.get(), this.webViewLauncherProvider.get(), this.brandProvider.get());
    }
}
