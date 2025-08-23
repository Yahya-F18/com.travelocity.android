package com.expedia.bookings.sdui.bottomSheet;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsDrawerDismissObserverImpl_Factory implements InterfaceC86007c<TripsDrawerDismissObserverImpl> {

    public static final class InstanceHolder {
        private static final TripsDrawerDismissObserverImpl_Factory INSTANCE = new TripsDrawerDismissObserverImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsDrawerDismissObserverImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsDrawerDismissObserverImpl newInstance() {
        return new TripsDrawerDismissObserverImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsDrawerDismissObserverImpl get() {
        return newInstance();
    }
}
