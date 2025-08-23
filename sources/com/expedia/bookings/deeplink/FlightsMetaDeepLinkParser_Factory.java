package com.expedia.bookings.deeplink;

import com.expedia.bookings.features.FeatureSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightsMetaDeepLinkParser_Factory implements InterfaceC86007c<FlightsMetaDeepLinkParser> {
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;

    public FlightsMetaDeepLinkParser_Factory(InterfaceC83974a<FeatureSource> interfaceC83974a) {
        this.featureSourceProvider = interfaceC83974a;
    }

    public static FlightsMetaDeepLinkParser_Factory create(InterfaceC83974a<FeatureSource> interfaceC83974a) {
        return new FlightsMetaDeepLinkParser_Factory(interfaceC83974a);
    }

    public static FlightsMetaDeepLinkParser newInstance(FeatureSource featureSource) {
        return new FlightsMetaDeepLinkParser(featureSource);
    }

    @Override // xt3.InterfaceC83974a
    public FlightsMetaDeepLinkParser get() {
        return newInstance(this.featureSourceProvider.get());
    }
}
