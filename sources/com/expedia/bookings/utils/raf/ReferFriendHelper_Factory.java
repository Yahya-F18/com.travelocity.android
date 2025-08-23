package com.expedia.bookings.utils.raf;

import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.utils.IRAFGraphqlServiceRepo;
import com.expedia.bookings.utils.navigation.ReferFriendLauncher;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReferFriendHelper_Factory implements InterfaceC86007c<ReferFriendHelper> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<IRAFGraphqlServiceRepo> rafGraphqlServiceRepoProvider;
    private final InterfaceC83974a<ReferFriendLauncher> referFriendLauncherProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public ReferFriendHelper_Factory(InterfaceC83974a<IRAFGraphqlServiceRepo> interfaceC83974a, InterfaceC83974a<ReferFriendLauncher> interfaceC83974a2, InterfaceC83974a<FeatureSource> interfaceC83974a3, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5) {
        this.rafGraphqlServiceRepoProvider = interfaceC83974a;
        this.referFriendLauncherProvider = interfaceC83974a2;
        this.featureSourceProvider = interfaceC83974a3;
        this.userStateManagerProvider = interfaceC83974a4;
        this.abTestEvaluatorProvider = interfaceC83974a5;
    }

    public static ReferFriendHelper_Factory create(InterfaceC83974a<IRAFGraphqlServiceRepo> interfaceC83974a, InterfaceC83974a<ReferFriendLauncher> interfaceC83974a2, InterfaceC83974a<FeatureSource> interfaceC83974a3, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a4, InterfaceC83974a<ABTestEvaluator> interfaceC83974a5) {
        return new ReferFriendHelper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ReferFriendHelper newInstance(IRAFGraphqlServiceRepo iRAFGraphqlServiceRepo, ReferFriendLauncher referFriendLauncher, FeatureSource featureSource, IBaseUserStateManager iBaseUserStateManager, ABTestEvaluator aBTestEvaluator) {
        return new ReferFriendHelper(iRAFGraphqlServiceRepo, referFriendLauncher, featureSource, iBaseUserStateManager, aBTestEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ReferFriendHelper get() {
        return newInstance(this.rafGraphqlServiceRepoProvider.get(), this.referFriendLauncherProvider.get(), this.featureSourceProvider.get(), this.userStateManagerProvider.get(), this.abTestEvaluatorProvider.get());
    }
}
