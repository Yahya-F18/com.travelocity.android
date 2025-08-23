package com.expedia.profile.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.profile.fragment.ProfileRootFragmentViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileNavigationModule_ProvidesProfileViewModelKeyFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final ProfileNavigationModule module;
    private final InterfaceC83974a<ProfileRootFragmentViewModel> viewModelProvider;

    public ProfileNavigationModule_ProvidesProfileViewModelKeyFactory(ProfileNavigationModule profileNavigationModule, InterfaceC83974a<ProfileRootFragmentViewModel> interfaceC83974a) {
        this.module = profileNavigationModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static ProfileNavigationModule_ProvidesProfileViewModelKeyFactory create(ProfileNavigationModule profileNavigationModule, InterfaceC83974a<ProfileRootFragmentViewModel> interfaceC83974a) {
        return new ProfileNavigationModule_ProvidesProfileViewModelKeyFactory(profileNavigationModule, interfaceC83974a);
    }

    public static AbstractC4086d1 providesProfileViewModelKey(ProfileNavigationModule profileNavigationModule, ProfileRootFragmentViewModel profileRootFragmentViewModel) {
        return (AbstractC4086d1) C86010f.m270122e(profileNavigationModule.providesProfileViewModelKey(profileRootFragmentViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return providesProfileViewModelKey(this.module, this.viewModelProvider.get());
    }
}
