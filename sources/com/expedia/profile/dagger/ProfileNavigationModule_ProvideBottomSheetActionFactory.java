package com.expedia.profile.dagger;

import com.expedia.profile.fragment.ProfileFragmentType;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileNavigationModule_ProvideBottomSheetActionFactory implements InterfaceC86007c<Integer> {
    private final ProfileNavigationModule module;
    private final InterfaceC83974a<ProfileFragmentType> typeProvider;

    public ProfileNavigationModule_ProvideBottomSheetActionFactory(ProfileNavigationModule profileNavigationModule, InterfaceC83974a<ProfileFragmentType> interfaceC83974a) {
        this.module = profileNavigationModule;
        this.typeProvider = interfaceC83974a;
    }

    public static ProfileNavigationModule_ProvideBottomSheetActionFactory create(ProfileNavigationModule profileNavigationModule, InterfaceC83974a<ProfileFragmentType> interfaceC83974a) {
        return new ProfileNavigationModule_ProvideBottomSheetActionFactory(profileNavigationModule, interfaceC83974a);
    }

    public static int provideBottomSheetAction(ProfileNavigationModule profileNavigationModule, ProfileFragmentType profileFragmentType) {
        return profileNavigationModule.provideBottomSheetAction(profileFragmentType);
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(provideBottomSheetAction(this.module, this.typeProvider.get()));
    }
}
