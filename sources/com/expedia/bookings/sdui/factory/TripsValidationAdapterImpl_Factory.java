package com.expedia.bookings.sdui.factory;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsValidationAdapterImpl_Factory implements InterfaceC86007c<TripsValidationAdapterImpl> {

    public static final class InstanceHolder {
        private static final TripsValidationAdapterImpl_Factory INSTANCE = new TripsValidationAdapterImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsValidationAdapterImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsValidationAdapterImpl newInstance() {
        return new TripsValidationAdapterImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsValidationAdapterImpl get() {
        return newInstance();
    }
}
