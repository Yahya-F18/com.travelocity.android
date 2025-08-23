package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.p148vm.WebViewConfirmationUtils;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideWebViewConfirmationUtilsFactory implements InterfaceC86007c<WebViewConfirmationUtilsSource> {
    private final InterfaceC83974a<WebViewConfirmationUtils> implProvider;
    private final HotelModule module;

    public HotelModule_ProvideWebViewConfirmationUtilsFactory(HotelModule hotelModule, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a) {
        this.module = hotelModule;
        this.implProvider = interfaceC83974a;
    }

    public static HotelModule_ProvideWebViewConfirmationUtilsFactory create(HotelModule hotelModule, InterfaceC83974a<WebViewConfirmationUtils> interfaceC83974a) {
        return new HotelModule_ProvideWebViewConfirmationUtilsFactory(hotelModule, interfaceC83974a);
    }

    public static WebViewConfirmationUtilsSource provideWebViewConfirmationUtils(HotelModule hotelModule, WebViewConfirmationUtils webViewConfirmationUtils) {
        return (WebViewConfirmationUtilsSource) C86010f.m270122e(hotelModule.provideWebViewConfirmationUtils(webViewConfirmationUtils));
    }

    @Override // xt3.InterfaceC83974a
    public WebViewConfirmationUtilsSource get() {
        return provideWebViewConfirmationUtils(this.module, this.implProvider.get());
    }
}
