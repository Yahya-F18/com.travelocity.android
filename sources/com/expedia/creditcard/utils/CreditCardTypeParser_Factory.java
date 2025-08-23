package com.expedia.creditcard.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CreditCardTypeParser_Factory implements InterfaceC86007c<CreditCardTypeParser> {

    public static final class InstanceHolder {
        private static final CreditCardTypeParser_Factory INSTANCE = new CreditCardTypeParser_Factory();

        private InstanceHolder() {
        }
    }

    public static CreditCardTypeParser_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CreditCardTypeParser newInstance() {
        return new CreditCardTypeParser();
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardTypeParser get() {
        return newInstance();
    }
}
