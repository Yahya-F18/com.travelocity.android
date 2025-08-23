package com.expedia.creditcard.application.presentation;

import androidx.view.C4135s0;
import com.expedia.creditcard.utils.CreditCardTypeParser;
import qt1.InterfaceC63068a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CreditCardApplicationViewModel_Factory implements InterfaceC86007c<CreditCardApplicationViewModel> {
    private final InterfaceC83974a<String> brandNameProvider;
    private final InterfaceC83974a<CreditCardTypeParser> creditCardTypeParserProvider;
    private final InterfaceC83974a<C4135s0> savedStateHandleProvider;
    private final InterfaceC83974a<InterfaceC63068a> sessionTimeoutHandlerProvider;

    public CreditCardApplicationViewModel_Factory(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<CreditCardTypeParser> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3, InterfaceC83974a<InterfaceC63068a> interfaceC83974a4) {
        this.savedStateHandleProvider = interfaceC83974a;
        this.creditCardTypeParserProvider = interfaceC83974a2;
        this.brandNameProvider = interfaceC83974a3;
        this.sessionTimeoutHandlerProvider = interfaceC83974a4;
    }

    public static CreditCardApplicationViewModel_Factory create(InterfaceC83974a<C4135s0> interfaceC83974a, InterfaceC83974a<CreditCardTypeParser> interfaceC83974a2, InterfaceC83974a<String> interfaceC83974a3, InterfaceC83974a<InterfaceC63068a> interfaceC83974a4) {
        return new CreditCardApplicationViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static CreditCardApplicationViewModel newInstance(C4135s0 c4135s0, CreditCardTypeParser creditCardTypeParser, String str, InterfaceC63068a interfaceC63068a) {
        return new CreditCardApplicationViewModel(c4135s0, creditCardTypeParser, str, interfaceC63068a);
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardApplicationViewModel get() {
        return newInstance(this.savedStateHandleProvider.get(), this.creditCardTypeParserProvider.get(), this.brandNameProvider.get(), this.sessionTimeoutHandlerProvider.get());
    }
}
