package com.expedia.trips.common.navigation;

import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class TripsNavGraphSetterImpl_MembersInjector implements InterfaceC53110b<TripsNavGraphSetterImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public TripsNavGraphSetterImpl_MembersInjector(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnlEvaluatorProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<TripsNavGraphSetterImpl> create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new TripsNavGraphSetterImpl_MembersInjector(interfaceC83974a);
    }

    public static void injectTnlEvaluator(TripsNavGraphSetterImpl tripsNavGraphSetterImpl, TnLEvaluator tnLEvaluator) {
        tripsNavGraphSetterImpl.tnlEvaluator = tnLEvaluator;
    }

    public void injectMembers(TripsNavGraphSetterImpl tripsNavGraphSetterImpl) {
        injectTnlEvaluator(tripsNavGraphSetterImpl, this.tnlEvaluatorProvider.get());
    }
}
