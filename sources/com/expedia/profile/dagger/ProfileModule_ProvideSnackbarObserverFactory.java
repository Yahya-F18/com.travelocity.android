package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.snackbar.SnackbarObserver;
import com.expedia.bookings.androidcommon.snackbar.SnackbarSubject;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideSnackbarObserverFactory implements InterfaceC86007c<SnackbarObserver> {
    private final ProfileModule module;
    private final InterfaceC83974a<SnackbarSubject> subjectProvider;

    public ProfileModule_ProvideSnackbarObserverFactory(ProfileModule profileModule, InterfaceC83974a<SnackbarSubject> interfaceC83974a) {
        this.module = profileModule;
        this.subjectProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideSnackbarObserverFactory create(ProfileModule profileModule, InterfaceC83974a<SnackbarSubject> interfaceC83974a) {
        return new ProfileModule_ProvideSnackbarObserverFactory(profileModule, interfaceC83974a);
    }

    public static SnackbarObserver provideSnackbarObserver(ProfileModule profileModule, SnackbarSubject snackbarSubject) {
        return (SnackbarObserver) C86010f.m270122e(profileModule.provideSnackbarObserver(snackbarSubject));
    }

    @Override // xt3.InterfaceC83974a
    public SnackbarObserver get() {
        return provideSnackbarObserver(this.module, this.subjectProvider.get());
    }
}
