package com.expedia.profile.dagger;

import com.expedia.android.design.component.dialog.UDSDialogViewModel;
import com.expedia.profile.personalinfo.ProfileErrorDialogViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideProfileErrorDialogViewModelFactory implements InterfaceC86007c<UDSDialogViewModel> {
    private final ProfileModule module;
    private final InterfaceC83974a<ProfileErrorDialogViewModel> viewModelProvider;

    public ProfileModule_ProvideProfileErrorDialogViewModelFactory(ProfileModule profileModule, InterfaceC83974a<ProfileErrorDialogViewModel> interfaceC83974a) {
        this.module = profileModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideProfileErrorDialogViewModelFactory create(ProfileModule profileModule, InterfaceC83974a<ProfileErrorDialogViewModel> interfaceC83974a) {
        return new ProfileModule_ProvideProfileErrorDialogViewModelFactory(profileModule, interfaceC83974a);
    }

    public static UDSDialogViewModel provideProfileErrorDialogViewModel(ProfileModule profileModule, ProfileErrorDialogViewModel profileErrorDialogViewModel) {
        return (UDSDialogViewModel) C86010f.m270122e(profileModule.provideProfileErrorDialogViewModel(profileErrorDialogViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public UDSDialogViewModel get() {
        return provideProfileErrorDialogViewModel(this.module, this.viewModelProvider.get());
    }
}
