package com.expedia.bookings.itin.common.insurance;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinInsuranceSystemEvent_Factory implements InterfaceC86007c<ItinInsuranceSystemEvent> {

    public static final class InstanceHolder {
        private static final ItinInsuranceSystemEvent_Factory INSTANCE = new ItinInsuranceSystemEvent_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinInsuranceSystemEvent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinInsuranceSystemEvent newInstance() {
        return new ItinInsuranceSystemEvent();
    }

    @Override // xt3.InterfaceC83974a
    public ItinInsuranceSystemEvent get() {
        return newInstance();
    }
}
