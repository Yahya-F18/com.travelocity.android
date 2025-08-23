package com.expedia.bookings.creditcard.presentation.application.webview;

import com.expedia.wallet.GoogleWalletManager;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class CreditCardApplicationWebViewActivity_MembersInjector implements InterfaceC53110b<CreditCardApplicationWebViewActivity> {
    private final InterfaceC83974a<GoogleWalletManager.Factory> googleWalletManagerFactoryProvider;

    public CreditCardApplicationWebViewActivity_MembersInjector(InterfaceC83974a<GoogleWalletManager.Factory> interfaceC83974a) {
        this.googleWalletManagerFactoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<CreditCardApplicationWebViewActivity> create(InterfaceC83974a<GoogleWalletManager.Factory> interfaceC83974a) {
        return new CreditCardApplicationWebViewActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectGoogleWalletManagerFactory(CreditCardApplicationWebViewActivity creditCardApplicationWebViewActivity, GoogleWalletManager.Factory factory) {
        creditCardApplicationWebViewActivity.googleWalletManagerFactory = factory;
    }

    public void injectMembers(CreditCardApplicationWebViewActivity creditCardApplicationWebViewActivity) {
        injectGoogleWalletManagerFactory(creditCardApplicationWebViewActivity, this.googleWalletManagerFactoryProvider.get());
    }
}
