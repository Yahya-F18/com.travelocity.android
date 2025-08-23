package com.expedia.bookings.dagger;

import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.IRAFGraphqlServiceRepo;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expedia.bookings.utils.navigation.ReferFriendLauncher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationRAFDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10866x746c3060 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<EGLayoutInflater> inflaterSourceProvider;
    private final InterfaceC83974a<ItinConfirmationTracking> itinConfirmationTrackingProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<IRAFGraphqlServiceRepo> rafGraphqlServiceRepoProvider;
    private final InterfaceC83974a<ReferFriendLauncher> referFriendLauncherProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public C10866x746c3060(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<IRAFGraphqlServiceRepo> interfaceC83974a3, InterfaceC83974a<ReferFriendLauncher> interfaceC83974a4, InterfaceC83974a<FeatureSource> interfaceC83974a5, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a6, InterfaceC83974a<ABTestEvaluator> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8) {
        this.module = itinConfirmationScreenModule;
        this.inflaterSourceProvider = interfaceC83974a;
        this.itinConfirmationTrackingProvider = interfaceC83974a2;
        this.rafGraphqlServiceRepoProvider = interfaceC83974a3;
        this.referFriendLauncherProvider = interfaceC83974a4;
        this.featureSourceProvider = interfaceC83974a5;
        this.userStateManagerProvider = interfaceC83974a6;
        this.abTestEvaluatorProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
    }

    public static C10866x746c3060 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<IRAFGraphqlServiceRepo> interfaceC83974a3, InterfaceC83974a<ReferFriendLauncher> interfaceC83974a4, InterfaceC83974a<FeatureSource> interfaceC83974a5, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a6, InterfaceC83974a<ABTestEvaluator> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8) {
        return new C10866x746c3060(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static IViewAdapterDelegate provideItinConfirmationRAFDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, EGLayoutInflater eGLayoutInflater, ItinConfirmationTracking itinConfirmationTracking, IRAFGraphqlServiceRepo iRAFGraphqlServiceRepo, ReferFriendLauncher referFriendLauncher, FeatureSource featureSource, IBaseUserStateManager iBaseUserStateManager, ABTestEvaluator aBTestEvaluator, TnLEvaluator tnLEvaluator) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationRAFDelegate$trips_release(eGLayoutInflater, itinConfirmationTracking, iRAFGraphqlServiceRepo, referFriendLauncher, featureSource, iBaseUserStateManager, aBTestEvaluator, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItinConfirmationRAFDelegate$trips_release(this.module, this.inflaterSourceProvider.get(), this.itinConfirmationTrackingProvider.get(), this.rafGraphqlServiceRepoProvider.get(), this.referFriendLauncherProvider.get(), this.featureSourceProvider.get(), this.userStateManagerProvider.get(), this.abTestEvaluatorProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
