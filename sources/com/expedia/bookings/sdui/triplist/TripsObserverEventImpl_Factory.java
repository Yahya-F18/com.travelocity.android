package com.expedia.bookings.sdui.triplist;

import com.expedia.bookings.sdui.bottomSheet.TripsDrawerActionObserver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsObserverEventImpl_Factory implements InterfaceC86007c<TripsObserverEventImpl> {
    private final InterfaceC83974a<TripsDrawerActionObserver> tripsDrawerActionObserverProvider;

    public TripsObserverEventImpl_Factory(InterfaceC83974a<TripsDrawerActionObserver> interfaceC83974a) {
        this.tripsDrawerActionObserverProvider = interfaceC83974a;
    }

    public static TripsObserverEventImpl_Factory create(InterfaceC83974a<TripsDrawerActionObserver> interfaceC83974a) {
        return new TripsObserverEventImpl_Factory(interfaceC83974a);
    }

    public static TripsObserverEventImpl newInstance(TripsDrawerActionObserver tripsDrawerActionObserver) {
        return new TripsObserverEventImpl(tripsDrawerActionObserver);
    }

    @Override // xt3.InterfaceC83974a
    public TripsObserverEventImpl get() {
        return newInstance(this.tripsDrawerActionObserverProvider.get());
    }
}
