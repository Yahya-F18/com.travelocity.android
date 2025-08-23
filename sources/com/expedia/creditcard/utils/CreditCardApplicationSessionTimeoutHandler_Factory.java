package com.expedia.creditcard.utils;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CreditCardApplicationSessionTimeoutHandler_Factory implements InterfaceC86007c<CreditCardApplicationSessionTimeoutHandler> {
    private final InterfaceC83974a<CreditCardTimerFormatter> timerFormatterProvider;
    private final InterfaceC83974a<CreditCardTimer> timerProvider;

    public CreditCardApplicationSessionTimeoutHandler_Factory(InterfaceC83974a<CreditCardTimerFormatter> interfaceC83974a, InterfaceC83974a<CreditCardTimer> interfaceC83974a2) {
        this.timerFormatterProvider = interfaceC83974a;
        this.timerProvider = interfaceC83974a2;
    }

    public static CreditCardApplicationSessionTimeoutHandler_Factory create(InterfaceC83974a<CreditCardTimerFormatter> interfaceC83974a, InterfaceC83974a<CreditCardTimer> interfaceC83974a2) {
        return new CreditCardApplicationSessionTimeoutHandler_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CreditCardApplicationSessionTimeoutHandler newInstance(CreditCardTimerFormatter creditCardTimerFormatter, CreditCardTimer creditCardTimer) {
        return new CreditCardApplicationSessionTimeoutHandler(creditCardTimerFormatter, creditCardTimer);
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardApplicationSessionTimeoutHandler get() {
        return newInstance(this.timerFormatterProvider.get(), this.timerProvider.get());
    }
}
