package com.expedia.bookings.launch.referral.invite;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.launch.referral.FriendReferralLauncher;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class InviteFriendDeepLinkUtil_Factory implements InterfaceC86007c<InviteFriendDeepLinkUtil> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<FriendReferralLauncher> friendReferralLauncherProvider;
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public InviteFriendDeepLinkUtil_Factory(InterfaceC83974a<NavUtilsWrapper> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<FriendReferralLauncher> interfaceC83974a4) {
        this.navUtilsProvider = interfaceC83974a;
        this.abTestEvaluatorProvider = interfaceC83974a2;
        this.userStateManagerProvider = interfaceC83974a3;
        this.friendReferralLauncherProvider = interfaceC83974a4;
    }

    public static InviteFriendDeepLinkUtil_Factory create(InterfaceC83974a<NavUtilsWrapper> interfaceC83974a, InterfaceC83974a<ABTestEvaluator> interfaceC83974a2, InterfaceC83974a<IUserStateManager> interfaceC83974a3, InterfaceC83974a<FriendReferralLauncher> interfaceC83974a4) {
        return new InviteFriendDeepLinkUtil_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static InviteFriendDeepLinkUtil newInstance(NavUtilsWrapper navUtilsWrapper, ABTestEvaluator aBTestEvaluator, IUserStateManager iUserStateManager, FriendReferralLauncher friendReferralLauncher) {
        return new InviteFriendDeepLinkUtil(navUtilsWrapper, aBTestEvaluator, iUserStateManager, friendReferralLauncher);
    }

    @Override // xt3.InterfaceC83974a
    public InviteFriendDeepLinkUtil get() {
        return newInstance(this.navUtilsProvider.get(), this.abTestEvaluatorProvider.get(), this.userStateManagerProvider.get(), this.friendReferralLauncherProvider.get());
    }
}
