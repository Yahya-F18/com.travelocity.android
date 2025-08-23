package com.expedia.bookings.dagger;

import com.expedia.bookings.creditcard.utils.OKCCApplicationWebViewLauncherImpl;
import xt3.InterfaceC83974a;
import yk0.InterfaceC85671k;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesOKCCApplicationWebViewLauncherFactory implements InterfaceC86007c<InterfaceC85671k> {
    private final InterfaceC83974a<OKCCApplicationWebViewLauncherImpl> implProvider;

    public AppModule_ProvidesOKCCApplicationWebViewLauncherFactory(InterfaceC83974a<OKCCApplicationWebViewLauncherImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesOKCCApplicationWebViewLauncherFactory create(InterfaceC83974a<OKCCApplicationWebViewLauncherImpl> interfaceC83974a) {
        return new AppModule_ProvidesOKCCApplicationWebViewLauncherFactory(interfaceC83974a);
    }

    public static InterfaceC85671k providesOKCCApplicationWebViewLauncher(OKCCApplicationWebViewLauncherImpl oKCCApplicationWebViewLauncherImpl) {
        return (InterfaceC85671k) C86010f.m270122e(AppModule.INSTANCE.providesOKCCApplicationWebViewLauncher(oKCCApplicationWebViewLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC85671k get() {
        return providesOKCCApplicationWebViewLauncher(this.implProvider.get());
    }
}
