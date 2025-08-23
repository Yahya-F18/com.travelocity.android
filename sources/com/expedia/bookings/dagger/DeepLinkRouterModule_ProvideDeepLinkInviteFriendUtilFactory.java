package com.expedia.bookings.dagger;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.launch.referral.FriendReferralLauncher;
import com.expedia.bookings.launch.referral.invite.InviteFriendDeepLinkUtil;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideDeepLinkInviteFriendUtilFactory implements InterfaceC86007c<InviteFriendDeepLinkUtil> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<FriendReferralLauncher> friendReferralLauncherProvider;
    private final DeepLinkRouterModule module;
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public DeepLinkRouterModule_ProvideDeepLinkInviteFriendUtilFactory(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<FriendReferralLauncher> interfaceC83974a4) {
        this.module = deepLinkRouterModule;
        this.abTestEvaluatorProvider = interfaceC83974a;
        this.navUtilsWrapperProvider = interfaceC83974a2;
        this.userStateManagerProvider = interfaceC83974a3;
        this.friendReferralLauncherProvider = interfaceC83974a4;
    }

    public static DeepLinkRouterModule_ProvideDeepLinkInviteFriendUtilFactory create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<ABTestEvaluator> interfaceC83974a, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<FriendReferralLauncher> interfaceC83974a4) {
        return new DeepLinkRouterModule_ProvideDeepLinkInviteFriendUtilFactory(deepLinkRouterModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static InviteFriendDeepLinkUtil provideDeepLinkInviteFriendUtil(DeepLinkRouterModule deepLinkRouterModule, ABTestEvaluator aBTestEvaluator, NavUtilsWrapper navUtilsWrapper, IUserStateManager iUserStateManager, FriendReferralLauncher friendReferralLauncher) {
        return (InviteFriendDeepLinkUtil) C86010f.m270122e(deepLinkRouterModule.provideDeepLinkInviteFriendUtil(aBTestEvaluator, navUtilsWrapper, iUserStateManager, friendReferralLauncher));
    }

    @Override // xt3.InterfaceC83974a
    public InviteFriendDeepLinkUtil get() {
        return provideDeepLinkInviteFriendUtil(this.module, this.abTestEvaluatorProvider.get(), this.navUtilsWrapperProvider.get(), this.userStateManagerProvider.get(), this.friendReferralLauncherProvider.get());
    }
}
