package com.expedia.bookings.itin.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinInsuranceUtil_Factory implements InterfaceC86007c<ItinInsuranceUtil> {

    public static final class InstanceHolder {
        private static final ItinInsuranceUtil_Factory INSTANCE = new ItinInsuranceUtil_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinInsuranceUtil_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinInsuranceUtil newInstance() {
        return new ItinInsuranceUtil();
    }

    @Override // xt3.InterfaceC83974a
    public ItinInsuranceUtil get() {
        return newInstance();
    }
}
