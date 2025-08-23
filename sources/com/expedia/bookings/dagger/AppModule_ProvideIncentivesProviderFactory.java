package com.expedia.bookings.dagger;

import com.expedia.bookings.launch.incentives.IncentivesProvider;
import com.expedia.bookings.p076di.IncentiveProviderSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideIncentivesProviderFactory implements InterfaceC86007c<IncentiveProviderSource> {
    private final InterfaceC83974a<IncentivesProvider> implProvider;

    public AppModule_ProvideIncentivesProviderFactory(InterfaceC83974a<IncentivesProvider> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideIncentivesProviderFactory create(InterfaceC83974a<IncentivesProvider> interfaceC83974a) {
        return new AppModule_ProvideIncentivesProviderFactory(interfaceC83974a);
    }

    public static IncentiveProviderSource provideIncentivesProvider(IncentivesProvider incentivesProvider) {
        return (IncentiveProviderSource) C86010f.m270122e(AppModule.INSTANCE.provideIncentivesProvider(incentivesProvider));
    }

    @Override // xt3.InterfaceC83974a
    public IncentiveProviderSource get() {
        return provideIncentivesProvider(this.implProvider.get());
    }
}
