package com.expedia.bookings.navigation;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TripsNavigatorImpl_Factory implements InterfaceC86007c<TripsNavigatorImpl> {
    private final InterfaceC83974a<TripsIntentLauncher> launcherProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public TripsNavigatorImpl_Factory(InterfaceC83974a<TripsIntentLauncher> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.launcherProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static TripsNavigatorImpl_Factory create(InterfaceC83974a<TripsIntentLauncher> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new TripsNavigatorImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TripsNavigatorImpl newInstance(TripsIntentLauncher tripsIntentLauncher, TnLEvaluator tnLEvaluator) {
        return new TripsNavigatorImpl(tripsIntentLauncher, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public TripsNavigatorImpl get() {
        return newInstance(this.launcherProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
