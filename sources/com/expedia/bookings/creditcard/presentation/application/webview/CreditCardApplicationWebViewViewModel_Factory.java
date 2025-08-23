package com.expedia.bookings.creditcard.presentation.application.webview;

import androidx.view.C4135s0;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.creditcard.analytics.CreditCardAnalyticsTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CreditCardApplicationWebViewViewModel_Factory implements InterfaceC86007c<CreditCardApplicationWebViewViewModel> {
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<WebViewHeaderProvider> headerProvider;
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;
    private final InterfaceC83974a<CreditCardAnalyticsTracking> trackingProvider;

    public CreditCardApplicationWebViewViewModel_Factory(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a3, InterfaceC83974a<CreditCardAnalyticsTracking> interfaceC83974a4) {
        this.savedStateHandleProvider = interfaceC83974a;
        this.endPointProvider = interfaceC83974a2;
        this.headerProvider = interfaceC83974a3;
        this.trackingProvider = interfaceC83974a4;
    }

    public static CreditCardApplicationWebViewViewModel_Factory create(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<WebViewHeaderProvider> interfaceC83974a3, InterfaceC83974a<CreditCardAnalyticsTracking> interfaceC83974a4) {
        return new CreditCardApplicationWebViewViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CreditCardApplicationWebViewViewModel newInstance(C4135s0 c4135s0, EndpointProviderInterface endpointProviderInterface, WebViewHeaderProvider webViewHeaderProvider) {
        return new CreditCardApplicationWebViewViewModel(c4135s0, endpointProviderInterface, webViewHeaderProvider);
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardApplicationWebViewViewModel get() {
        CreditCardApplicationWebViewViewModel creditCardApplicationWebViewViewModelNewInstance = newInstance(this.savedStateHandleProvider.get(), this.endPointProvider.get(), this.headerProvider.get());
        CreditCardApplicationWebViewViewModel_MembersInjector.injectTracking(creditCardApplicationWebViewViewModelNewInstance, this.trackingProvider.get());
        return creditCardApplicationWebViewViewModelNewInstance;
    }
}
