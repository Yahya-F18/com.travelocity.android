package com.expedia.bookings.itin.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationNoMatchingProductEvent_Factory implements InterfaceC86007c<ItinConfirmationNoMatchingProductEvent> {

    public static final class InstanceHolder {
        private static final ItinConfirmationNoMatchingProductEvent_Factory INSTANCE = new ItinConfirmationNoMatchingProductEvent_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinConfirmationNoMatchingProductEvent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinConfirmationNoMatchingProductEvent newInstance() {
        return new ItinConfirmationNoMatchingProductEvent();
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationNoMatchingProductEvent get() {
        return newInstance();
    }
}
