package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.common.ReferFriendLauncherImpl;
import com.expedia.bookings.utils.navigation.ReferFriendLauncher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.AppModule_ProvideReferFriendLauncher$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10778x1dfe208 implements InterfaceC86007c<ReferFriendLauncher> {
    private final InterfaceC83974a<ReferFriendLauncherImpl> implProvider;

    public C10778x1dfe208(InterfaceC83974a<ReferFriendLauncherImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static C10778x1dfe208 create(InterfaceC83974a<ReferFriendLauncherImpl> interfaceC83974a) {
        return new C10778x1dfe208(interfaceC83974a);
    }

    public static ReferFriendLauncher provideReferFriendLauncher$project_travelocityRelease(ReferFriendLauncherImpl referFriendLauncherImpl) {
        return (ReferFriendLauncher) C86010f.m270122e(AppModule.INSTANCE.provideReferFriendLauncher$project_travelocityRelease(referFriendLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ReferFriendLauncher get() {
        return provideReferFriendLauncher$project_travelocityRelease(this.implProvider.get());
    }
}
