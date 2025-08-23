package com.expedia.bookings.loyalty;

import com.expedia.bookings.androidcommon.checkout.WebViewViewModel;
import com.expedia.bookings.androidcommon.utils.WebViewCookieHandler;
import com.expedia.bookings.server.EndpointProviderInterface;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class LoyaltyPillarFragment_MembersInjector implements InterfaceC53110b<LoyaltyPillarFragment> {
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<LoyaltyPillarUrlProvider> loyaltyPillarUrlProvider;
    private final InterfaceC83974a<WebViewViewModel> viewModelProvider;
    private final InterfaceC83974a<WebViewCookieHandler> webViewCookieHandlerProvider;

    public LoyaltyPillarFragment_MembersInjector(InterfaceC83974a<LoyaltyPillarUrlProvider> interfaceC83974a, InterfaceC83974a<WebViewViewModel> interfaceC83974a2, InterfaceC83974a<WebViewCookieHandler> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        this.loyaltyPillarUrlProvider = interfaceC83974a;
        this.viewModelProvider = interfaceC83974a2;
        this.webViewCookieHandlerProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<LoyaltyPillarFragment> create(InterfaceC83974a<LoyaltyPillarUrlProvider> interfaceC83974a, InterfaceC83974a<WebViewViewModel> interfaceC83974a2, InterfaceC83974a<WebViewCookieHandler> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4) {
        return new LoyaltyPillarFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectEndpointProvider(LoyaltyPillarFragment loyaltyPillarFragment, EndpointProviderInterface endpointProviderInterface) {
        loyaltyPillarFragment.endpointProvider = endpointProviderInterface;
    }

    public static void injectLoyaltyPillarUrlProvider(LoyaltyPillarFragment loyaltyPillarFragment, LoyaltyPillarUrlProvider loyaltyPillarUrlProvider) {
        loyaltyPillarFragment.loyaltyPillarUrlProvider = loyaltyPillarUrlProvider;
    }

    public static void injectViewModel(LoyaltyPillarFragment loyaltyPillarFragment, WebViewViewModel webViewViewModel) {
        loyaltyPillarFragment.viewModel = webViewViewModel;
    }

    public static void injectWebViewCookieHandler(LoyaltyPillarFragment loyaltyPillarFragment, WebViewCookieHandler webViewCookieHandler) {
        loyaltyPillarFragment.webViewCookieHandler = webViewCookieHandler;
    }

    public void injectMembers(LoyaltyPillarFragment loyaltyPillarFragment) {
        injectLoyaltyPillarUrlProvider(loyaltyPillarFragment, this.loyaltyPillarUrlProvider.get());
        injectViewModel(loyaltyPillarFragment, this.viewModelProvider.get());
        injectWebViewCookieHandler(loyaltyPillarFragment, this.webViewCookieHandlerProvider.get());
        injectEndpointProvider(loyaltyPillarFragment, this.endpointProvider.get());
    }
}
