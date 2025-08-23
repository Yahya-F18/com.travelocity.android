package com.expedia.profile.activity;

import com.expedia.profile.personalinfo.ProfileActivityViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class ProfileActivity_MembersInjector implements InterfaceC53110b<ProfileActivity> {
    private final InterfaceC83974a<ProfileActivityViewModel> viewModelProvider;

    public ProfileActivity_MembersInjector(InterfaceC83974a<ProfileActivityViewModel> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<ProfileActivity> create(InterfaceC83974a<ProfileActivityViewModel> interfaceC83974a) {
        return new ProfileActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModel(ProfileActivity profileActivity, ProfileActivityViewModel profileActivityViewModel) {
        profileActivity.viewModel = profileActivityViewModel;
    }

    public void injectMembers(ProfileActivity profileActivity) {
        injectViewModel(profileActivity, this.viewModelProvider.get());
    }
}
