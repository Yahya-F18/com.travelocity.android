package com.expedia.bookings.launch.referral.landing;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.launch.referral.FriendReferralLauncher;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.referral.ReferralCodeServiceManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LandingFriendViewModelImpl_Factory implements InterfaceC86007c<LandingFriendViewModelImpl> {
    private final InterfaceC83974a<FriendReferralLauncher> friendReferralLauncherProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ReferralCodeServiceManager> referralCodeServiceManagerProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public LandingFriendViewModelImpl_Factory(InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<ReferralCodeServiceManager> interfaceC83974a3, InterfaceC83974a<IUserStateManager> interfaceC83974a4, InterfaceC83974a<SignInLauncher> interfaceC83974a5, InterfaceC83974a<FriendReferralLauncher> interfaceC83974a6) {
        this.userLoginStateChangeListenerProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
        this.referralCodeServiceManagerProvider = interfaceC83974a3;
        this.userStateManagerProvider = interfaceC83974a4;
        this.signInLauncherProvider = interfaceC83974a5;
        this.friendReferralLauncherProvider = interfaceC83974a6;
    }

    public static LandingFriendViewModelImpl_Factory create(InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<ReferralCodeServiceManager> interfaceC83974a3, InterfaceC83974a<IUserStateManager> interfaceC83974a4, InterfaceC83974a<SignInLauncher> interfaceC83974a5, InterfaceC83974a<FriendReferralLauncher> interfaceC83974a6) {
        return new LandingFriendViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static LandingFriendViewModelImpl newInstance(UserLoginStateChangeListener userLoginStateChangeListener, PointOfSaleSource pointOfSaleSource, ReferralCodeServiceManager referralCodeServiceManager, IUserStateManager iUserStateManager, SignInLauncher signInLauncher, FriendReferralLauncher friendReferralLauncher) {
        return new LandingFriendViewModelImpl(userLoginStateChangeListener, pointOfSaleSource, referralCodeServiceManager, iUserStateManager, signInLauncher, friendReferralLauncher);
    }

    @Override // xt3.InterfaceC83974a
    public LandingFriendViewModelImpl get() {
        return newInstance(this.userLoginStateChangeListenerProvider.get(), this.pointOfSaleSourceProvider.get(), this.referralCodeServiceManagerProvider.get(), this.userStateManagerProvider.get(), this.signInLauncherProvider.get(), this.friendReferralLauncherProvider.get());
    }
}
