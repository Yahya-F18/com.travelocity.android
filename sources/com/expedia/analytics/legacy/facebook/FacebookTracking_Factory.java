package com.expedia.analytics.legacy.facebook;

import com.expedia.bookings.features.FeatureSource;
import xt3.InterfaceC83974a;
import yh3.C85472o;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FacebookTracking_Factory implements InterfaceC86007c<FacebookTracking> {
    private final InterfaceC83974a<C85472o> facebookLoggerProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;

    public FacebookTracking_Factory(InterfaceC83974a<C85472o> interfaceC83974a, InterfaceC83974a<FeatureSource> interfaceC83974a2) {
        this.facebookLoggerProvider = interfaceC83974a;
        this.featureSourceProvider = interfaceC83974a2;
    }

    public static FacebookTracking_Factory create(InterfaceC83974a<C85472o> interfaceC83974a, InterfaceC83974a<FeatureSource> interfaceC83974a2) {
        return new FacebookTracking_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FacebookTracking newInstance(C85472o c85472o, FeatureSource featureSource) {
        return new FacebookTracking(c85472o, featureSource);
    }

    @Override // xt3.InterfaceC83974a
    public FacebookTracking get() {
        return newInstance(this.facebookLoggerProvider.get(), this.featureSourceProvider.get());
    }
}
