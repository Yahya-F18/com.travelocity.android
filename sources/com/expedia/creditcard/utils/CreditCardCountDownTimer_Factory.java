package com.expedia.creditcard.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CreditCardCountDownTimer_Factory implements InterfaceC86007c<CreditCardCountDownTimer> {

    public static final class InstanceHolder {
        private static final CreditCardCountDownTimer_Factory INSTANCE = new CreditCardCountDownTimer_Factory();

        private InstanceHolder() {
        }
    }

    public static CreditCardCountDownTimer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CreditCardCountDownTimer newInstance() {
        return new CreditCardCountDownTimer();
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardCountDownTimer get() {
        return newInstance();
    }
}
