package com.expedia.profile.transformer;

import com.expedia.profile.action.resolver.SDUIActionResolver;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class EGDSSpannableTextToEGCTransformer_Factory implements InterfaceC86007c<EGDSSpannableTextToEGCTransformer> {
    private final InterfaceC83974a<SDUIActionResolver> actionResolverProvider;
    private final InterfaceC83974a<ProfileAnalyticsLogger> analyticsLoggerProvider;

    public EGDSSpannableTextToEGCTransformer_Factory(InterfaceC83974a<SDUIActionResolver> interfaceC83974a, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a2) {
        this.actionResolverProvider = interfaceC83974a;
        this.analyticsLoggerProvider = interfaceC83974a2;
    }

    public static EGDSSpannableTextToEGCTransformer_Factory create(InterfaceC83974a<SDUIActionResolver> interfaceC83974a, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a2) {
        return new EGDSSpannableTextToEGCTransformer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static EGDSSpannableTextToEGCTransformer newInstance(SDUIActionResolver sDUIActionResolver, ProfileAnalyticsLogger profileAnalyticsLogger) {
        return new EGDSSpannableTextToEGCTransformer(sDUIActionResolver, profileAnalyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public EGDSSpannableTextToEGCTransformer get() {
        return newInstance(this.actionResolverProvider.get(), this.analyticsLoggerProvider.get());
    }
}
