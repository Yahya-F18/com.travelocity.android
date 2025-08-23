package com.expedia.profile.fragment;

import androidx.view.C4095g1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class ProfileRootFragment_MembersInjector implements InterfaceC53110b<ProfileRootFragment> {
    private final InterfaceC83974a<C4095g1.c> viewModelProvider;

    public ProfileRootFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<ProfileRootFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        return new ProfileRootFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelProvider(ProfileRootFragment profileRootFragment, C4095g1.c cVar) {
        profileRootFragment.viewModelProvider = cVar;
    }

    public void injectMembers(ProfileRootFragment profileRootFragment) {
        injectViewModelProvider(profileRootFragment, this.viewModelProvider.get());
    }
}
