package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.itin.utils.WebViewLauncherImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinRoutingModule_ProvidesWebViewLauncherFactory implements InterfaceC86007c<WebViewLauncher> {
    private final InterfaceC83974a<WebViewLauncherImpl> implProvider;
    private final ItinRoutingModule module;

    public ItinRoutingModule_ProvidesWebViewLauncherFactory(ItinRoutingModule itinRoutingModule, InterfaceC83974a<WebViewLauncherImpl> interfaceC83974a) {
        this.module = itinRoutingModule;
        this.implProvider = interfaceC83974a;
    }

    public static ItinRoutingModule_ProvidesWebViewLauncherFactory create(ItinRoutingModule itinRoutingModule, InterfaceC83974a<WebViewLauncherImpl> interfaceC83974a) {
        return new ItinRoutingModule_ProvidesWebViewLauncherFactory(itinRoutingModule, interfaceC83974a);
    }

    public static WebViewLauncher providesWebViewLauncher(ItinRoutingModule itinRoutingModule, WebViewLauncherImpl webViewLauncherImpl) {
        return (WebViewLauncher) C86010f.m270122e(itinRoutingModule.providesWebViewLauncher(webViewLauncherImpl));
    }

    @Override // xt3.InterfaceC83974a
    public WebViewLauncher get() {
        return providesWebViewLauncher(this.module, this.implProvider.get());
    }
}
