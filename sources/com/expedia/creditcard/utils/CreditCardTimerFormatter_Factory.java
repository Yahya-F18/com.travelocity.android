package com.expedia.creditcard.utils;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CreditCardTimerFormatter_Factory implements InterfaceC86007c<CreditCardTimerFormatter> {
    private final InterfaceC83974a<StringProvider> stringProvider;

    public CreditCardTimerFormatter_Factory(InterfaceC83974a<StringProvider> interfaceC83974a) {
        this.stringProvider = interfaceC83974a;
    }

    public static CreditCardTimerFormatter_Factory create(InterfaceC83974a<StringProvider> interfaceC83974a) {
        return new CreditCardTimerFormatter_Factory(interfaceC83974a);
    }

    public static CreditCardTimerFormatter newInstance(StringProvider stringProvider) {
        return new CreditCardTimerFormatter(stringProvider);
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardTimerFormatter get() {
        return newInstance(this.stringProvider.get());
    }
}
