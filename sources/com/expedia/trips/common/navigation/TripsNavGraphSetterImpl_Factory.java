package com.expedia.trips.common.navigation;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsNavGraphSetterImpl_Factory implements InterfaceC86007c<TripsNavGraphSetterImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public TripsNavGraphSetterImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnlEvaluatorProvider = interfaceC83974a;
    }

    public static TripsNavGraphSetterImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new TripsNavGraphSetterImpl_Factory(interfaceC83974a);
    }

    public static TripsNavGraphSetterImpl newInstance() {
        return new TripsNavGraphSetterImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsNavGraphSetterImpl get() {
        TripsNavGraphSetterImpl tripsNavGraphSetterImplNewInstance = newInstance();
        TripsNavGraphSetterImpl_MembersInjector.injectTnlEvaluator(tripsNavGraphSetterImplNewInstance, this.tnlEvaluatorProvider.get());
        return tripsNavGraphSetterImplNewInstance;
    }
}
