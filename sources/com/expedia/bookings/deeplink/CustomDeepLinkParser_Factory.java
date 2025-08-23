package com.expedia.bookings.deeplink;

import com.expedia.bookings.features.FeatureSource;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CustomDeepLinkParser_Factory implements InterfaceC86007c<CustomDeepLinkParser> {
    private final InterfaceC83974a<Set<String>> configDomainsSetProvider;
    private final InterfaceC83974a<DeepLinkLogger> deepLinkLoggerProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<SharedItineraryDeepLinkParserHelper> sharedItineraryDeepLinkParserHelperProvider;
    private final InterfaceC83974a<TripsDeepLinkParserHelper> tripsDeepLinkParserHelperProvider;
    private final InterfaceC83974a<DeepLinkParser> tripsDeepLinkParserProvider;
    private final InterfaceC83974a<VrboDeepLinkParserHelper> vrboDeepLinkParserHelperProvider;

    public CustomDeepLinkParser_Factory(InterfaceC83974a<TripsDeepLinkParserHelper> interfaceC83974a, InterfaceC83974a<VrboDeepLinkParserHelper> interfaceC83974a2, InterfaceC83974a<SharedItineraryDeepLinkParserHelper> interfaceC83974a3, InterfaceC83974a<DeepLinkParser> interfaceC83974a4, InterfaceC83974a<Set<String>> interfaceC83974a5, InterfaceC83974a<DeepLinkLogger> interfaceC83974a6, InterfaceC83974a<FeatureSource> interfaceC83974a7) {
        this.tripsDeepLinkParserHelperProvider = interfaceC83974a;
        this.vrboDeepLinkParserHelperProvider = interfaceC83974a2;
        this.sharedItineraryDeepLinkParserHelperProvider = interfaceC83974a3;
        this.tripsDeepLinkParserProvider = interfaceC83974a4;
        this.configDomainsSetProvider = interfaceC83974a5;
        this.deepLinkLoggerProvider = interfaceC83974a6;
        this.featureSourceProvider = interfaceC83974a7;
    }

    public static CustomDeepLinkParser_Factory create(InterfaceC83974a<TripsDeepLinkParserHelper> interfaceC83974a, InterfaceC83974a<VrboDeepLinkParserHelper> interfaceC83974a2, InterfaceC83974a<SharedItineraryDeepLinkParserHelper> interfaceC83974a3, InterfaceC83974a<DeepLinkParser> interfaceC83974a4, InterfaceC83974a<Set<String>> interfaceC83974a5, InterfaceC83974a<DeepLinkLogger> interfaceC83974a6, InterfaceC83974a<FeatureSource> interfaceC83974a7) {
        return new CustomDeepLinkParser_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static CustomDeepLinkParser newInstance(TripsDeepLinkParserHelper tripsDeepLinkParserHelper, VrboDeepLinkParserHelper vrboDeepLinkParserHelper, SharedItineraryDeepLinkParserHelper sharedItineraryDeepLinkParserHelper, DeepLinkParser deepLinkParser, Set<String> set, DeepLinkLogger deepLinkLogger, FeatureSource featureSource) {
        return new CustomDeepLinkParser(tripsDeepLinkParserHelper, vrboDeepLinkParserHelper, sharedItineraryDeepLinkParserHelper, deepLinkParser, set, deepLinkLogger, featureSource);
    }

    @Override // xt3.InterfaceC83974a
    public CustomDeepLinkParser get() {
        return newInstance(this.tripsDeepLinkParserHelperProvider.get(), this.vrboDeepLinkParserHelperProvider.get(), this.sharedItineraryDeepLinkParserHelperProvider.get(), this.tripsDeepLinkParserProvider.get(), this.configDomainsSetProvider.get(), this.deepLinkLoggerProvider.get(), this.featureSourceProvider.get());
    }
}
