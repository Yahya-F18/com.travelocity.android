package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.snackbar.SnackbarSubject;
import com.expedia.bookings.androidcommon.snackbar.SnackbarSubjectImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideSnackSubjectFactory implements InterfaceC86007c<SnackbarSubject> {
    private final InterfaceC83974a<SnackbarSubjectImpl> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideSnackSubjectFactory(ProfileModule profileModule, InterfaceC83974a<SnackbarSubjectImpl> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideSnackSubjectFactory create(ProfileModule profileModule, InterfaceC83974a<SnackbarSubjectImpl> interfaceC83974a) {
        return new ProfileModule_ProvideSnackSubjectFactory(profileModule, interfaceC83974a);
    }

    public static SnackbarSubject provideSnackSubject(ProfileModule profileModule, SnackbarSubjectImpl snackbarSubjectImpl) {
        return (SnackbarSubject) C86010f.m270122e(profileModule.provideSnackSubject(snackbarSubjectImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SnackbarSubject get() {
        return provideSnackSubject(this.module, this.implProvider.get());
    }
}
