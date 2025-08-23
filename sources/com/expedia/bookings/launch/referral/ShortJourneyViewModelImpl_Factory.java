package com.expedia.bookings.launch.referral;

import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.loyalty.onboarding.onekeyonboarding.OneKeyOnboardingFlags;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.referral.ReferralCodeServiceManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ShortJourneyViewModelImpl_Factory implements InterfaceC86007c<ShortJourneyViewModelImpl> {
    private final InterfaceC83974a<FriendReferralOmnitureTracking> friendReferralOmnitureTrackingProvider;
    private final InterfaceC83974a<OneKeyOnboardingFlags> oneKeyOnboardingFlagsProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<RAFProvider> rafProvider;
    private final InterfaceC83974a<ReferralCodeServiceManager> referralCodeServiceManagerProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;
    private final InterfaceC83974a<UserLoginClosedListener> userLoginClosedListenerProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public ShortJourneyViewModelImpl_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<ReferralCodeServiceManager> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<SharedPreferences> interfaceC83974a4, InterfaceC83974a<SignInLauncher> interfaceC83974a5, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a6, InterfaceC83974a<OneKeyOnboardingFlags> interfaceC83974a7, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a8, InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a9, InterfaceC83974a<RAFProvider> interfaceC83974a10) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.referralCodeServiceManagerProvider = interfaceC83974a2;
        this.userLoginStateChangeListenerProvider = interfaceC83974a3;
        this.sharedPreferencesProvider = interfaceC83974a4;
        this.signInLauncherProvider = interfaceC83974a5;
        this.userStateManagerProvider = interfaceC83974a6;
        this.oneKeyOnboardingFlagsProvider = interfaceC83974a7;
        this.userLoginClosedListenerProvider = interfaceC83974a8;
        this.friendReferralOmnitureTrackingProvider = interfaceC83974a9;
        this.rafProvider = interfaceC83974a10;
    }

    public static ShortJourneyViewModelImpl_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<ReferralCodeServiceManager> interfaceC83974a2, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a3, InterfaceC83974a<SharedPreferences> interfaceC83974a4, InterfaceC83974a<SignInLauncher> interfaceC83974a5, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a6, InterfaceC83974a<OneKeyOnboardingFlags> interfaceC83974a7, InterfaceC83974a<UserLoginClosedListener> interfaceC83974a8, InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a9, InterfaceC83974a<RAFProvider> interfaceC83974a10) {
        return new ShortJourneyViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static ShortJourneyViewModelImpl newInstance(PointOfSaleSource pointOfSaleSource, ReferralCodeServiceManager referralCodeServiceManager, UserLoginStateChangeListener userLoginStateChangeListener, SharedPreferences sharedPreferences, SignInLauncher signInLauncher, IBaseUserStateManager iBaseUserStateManager, OneKeyOnboardingFlags oneKeyOnboardingFlags, UserLoginClosedListener userLoginClosedListener, FriendReferralOmnitureTracking friendReferralOmnitureTracking, RAFProvider rAFProvider) {
        return new ShortJourneyViewModelImpl(pointOfSaleSource, referralCodeServiceManager, userLoginStateChangeListener, sharedPreferences, signInLauncher, iBaseUserStateManager, oneKeyOnboardingFlags, userLoginClosedListener, friendReferralOmnitureTracking, rAFProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ShortJourneyViewModelImpl get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.referralCodeServiceManagerProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.sharedPreferencesProvider.get(), this.signInLauncherProvider.get(), this.userStateManagerProvider.get(), this.oneKeyOnboardingFlagsProvider.get(), this.userLoginClosedListenerProvider.get(), this.friendReferralOmnitureTrackingProvider.get(), this.rafProvider.get());
    }
}
