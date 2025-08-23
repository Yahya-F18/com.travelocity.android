package com.expedia.profile.transformer;

import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CheckBoxToEGCTransformer_Factory implements InterfaceC86007c<CheckBoxToEGCTransformer> {
    private final InterfaceC83974a<ProfileAnalyticsLogger> analyticsLoggerProvider;

    public CheckBoxToEGCTransformer_Factory(InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a) {
        this.analyticsLoggerProvider = interfaceC83974a;
    }

    public static CheckBoxToEGCTransformer_Factory create(InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a) {
        return new CheckBoxToEGCTransformer_Factory(interfaceC83974a);
    }

    public static CheckBoxToEGCTransformer newInstance(ProfileAnalyticsLogger profileAnalyticsLogger) {
        return new CheckBoxToEGCTransformer(profileAnalyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public CheckBoxToEGCTransformer get() {
        return newInstance(this.analyticsLoggerProvider.get());
    }
}
