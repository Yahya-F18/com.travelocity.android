package com.expedia.profile.dagger;

import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.analytics.ProfileAnalyticsLoggerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideProfileAnalyticsLoggerFactory implements InterfaceC86007c<ProfileAnalyticsLogger> {
    private final InterfaceC83974a<ProfileAnalyticsLoggerImpl> loggerProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideProfileAnalyticsLoggerFactory(ProfileModule profileModule, InterfaceC83974a<ProfileAnalyticsLoggerImpl> interfaceC83974a) {
        this.module = profileModule;
        this.loggerProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideProfileAnalyticsLoggerFactory create(ProfileModule profileModule, InterfaceC83974a<ProfileAnalyticsLoggerImpl> interfaceC83974a) {
        return new ProfileModule_ProvideProfileAnalyticsLoggerFactory(profileModule, interfaceC83974a);
    }

    public static ProfileAnalyticsLogger provideProfileAnalyticsLogger(ProfileModule profileModule, ProfileAnalyticsLoggerImpl profileAnalyticsLoggerImpl) {
        return (ProfileAnalyticsLogger) C86010f.m270122e(profileModule.provideProfileAnalyticsLogger(profileAnalyticsLoggerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ProfileAnalyticsLogger get() {
        return provideProfileAnalyticsLogger(this.module, this.loggerProvider.get());
    }
}
