package com.expedia.profile.dagger;

import com.expedia.profile.fragment.ProfileFragmentType;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileNavigationModule_ProvidePushActionFactory implements InterfaceC86007c<Integer> {
    private final ProfileNavigationModule module;
    private final InterfaceC83974a<ProfileFragmentType> typeProvider;

    public ProfileNavigationModule_ProvidePushActionFactory(ProfileNavigationModule profileNavigationModule, InterfaceC83974a<ProfileFragmentType> interfaceC83974a) {
        this.module = profileNavigationModule;
        this.typeProvider = interfaceC83974a;
    }

    public static ProfileNavigationModule_ProvidePushActionFactory create(ProfileNavigationModule profileNavigationModule, InterfaceC83974a<ProfileFragmentType> interfaceC83974a) {
        return new ProfileNavigationModule_ProvidePushActionFactory(profileNavigationModule, interfaceC83974a);
    }

    public static int providePushAction(ProfileNavigationModule profileNavigationModule, ProfileFragmentType profileFragmentType) {
        return profileNavigationModule.providePushAction(profileFragmentType);
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(providePushAction(this.module, this.typeProvider.get()));
    }
}
