package com.expedia.bookings.dagger;

import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.deeplink.DeepLinkParser;
import com.expedia.bookings.deeplink.DeeplinkRedirectResolver;
import com.expedia.bookings.deeplink.RootDeepLinkParser;
import com.expedia.bookings.deeplink.UniversalDeepLinkParser;
import com.expedia.bookings.deeplink.hob.HobDeeplinkParser;
import com.expedia.bookings.deeplink.usertoken.MatchUserTokenManager;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterCommonModule_ProvideRootDeepLinkParserFactory implements InterfaceC86007c<RootDeepLinkParser> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<DeepLinkParser> customDeepLinkParserProvider;
    private final InterfaceC83974a<DeepLinkLogger> deepLinkLoggerProvider;
    private final InterfaceC83974a<DeeplinkRedirectResolver> deeplinkRedirectResolverProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<HobDeeplinkParser> hobDeeplinkParserProvider;
    private final InterfaceC83974a<MatchUserTokenManager> matchUserTokenManagerProvider;
    private final DeepLinkRouterCommonModule module;
    private final InterfaceC83974a<UniversalDeepLinkParser> universalDeepLinkParserProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public DeepLinkRouterCommonModule_ProvideRootDeepLinkParserFactory(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<DeepLinkParser> interfaceC83974a, InterfaceC83974a<UniversalDeepLinkParser> interfaceC83974a2, InterfaceC83974a<DeeplinkRedirectResolver> interfaceC83974a3, InterfaceC83974a<DeepLinkLogger> interfaceC83974a4, InterfaceC83974a<UserState> interfaceC83974a5, InterfaceC83974a<BuildConfigProvider> interfaceC83974a6, InterfaceC83974a<MatchUserTokenManager> interfaceC83974a7, InterfaceC83974a<FeatureSource> interfaceC83974a8, InterfaceC83974a<HobDeeplinkParser> interfaceC83974a9) {
        this.module = deepLinkRouterCommonModule;
        this.customDeepLinkParserProvider = interfaceC83974a;
        this.universalDeepLinkParserProvider = interfaceC83974a2;
        this.deeplinkRedirectResolverProvider = interfaceC83974a3;
        this.deepLinkLoggerProvider = interfaceC83974a4;
        this.userStateProvider = interfaceC83974a5;
        this.buildConfigProvider = interfaceC83974a6;
        this.matchUserTokenManagerProvider = interfaceC83974a7;
        this.featureSourceProvider = interfaceC83974a8;
        this.hobDeeplinkParserProvider = interfaceC83974a9;
    }

    public static DeepLinkRouterCommonModule_ProvideRootDeepLinkParserFactory create(DeepLinkRouterCommonModule deepLinkRouterCommonModule, InterfaceC83974a<DeepLinkParser> interfaceC83974a, InterfaceC83974a<UniversalDeepLinkParser> interfaceC83974a2, InterfaceC83974a<DeeplinkRedirectResolver> interfaceC83974a3, InterfaceC83974a<DeepLinkLogger> interfaceC83974a4, InterfaceC83974a<UserState> interfaceC83974a5, InterfaceC83974a<BuildConfigProvider> interfaceC83974a6, InterfaceC83974a<MatchUserTokenManager> interfaceC83974a7, InterfaceC83974a<FeatureSource> interfaceC83974a8, InterfaceC83974a<HobDeeplinkParser> interfaceC83974a9) {
        return new DeepLinkRouterCommonModule_ProvideRootDeepLinkParserFactory(deepLinkRouterCommonModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static RootDeepLinkParser provideRootDeepLinkParser(DeepLinkRouterCommonModule deepLinkRouterCommonModule, DeepLinkParser deepLinkParser, UniversalDeepLinkParser universalDeepLinkParser, DeeplinkRedirectResolver deeplinkRedirectResolver, DeepLinkLogger deepLinkLogger, UserState userState, BuildConfigProvider buildConfigProvider, MatchUserTokenManager matchUserTokenManager, FeatureSource featureSource, HobDeeplinkParser hobDeeplinkParser) {
        return (RootDeepLinkParser) C86010f.m270122e(deepLinkRouterCommonModule.provideRootDeepLinkParser(deepLinkParser, universalDeepLinkParser, deeplinkRedirectResolver, deepLinkLogger, userState, buildConfigProvider, matchUserTokenManager, featureSource, hobDeeplinkParser));
    }

    @Override // xt3.InterfaceC83974a
    public RootDeepLinkParser get() {
        return provideRootDeepLinkParser(this.module, this.customDeepLinkParserProvider.get(), this.universalDeepLinkParserProvider.get(), this.deeplinkRedirectResolverProvider.get(), this.deepLinkLoggerProvider.get(), this.userStateProvider.get(), this.buildConfigProvider.get(), this.matchUserTokenManagerProvider.get(), this.featureSourceProvider.get(), this.hobDeeplinkParserProvider.get());
    }
}
