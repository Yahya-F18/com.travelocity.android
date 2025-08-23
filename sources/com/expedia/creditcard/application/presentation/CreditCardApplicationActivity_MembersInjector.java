package com.expedia.creditcard.application.presentation;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class CreditCardApplicationActivity_MembersInjector implements InterfaceC53110b<CreditCardApplicationActivity> {
    private final InterfaceC83974a<EGWebViewLauncher> webViewLauncherProvider;

    public CreditCardApplicationActivity_MembersInjector(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a) {
        this.webViewLauncherProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<CreditCardApplicationActivity> create(InterfaceC83974a<EGWebViewLauncher> interfaceC83974a) {
        return new CreditCardApplicationActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectWebViewLauncher(CreditCardApplicationActivity creditCardApplicationActivity, EGWebViewLauncher eGWebViewLauncher) {
        creditCardApplicationActivity.webViewLauncher = eGWebViewLauncher;
    }

    public void injectMembers(CreditCardApplicationActivity creditCardApplicationActivity) {
        injectWebViewLauncher(creditCardApplicationActivity, this.webViewLauncherProvider.get());
    }
}
