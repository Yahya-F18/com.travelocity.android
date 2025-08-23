package com.expedia.profile.analytics;

import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileAnalyticsLoggerImpl_Factory implements InterfaceC86007c<ProfileAnalyticsLoggerImpl> {
    private final InterfaceC83974a<AppAnalyticsFactory> appAnalyticsFactoryProvider;
    private final InterfaceC83974a<String> errorValueProvider;
    private final InterfaceC83974a<String> pageNameProvider;

    public ProfileAnalyticsLoggerImpl_Factory(InterfaceC83974a<AppAnalyticsFactory> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3) {
        this.appAnalyticsFactoryProvider = interfaceC83974a;
        this.pageNameProvider = interfaceC83974a2;
        this.errorValueProvider = interfaceC83974a3;
    }

    public static ProfileAnalyticsLoggerImpl_Factory create(InterfaceC83974a<AppAnalyticsFactory> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3) {
        return new ProfileAnalyticsLoggerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ProfileAnalyticsLoggerImpl newInstance(AppAnalyticsFactory appAnalyticsFactory, String str, String str2) {
        return new ProfileAnalyticsLoggerImpl(appAnalyticsFactory, str, str2);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileAnalyticsLoggerImpl get() {
        return newInstance(this.appAnalyticsFactoryProvider.get(), this.pageNameProvider.get(), this.errorValueProvider.get());
    }
}
