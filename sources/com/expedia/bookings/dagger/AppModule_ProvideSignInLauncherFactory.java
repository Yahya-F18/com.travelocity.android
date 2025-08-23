package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.launch.signin.SignInLauncherImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideSignInLauncherFactory implements InterfaceC86007c<SignInLauncher> {
    private final InterfaceC83974a<SignInLauncherImpl> implProvider;

    public AppModule_ProvideSignInLauncherFactory(InterfaceC83974a<SignInLauncherImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideSignInLauncherFactory create(InterfaceC83974a<SignInLauncherImpl> interfaceC83974a) {
        return new AppModule_ProvideSignInLauncherFactory(interfaceC83974a);
    }

    public static SignInLauncher provideSignInLauncher(SignInLauncherImpl signInLauncherImpl) {
        return (SignInLauncher) C86010f.m270122e(AppModule.INSTANCE.provideSignInLauncher(signInLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SignInLauncher get() {
        return provideSignInLauncher(this.implProvider.get());
    }
}
