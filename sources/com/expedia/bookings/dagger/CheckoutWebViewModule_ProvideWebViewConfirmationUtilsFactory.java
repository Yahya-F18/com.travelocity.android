package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.p148vm.WebViewConfirmationUtils;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CheckoutWebViewModule_ProvideWebViewConfirmationUtilsFactory implements InterfaceC86007c<WebViewConfirmationUtilsSource> {
    private final InterfaceC83974a<WebViewConfirmationUtils> implProvider;
    private final CheckoutWebViewModule module;

    public CheckoutWebViewModule_ProvideWebViewConfirmationUtilsFactory(CheckoutWebViewModule checkoutWebViewModule, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a) {
        this.module = checkoutWebViewModule;
        this.implProvider = interfaceC83974a;
    }

    public static CheckoutWebViewModule_ProvideWebViewConfirmationUtilsFactory create(CheckoutWebViewModule checkoutWebViewModule, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a) {
        return new CheckoutWebViewModule_ProvideWebViewConfirmationUtilsFactory(checkoutWebViewModule, interfaceC83974a);
    }

    public static WebViewConfirmationUtilsSource provideWebViewConfirmationUtils(CheckoutWebViewModule checkoutWebViewModule, WebViewConfirmationUtils webViewConfirmationUtils) {
        return (WebViewConfirmationUtilsSource) C86010f.m270122e(checkoutWebViewModule.provideWebViewConfirmationUtils(webViewConfirmationUtils));
    }

    @Override // xt3.InterfaceC83974a
    public WebViewConfirmationUtilsSource get() {
        return provideWebViewConfirmationUtils(this.module, this.implProvider.get());
    }
}
