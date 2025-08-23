package com.expedia.bookings.creditcard.presentation.digitalwallet;

import com.expedia.creditcard.analytics.CreditCardAnalyticsTracking;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class CreditCardDigitalWalletViewModel_MembersInjector implements InterfaceC53110b<CreditCardDigitalWalletViewModel> {
    private final InterfaceC83974a<CreditCardAnalyticsTracking> trackingProvider;

    public CreditCardDigitalWalletViewModel_MembersInjector(InterfaceC83974a<CreditCardAnalyticsTracking> interfaceC83974a) {
        this.trackingProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<CreditCardDigitalWalletViewModel> create(InterfaceC83974a<CreditCardAnalyticsTracking> interfaceC83974a) {
        return new CreditCardDigitalWalletViewModel_MembersInjector(interfaceC83974a);
    }

    public static void injectTracking(CreditCardDigitalWalletViewModel creditCardDigitalWalletViewModel, CreditCardAnalyticsTracking creditCardAnalyticsTracking) {
        creditCardDigitalWalletViewModel.tracking = creditCardAnalyticsTracking;
    }

    public void injectMembers(CreditCardDigitalWalletViewModel creditCardDigitalWalletViewModel) {
        injectTracking(creditCardDigitalWalletViewModel, this.trackingProvider.get());
    }
}
