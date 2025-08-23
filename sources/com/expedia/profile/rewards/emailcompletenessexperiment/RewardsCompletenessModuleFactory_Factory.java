package com.expedia.profile.rewards.emailcompletenessexperiment;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.utils.RewardsTrackingProviderFactory;
import qw1.InterfaceC63254a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RewardsCompletenessModuleFactory_Factory implements InterfaceC86007c<RewardsCompletenessModuleFactory> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<InterfaceC63254a> profileCompletenessCardDismissManagerProvider;
    private final InterfaceC83974a<RewardsTrackingProviderFactory> trackingProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> upContextProvider;

    public RewardsCompletenessModuleFactory_Factory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<RewardsTrackingProviderFactory> interfaceC83974a2, InterfaceC83974a<InterfaceC63254a> interfaceC83974a3, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a4) {
        this.contextInputProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
        this.profileCompletenessCardDismissManagerProvider = interfaceC83974a3;
        this.upContextProvider = interfaceC83974a4;
    }

    public static RewardsCompletenessModuleFactory_Factory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<RewardsTrackingProviderFactory> interfaceC83974a2, InterfaceC83974a<InterfaceC63254a> interfaceC83974a3, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a4) {
        return new RewardsCompletenessModuleFactory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static RewardsCompletenessModuleFactory newInstance(BexApiContextInputProvider bexApiContextInputProvider, RewardsTrackingProviderFactory rewardsTrackingProviderFactory, InterfaceC63254a interfaceC63254a, UniversalProfileContextProvider universalProfileContextProvider) {
        return new RewardsCompletenessModuleFactory(bexApiContextInputProvider, rewardsTrackingProviderFactory, interfaceC63254a, universalProfileContextProvider);
    }

    @Override // xt3.InterfaceC83974a
    public RewardsCompletenessModuleFactory get() {
        return newInstance(this.contextInputProvider.get(), this.trackingProvider.get(), this.profileCompletenessCardDismissManagerProvider.get(), this.upContextProvider.get());
    }
}
