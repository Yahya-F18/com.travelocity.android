package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RepoModule_ProvideTripsTemplateRepoRateLimiterTimeoutFactory implements InterfaceC86007c<Long> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;

    public RepoModule_ProvideTripsTemplateRepoRateLimiterTimeoutFactory(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        this.buildConfigProvider = interfaceC83974a;
    }

    public static RepoModule_ProvideTripsTemplateRepoRateLimiterTimeoutFactory create(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        return new RepoModule_ProvideTripsTemplateRepoRateLimiterTimeoutFactory(interfaceC83974a);
    }

    public static long provideTripsTemplateRepoRateLimiterTimeout(BuildConfigProvider buildConfigProvider) {
        return RepoModule.INSTANCE.provideTripsTemplateRepoRateLimiterTimeout(buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public Long get() {
        return Long.valueOf(provideTripsTemplateRepoRateLimiterTimeout(this.buildConfigProvider.get()));
    }
}
