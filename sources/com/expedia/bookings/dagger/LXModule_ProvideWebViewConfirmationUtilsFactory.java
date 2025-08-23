package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.p148vm.WebViewConfirmationUtils;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXModule_ProvideWebViewConfirmationUtilsFactory implements InterfaceC86007c<WebViewConfirmationUtilsSource> {
    private final InterfaceC83974a<WebViewConfirmationUtils> implProvider;

    public LXModule_ProvideWebViewConfirmationUtilsFactory(InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static LXModule_ProvideWebViewConfirmationUtilsFactory create(InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a) {
        return new LXModule_ProvideWebViewConfirmationUtilsFactory(interfaceC83974a);
    }

    public static WebViewConfirmationUtilsSource provideWebViewConfirmationUtils(WebViewConfirmationUtils webViewConfirmationUtils) {
        return (WebViewConfirmationUtilsSource) C86010f.m270122e(LXModule.INSTANCE.provideWebViewConfirmationUtils(webViewConfirmationUtils));
    }

    @Override // xt3.InterfaceC83974a
    public WebViewConfirmationUtilsSource get() {
        return provideWebViewConfirmationUtils(this.implProvider.get());
    }
}
