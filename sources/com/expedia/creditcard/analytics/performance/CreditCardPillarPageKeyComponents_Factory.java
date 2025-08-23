package com.expedia.creditcard.analytics.performance;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CreditCardPillarPageKeyComponents_Factory implements InterfaceC86007c<CreditCardPillarPageKeyComponents> {

    public static final class InstanceHolder {
        private static final CreditCardPillarPageKeyComponents_Factory INSTANCE = new CreditCardPillarPageKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static CreditCardPillarPageKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CreditCardPillarPageKeyComponents newInstance() {
        return new CreditCardPillarPageKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public CreditCardPillarPageKeyComponents get() {
        return newInstance();
    }
}
