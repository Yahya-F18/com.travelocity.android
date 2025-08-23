package com.expedia.bookings.dagger;

import com.expedia.bookings.launch.referral.FriendReferralLauncher;
import com.expedia.bookings.launch.referral.FriendReferralLauncherImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideFriendReferralLauncherFactory implements InterfaceC86007c<FriendReferralLauncher> {
    private final InterfaceC83974a<FriendReferralLauncherImpl> implProvider;

    public AppModule_ProvideFriendReferralLauncherFactory(InterfaceC83974a<FriendReferralLauncherImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideFriendReferralLauncherFactory create(InterfaceC83974a<FriendReferralLauncherImpl> interfaceC83974a) {
        return new AppModule_ProvideFriendReferralLauncherFactory(interfaceC83974a);
    }

    public static FriendReferralLauncher provideFriendReferralLauncher(FriendReferralLauncherImpl friendReferralLauncherImpl) {
        return (FriendReferralLauncher) C86010f.m270122e(AppModule.INSTANCE.provideFriendReferralLauncher(friendReferralLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public FriendReferralLauncher get() {
        return provideFriendReferralLauncher(this.implProvider.get());
    }
}
