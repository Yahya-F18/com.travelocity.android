package com.expedia.bookings.dagger;

import com.expedia.bookings.launch.referral.landing.LandingFriendViewModel;
import com.expedia.bookings.launch.referral.landing.LandingFriendViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RAFModule_LandingFriendViewModelFactory implements InterfaceC86007c<LandingFriendViewModel> {
    private final InterfaceC83974a<LandingFriendViewModelImpl> implProvider;
    private final RAFModule module;

    public RAFModule_LandingFriendViewModelFactory(RAFModule rAFModule, InterfaceC83974a<LandingFriendViewModelImpl> interfaceC83974a) {
        this.module = rAFModule;
        this.implProvider = interfaceC83974a;
    }

    public static RAFModule_LandingFriendViewModelFactory create(RAFModule rAFModule, InterfaceC83974a<LandingFriendViewModelImpl> interfaceC83974a) {
        return new RAFModule_LandingFriendViewModelFactory(rAFModule, interfaceC83974a);
    }

    public static LandingFriendViewModel landingFriendViewModel(RAFModule rAFModule, LandingFriendViewModelImpl landingFriendViewModelImpl) {
        return (LandingFriendViewModel) C86010f.m270122e(rAFModule.landingFriendViewModel(landingFriendViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LandingFriendViewModel get() {
        return landingFriendViewModel(this.module, this.implProvider.get());
    }
}
