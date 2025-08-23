package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.p148vm.WebViewConfirmationUtils;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageModuleV2_Companion_ProvideWebViewConfirmationUtilsFactory implements InterfaceC86007c<WebViewConfirmationUtilsSource> {
    private final InterfaceC83974a<WebViewConfirmationUtils> implProvider;

    public PackageModuleV2_Companion_ProvideWebViewConfirmationUtilsFactory(InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static PackageModuleV2_Companion_ProvideWebViewConfirmationUtilsFactory create(InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a) {
        return new PackageModuleV2_Companion_ProvideWebViewConfirmationUtilsFactory(interfaceC83974a);
    }

    public static WebViewConfirmationUtilsSource provideWebViewConfirmationUtils(WebViewConfirmationUtils webViewConfirmationUtils) {
        return (WebViewConfirmationUtilsSource) C86010f.m270122e(PackageModuleV2.INSTANCE.provideWebViewConfirmationUtils(webViewConfirmationUtils));
    }

    @Override // xt3.InterfaceC83974a
    public WebViewConfirmationUtilsSource get() {
        return provideWebViewConfirmationUtils(this.implProvider.get());
    }
}
