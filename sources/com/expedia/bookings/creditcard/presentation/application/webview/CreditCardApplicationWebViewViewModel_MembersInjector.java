package com.expedia.bookings.creditcard.presentation.application.webview;

import com.expedia.creditcard.analytics.CreditCardAnalyticsTracking;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class CreditCardApplicationWebViewViewModel_MembersInjector implements InterfaceC53110b<CreditCardApplicationWebViewViewModel> {
    private final InterfaceC83974a<CreditCardAnalyticsTracking> trackingProvider;

    public CreditCardApplicationWebViewViewModel_MembersInjector(InterfaceC83974a<CreditCardAnalyticsTracking> interfaceC83974a) {
        this.trackingProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<CreditCardApplicationWebViewViewModel> create(InterfaceC83974a<CreditCardAnalyticsTracking> interfaceC83974a) {
        return new CreditCardApplicationWebViewViewModel_MembersInjector(interfaceC83974a);
    }

    public static void injectTracking(CreditCardApplicationWebViewViewModel creditCardApplicationWebViewViewModel, CreditCardAnalyticsTracking creditCardAnalyticsTracking) {
        creditCardApplicationWebViewViewModel.tracking = creditCardAnalyticsTracking;
    }

    public void injectMembers(CreditCardApplicationWebViewViewModel creditCardApplicationWebViewViewModel) {
        injectTracking(creditCardApplicationWebViewViewModel, this.trackingProvider.get());
    }
}
