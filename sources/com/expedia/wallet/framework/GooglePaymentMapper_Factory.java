package com.expedia.wallet.framework;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class GooglePaymentMapper_Factory implements InterfaceC86007c<GooglePaymentMapper> {

    public static final class InstanceHolder {
        private static final GooglePaymentMapper_Factory INSTANCE = new GooglePaymentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static GooglePaymentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GooglePaymentMapper newInstance() {
        return new GooglePaymentMapper();
    }

    @Override // xt3.InterfaceC83974a
    public GooglePaymentMapper get() {
        return newInstance();
    }
}
