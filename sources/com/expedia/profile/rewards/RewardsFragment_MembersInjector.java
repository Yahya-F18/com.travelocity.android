package com.expedia.profile.rewards;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.profile.SharedUIWrapper;
import com.expedia.profile.fragment.SharedUIFragment_MembersInjector;
import com.expedia.profile.rewards.emailcompletenessexperiment.RewardsCompletenessModuleFactory;
import com.expedia.profile.utils.RewardsTrackingProviderFactory;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class RewardsFragment_MembersInjector implements InterfaceC53110b<RewardsFragment> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<RewardsCompletenessModuleFactory> rewardsCompletenessModuleFactoryProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<RewardsTrackingProviderFactory> trackingProvider;
    private final InterfaceC83974a<SharedUIWrapper> uiWrapperProvider;

    public RewardsFragment_MembersInjector(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<RewardsTrackingProviderFactory> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<RewardsCompletenessModuleFactory> interfaceC83974a4, InterfaceC83974a<BuildConfigProvider> interfaceC83974a5) {
        this.uiWrapperProvider = interfaceC83974a;
        this.trackingProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
        this.rewardsCompletenessModuleFactoryProvider = interfaceC83974a4;
        this.buildConfigProvider = interfaceC83974a5;
    }

    public static InterfaceC53110b<RewardsFragment> create(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<RewardsTrackingProviderFactory> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<RewardsCompletenessModuleFactory> interfaceC83974a4, InterfaceC83974a<BuildConfigProvider> interfaceC83974a5) {
        return new RewardsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static void injectBuildConfigProvider(RewardsFragment rewardsFragment, BuildConfigProvider buildConfigProvider) {
        rewardsFragment.buildConfigProvider = buildConfigProvider;
    }

    public static void injectRewardsCompletenessModuleFactory(RewardsFragment rewardsFragment, RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory) {
        rewardsFragment.rewardsCompletenessModuleFactory = rewardsCompletenessModuleFactory;
    }

    public static void injectTnLEvaluator(RewardsFragment rewardsFragment, TnLEvaluator tnLEvaluator) {
        rewardsFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectTrackingProvider(RewardsFragment rewardsFragment, RewardsTrackingProviderFactory rewardsTrackingProviderFactory) {
        rewardsFragment.trackingProvider = rewardsTrackingProviderFactory;
    }

    public void injectMembers(RewardsFragment rewardsFragment) {
        SharedUIFragment_MembersInjector.injectUiWrapper(rewardsFragment, this.uiWrapperProvider.get());
        injectTrackingProvider(rewardsFragment, this.trackingProvider.get());
        injectTnLEvaluator(rewardsFragment, this.tnLEvaluatorProvider.get());
        injectRewardsCompletenessModuleFactory(rewardsFragment, this.rewardsCompletenessModuleFactoryProvider.get());
        injectBuildConfigProvider(rewardsFragment, this.buildConfigProvider.get());
    }
}
