package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.profile.profilebase.FormViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ProfileFormModule_ProvideAccountFragmentViewModelFactory implements InterfaceC86007c<AbstractC4086d1> {
    private final ProfileFormModule module;
    private final InterfaceC83974a<FormViewModel> viewModelProvider;

    public ProfileFormModule_ProvideAccountFragmentViewModelFactory(ProfileFormModule profileFormModule, InterfaceC83974a<FormViewModel> interfaceC83974a) {
        this.module = profileFormModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static ProfileFormModule_ProvideAccountFragmentViewModelFactory create(ProfileFormModule profileFormModule, InterfaceC83974a<FormViewModel> interfaceC83974a) {
        return new ProfileFormModule_ProvideAccountFragmentViewModelFactory(profileFormModule, interfaceC83974a);
    }

    public static AbstractC4086d1 provideAccountFragmentViewModel(ProfileFormModule profileFormModule, FormViewModel formViewModel) {
        return (AbstractC4086d1) C86010f.m270122e(profileFormModule.provideAccountFragmentViewModel(formViewModel));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC4086d1 get() {
        return provideAccountFragmentViewModel(this.module, this.viewModelProvider.get());
    }
}
