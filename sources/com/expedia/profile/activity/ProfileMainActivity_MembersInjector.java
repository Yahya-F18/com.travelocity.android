package com.expedia.profile.activity;

import androidx.view.C4095g1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class ProfileMainActivity_MembersInjector implements InterfaceC53110b<ProfileMainActivity> {
    private final InterfaceC83974a<C4095g1.c> viewModelProvider;

    public ProfileMainActivity_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<ProfileMainActivity> create(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        return new ProfileMainActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelProvider(ProfileMainActivity profileMainActivity, C4095g1.c cVar) {
        profileMainActivity.viewModelProvider = cVar;
    }

    public void injectMembers(ProfileMainActivity profileMainActivity) {
        injectViewModelProvider(profileMainActivity, this.viewModelProvider.get());
    }
}
