package com.expedia.analytics.dagger;

import com.expedia.analytics.legacy.facebook.FacebookTracking;
import com.expedia.analytics.legacy.facebook.IFacebookTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FacebookAnalyticsModule_ProvideFacebookTrackingFactory implements InterfaceC86007c<IFacebookTracking> {
    private final InterfaceC83974a<FacebookTracking> implProvider;
    private final FacebookAnalyticsModule module;

    public FacebookAnalyticsModule_ProvideFacebookTrackingFactory(FacebookAnalyticsModule facebookAnalyticsModule, InterfaceC83974a<FacebookTracking> interfaceC83974a) {
        this.module = facebookAnalyticsModule;
        this.implProvider = interfaceC83974a;
    }

    public static FacebookAnalyticsModule_ProvideFacebookTrackingFactory create(FacebookAnalyticsModule facebookAnalyticsModule, InterfaceC83974a<FacebookTracking> interfaceC83974a) {
        return new FacebookAnalyticsModule_ProvideFacebookTrackingFactory(facebookAnalyticsModule, interfaceC83974a);
    }

    public static IFacebookTracking provideFacebookTracking(FacebookAnalyticsModule facebookAnalyticsModule, FacebookTracking facebookTracking) {
        return (IFacebookTracking) C86010f.m270122e(facebookAnalyticsModule.provideFacebookTracking(facebookTracking));
    }

    @Override // xt3.InterfaceC83974a
    public IFacebookTracking get() {
        return provideFacebookTracking(this.module, this.implProvider.get());
    }
}
