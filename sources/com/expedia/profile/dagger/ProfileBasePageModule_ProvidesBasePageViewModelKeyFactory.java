package com.expedia.profile.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.profile.profilebase.ProfileBasePageViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileBasePageModule_ProvidesBasePageViewModelKeyFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final ProfileBasePageModule module;
    private final InterfaceC83974a<ProfileBasePageViewModel> viewModelProvider;

    public ProfileBasePageModule_ProvidesBasePageViewModelKeyFactory(ProfileBasePageModule profileBasePageModule, InterfaceC83974a<ProfileBasePageViewModel> interfaceC83974a) {
        this.module = profileBasePageModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static ProfileBasePageModule_ProvidesBasePageViewModelKeyFactory create(ProfileBasePageModule profileBasePageModule, InterfaceC83974a<ProfileBasePageViewModel> interfaceC83974a) {
        return new ProfileBasePageModule_ProvidesBasePageViewModelKeyFactory(profileBasePageModule, interfaceC83974a);
    }

    public static AbstractC4086d1 providesBasePageViewModelKey(ProfileBasePageModule profileBasePageModule, ProfileBasePageViewModel profileBasePageViewModel) {
        return (AbstractC4086d1) C86010f.m270122e(profileBasePageModule.providesBasePageViewModelKey(profileBasePageViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return providesBasePageViewModelKey(this.module, this.viewModelProvider.get());
    }
}
