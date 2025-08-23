package com.expedia.profile.dagger;

import com.expedia.bookings.services.profile.ProfileDataSource;
import com.expedia.bookings.services.profile.ProfileDataSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideProfileDataSourceFactory implements InterfaceC86007c<ProfileDataSource> {
    private final InterfaceC83974a<ProfileDataSourceImpl> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideProfileDataSourceFactory(ProfileModule profileModule, InterfaceC83974a<ProfileDataSourceImpl> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideProfileDataSourceFactory create(ProfileModule profileModule, InterfaceC83974a<ProfileDataSourceImpl> interfaceC83974a) {
        return new ProfileModule_ProvideProfileDataSourceFactory(profileModule, interfaceC83974a);
    }

    public static ProfileDataSource provideProfileDataSource(ProfileModule profileModule, ProfileDataSourceImpl profileDataSourceImpl) {
        return (ProfileDataSource) C86010f.m270122e(profileModule.provideProfileDataSource(profileDataSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ProfileDataSource get() {
        return provideProfileDataSource(this.module, this.implProvider.get());
    }
}
