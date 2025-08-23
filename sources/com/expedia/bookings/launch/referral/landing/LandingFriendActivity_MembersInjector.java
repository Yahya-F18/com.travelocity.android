package com.expedia.bookings.launch.referral.landing;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class LandingFriendActivity_MembersInjector implements InterfaceC53110b<LandingFriendActivity> {
    private final InterfaceC83974a<LandingFriendViewModel> landingFriendViewModelProvider;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;

    public LandingFriendActivity_MembersInjector(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<LandingFriendViewModel> interfaceC83974a2) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.landingFriendViewModelProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<LandingFriendActivity> create(InterfaceC83974a<ViewModelFactory> interfaceC83974a, InterfaceC83974a<LandingFriendViewModel> interfaceC83974a2) {
        return new LandingFriendActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectLandingFriendViewModelProvider(LandingFriendActivity landingFriendActivity, InterfaceC83974a<LandingFriendViewModel> interfaceC83974a) {
        landingFriendActivity.landingFriendViewModelProvider = interfaceC83974a;
    }

    public static void injectViewModelFactory(LandingFriendActivity landingFriendActivity, ViewModelFactory viewModelFactory) {
        landingFriendActivity.viewModelFactory = viewModelFactory;
    }

    public void injectMembers(LandingFriendActivity landingFriendActivity) {
        injectViewModelFactory(landingFriendActivity, this.viewModelFactoryProvider.get());
        injectLandingFriendViewModelProvider(landingFriendActivity, this.landingFriendViewModelProvider);
    }
}
