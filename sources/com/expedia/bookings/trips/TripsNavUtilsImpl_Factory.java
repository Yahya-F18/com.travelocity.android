package com.expedia.bookings.trips;

import com.expedia.bookings.utils.intent.EGIntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TripsNavUtilsImpl_Factory implements InterfaceC86007c<TripsNavUtilsImpl> {
    private final InterfaceC83974a<EGIntentFactory> intentFactoryProvider;

    public TripsNavUtilsImpl_Factory(InterfaceC83974a<EGIntentFactory> interfaceC83974a) {
        this.intentFactoryProvider = interfaceC83974a;
    }

    public static TripsNavUtilsImpl_Factory create(InterfaceC83974a<EGIntentFactory> interfaceC83974a) {
        return new TripsNavUtilsImpl_Factory(interfaceC83974a);
    }

    public static TripsNavUtilsImpl newInstance(EGIntentFactory eGIntentFactory) {
        return new TripsNavUtilsImpl(eGIntentFactory);
    }

    @Override // xt3.InterfaceC83974a
    public TripsNavUtilsImpl get() {
        return newInstance(this.intentFactoryProvider.get());
    }
}
