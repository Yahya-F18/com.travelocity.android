package com.expedia.bookings.dagger;

import com.expedia.bookings.profile.ProfileAccountSettingsUtil;
import com.expedia.bookings.profile.ProfileAccountSettingsUtilImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideProfileAccountSettingsUtilFactory implements InterfaceC86007c<ProfileAccountSettingsUtil> {
    private final InterfaceC83974a<ProfileAccountSettingsUtilImpl> implProvider;

    public AppModule_ProvideProfileAccountSettingsUtilFactory(InterfaceC83974a<ProfileAccountSettingsUtilImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideProfileAccountSettingsUtilFactory create(InterfaceC83974a<ProfileAccountSettingsUtilImpl> interfaceC83974a) {
        return new AppModule_ProvideProfileAccountSettingsUtilFactory(interfaceC83974a);
    }

    public static ProfileAccountSettingsUtil provideProfileAccountSettingsUtil(ProfileAccountSettingsUtilImpl profileAccountSettingsUtilImpl) {
        return (ProfileAccountSettingsUtil) C86010f.m270122e(AppModule.INSTANCE.provideProfileAccountSettingsUtil(profileAccountSettingsUtilImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ProfileAccountSettingsUtil get() {
        return provideProfileAccountSettingsUtil(this.implProvider.get());
    }
}
