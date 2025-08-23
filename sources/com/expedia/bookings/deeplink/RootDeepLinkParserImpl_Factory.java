package com.expedia.bookings.deeplink;

import com.expedia.bookings.deeplink.hob.HobDeeplinkParser;
import com.expedia.bookings.deeplink.usertoken.MatchUserTokenManager;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RootDeepLinkParserImpl_Factory implements InterfaceC86007c<RootDeepLinkParserImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<DeepLinkParser> customDeepLinkParserProvider;
    private final InterfaceC83974a<DeepLinkLogger> deepLinkLoggerProvider;
    private final InterfaceC83974a<DeeplinkRedirectResolver> deeplinkRedirectResolverProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<HobDeeplinkParser> hobDeeplinkParserProvider;
    private final InterfaceC83974a<MatchUserTokenManager> matchUserTokenManagerProvider;
    private final InterfaceC83974a<DeepLinkParser> universalDeepLinkParserProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public RootDeepLinkParserImpl_Factory(InterfaceC83974a<DeepLinkParser> interfaceC83974a, InterfaceC83974a<DeepLinkParser> interfaceC83974a2, InterfaceC83974a<DeeplinkRedirectResolver> interfaceC83974a3, InterfaceC83974a<DeepLinkLogger> interfaceC83974a4, InterfaceC83974a<UserState> interfaceC83974a5, InterfaceC83974a<MatchUserTokenManager> interfaceC83974a6, InterfaceC83974a<FeatureSource> interfaceC83974a7, InterfaceC83974a<BuildConfigProvider> interfaceC83974a8, InterfaceC83974a<HobDeeplinkParser> interfaceC83974a9) {
        this.customDeepLinkParserProvider = interfaceC83974a;
        this.universalDeepLinkParserProvider = interfaceC83974a2;
        this.deeplinkRedirectResolverProvider = interfaceC83974a3;
        this.deepLinkLoggerProvider = interfaceC83974a4;
        this.userStateProvider = interfaceC83974a5;
        this.matchUserTokenManagerProvider = interfaceC83974a6;
        this.featureSourceProvider = interfaceC83974a7;
        this.buildConfigProvider = interfaceC83974a8;
        this.hobDeeplinkParserProvider = interfaceC83974a9;
    }

    public static RootDeepLinkParserImpl_Factory create(InterfaceC83974a<DeepLinkParser> interfaceC83974a, InterfaceC83974a<DeepLinkParser> interfaceC83974a2, InterfaceC83974a<DeeplinkRedirectResolver> interfaceC83974a3, InterfaceC83974a<DeepLinkLogger> interfaceC83974a4, InterfaceC83974a<UserState> interfaceC83974a5, InterfaceC83974a<MatchUserTokenManager> interfaceC83974a6, InterfaceC83974a<FeatureSource> interfaceC83974a7, InterfaceC83974a<BuildConfigProvider> interfaceC83974a8, InterfaceC83974a<HobDeeplinkParser> interfaceC83974a9) {
        return new RootDeepLinkParserImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static RootDeepLinkParserImpl newInstance(DeepLinkParser deepLinkParser, DeepLinkParser deepLinkParser2, DeeplinkRedirectResolver deeplinkRedirectResolver, DeepLinkLogger deepLinkLogger, UserState userState, MatchUserTokenManager matchUserTokenManager, FeatureSource featureSource, BuildConfigProvider buildConfigProvider, HobDeeplinkParser hobDeeplinkParser) {
        return new RootDeepLinkParserImpl(deepLinkParser, deepLinkParser2, deeplinkRedirectResolver, deepLinkLogger, userState, matchUserTokenManager, featureSource, buildConfigProvider, hobDeeplinkParser);
    }

    @Override // xt3.InterfaceC83974a
    public RootDeepLinkParserImpl get() {
        return newInstance(this.customDeepLinkParserProvider.get(), this.universalDeepLinkParserProvider.get(), this.deeplinkRedirectResolverProvider.get(), this.deepLinkLoggerProvider.get(), this.userStateProvider.get(), this.matchUserTokenManagerProvider.get(), this.featureSourceProvider.get(), this.buildConfigProvider.get(), this.hobDeeplinkParserProvider.get());
    }
}
