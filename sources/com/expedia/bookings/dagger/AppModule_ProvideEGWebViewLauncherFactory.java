package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.itin.utils.EGWebViewLauncherImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideEGWebViewLauncherFactory implements InterfaceC86007c<EGWebViewLauncher> {
    private final InterfaceC83974a<EGWebViewLauncherImpl> implProvider;

    public AppModule_ProvideEGWebViewLauncherFactory(InterfaceC83974a<EGWebViewLauncherImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideEGWebViewLauncherFactory create(InterfaceC83974a<EGWebViewLauncherImpl> interfaceC83974a) {
        return new AppModule_ProvideEGWebViewLauncherFactory(interfaceC83974a);
    }

    public static EGWebViewLauncher provideEGWebViewLauncher(EGWebViewLauncherImpl eGWebViewLauncherImpl) {
        return (EGWebViewLauncher) C86010f.m270122e(AppModule.INSTANCE.provideEGWebViewLauncher(eGWebViewLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public EGWebViewLauncher get() {
        return provideEGWebViewLauncher(this.implProvider.get());
    }
}
