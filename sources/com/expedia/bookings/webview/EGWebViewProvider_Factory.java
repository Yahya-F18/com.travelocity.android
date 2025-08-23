package com.expedia.bookings.webview;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.WebviewToNativeCookieHandler;
import com.expedia.bookings.androidcommon.cookiemanagement.webview.EGWebViewFeature;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class EGWebViewProvider_Factory implements InterfaceC86007c<EGWebViewProvider> {
    private final InterfaceC83974a<CookieManagementRefactorFeatureController> cookieFeatureControllerProvider;
    private final InterfaceC83974a<EGWebViewProfileManager> egWebViewProfileManagerProvider;
    private final InterfaceC83974a<WebviewToNativeCookieHandler> nativeCookieHandlerProvider;
    private final InterfaceC83974a<EGWebViewFeature> webViewFeatureProvider;

    public EGWebViewProvider_Factory(InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a, InterfaceC83974a<EGWebViewProfileManager> interfaceC83974a2, InterfaceC83974a<WebviewToNativeCookieHandler> interfaceC83974a3, InterfaceC83974a<EGWebViewFeature> interfaceC83974a4) {
        this.cookieFeatureControllerProvider = interfaceC83974a;
        this.egWebViewProfileManagerProvider = interfaceC83974a2;
        this.nativeCookieHandlerProvider = interfaceC83974a3;
        this.webViewFeatureProvider = interfaceC83974a4;
    }

    public static EGWebViewProvider_Factory create(InterfaceC83974a<CookieManagementRefactorFeatureController> interfaceC83974a, InterfaceC83974a<EGWebViewProfileManager> interfaceC83974a2, InterfaceC83974a<WebviewToNativeCookieHandler> interfaceC83974a3, InterfaceC83974a<EGWebViewFeature> interfaceC83974a4) {
        return new EGWebViewProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static EGWebViewProvider newInstance(CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController, EGWebViewProfileManager eGWebViewProfileManager, WebviewToNativeCookieHandler webviewToNativeCookieHandler, EGWebViewFeature eGWebViewFeature) {
        return new EGWebViewProvider(cookieManagementRefactorFeatureController, eGWebViewProfileManager, webviewToNativeCookieHandler, eGWebViewFeature);
    }

    @Override // xt3.InterfaceC83974a
    public EGWebViewProvider get() {
        return newInstance(this.cookieFeatureControllerProvider.get(), this.egWebViewProfileManagerProvider.get(), this.nativeCookieHandlerProvider.get(), this.webViewFeatureProvider.get());
    }
}
