package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.itin.utils.WebViewLauncherImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideWebViewLauncher$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10963x6c741c08 implements InterfaceC86007c<WebViewLauncher> {
    private final InterfaceC83974a<WebViewLauncherImpl> launcherProvider;
    private final ItinScreenModule module;

    public C10963x6c741c08(ItinScreenModule itinScreenModule, InterfaceC83974a<WebViewLauncherImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.launcherProvider = interfaceC83974a;
    }

    public static C10963x6c741c08 create(ItinScreenModule itinScreenModule, InterfaceC83974a<WebViewLauncherImpl> interfaceC83974a) {
        return new C10963x6c741c08(itinScreenModule, interfaceC83974a);
    }

    public static WebViewLauncher provideWebViewLauncher$project_travelocityRelease(ItinScreenModule itinScreenModule, WebViewLauncherImpl webViewLauncherImpl) {
        return (WebViewLauncher) C86010f.m270122e(itinScreenModule.provideWebViewLauncher$project_travelocityRelease(webViewLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public WebViewLauncher get() {
        return provideWebViewLauncher$project_travelocityRelease(this.module, this.launcherProvider.get());
    }
}
