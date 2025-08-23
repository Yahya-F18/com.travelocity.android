package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.ProfileActivityViewModel;
import com.expedia.profile.personalinfo.ProfileActivityViewModelImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideViewModelFactory implements InterfaceC86007c<ProfileActivityViewModel> {
    private final ProfileModule module;
    private final InterfaceC83974a<ProfileActivityViewModelImpl> viewModelProvider;

    public ProfileModule_ProvideViewModelFactory(ProfileModule profileModule, InterfaceC83974a<ProfileActivityViewModelImpl> interfaceC83974a) {
        this.module = profileModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideViewModelFactory create(ProfileModule profileModule, InterfaceC83974a<ProfileActivityViewModelImpl> interfaceC83974a) {
        return new ProfileModule_ProvideViewModelFactory(profileModule, interfaceC83974a);
    }

    public static ProfileActivityViewModel provideViewModel(ProfileModule profileModule, ProfileActivityViewModelImpl profileActivityViewModelImpl) {
        return (ProfileActivityViewModel) C86010f.m270122e(profileModule.provideViewModel(profileActivityViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ProfileActivityViewModel get() {
        return provideViewModel(this.module, this.viewModelProvider.get());
    }
}
