package com.expedia.profile.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.profile.fragment.ProfileFragmentViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileNavigationModule_ProvidesProfileFragmentViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final ProfileNavigationModule module;
    private final InterfaceC83974a<ProfileFragmentViewModel> viewModelProvider;

    public ProfileNavigationModule_ProvidesProfileFragmentViewModelFactory(ProfileNavigationModule profileNavigationModule, InterfaceC83974a<ProfileFragmentViewModel> interfaceC83974a) {
        this.module = profileNavigationModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static ProfileNavigationModule_ProvidesProfileFragmentViewModelFactory create(ProfileNavigationModule profileNavigationModule, InterfaceC83974a<ProfileFragmentViewModel> interfaceC83974a) {
        return new ProfileNavigationModule_ProvidesProfileFragmentViewModelFactory(profileNavigationModule, interfaceC83974a);
    }

    public static AbstractC4086d1 providesProfileFragmentViewModel(ProfileNavigationModule profileNavigationModule, ProfileFragmentViewModel profileFragmentViewModel) {
        return (AbstractC4086d1) C86010f.m270122e(profileNavigationModule.providesProfileFragmentViewModel(profileFragmentViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return providesProfileFragmentViewModel(this.module, this.viewModelProvider.get());
    }
}
