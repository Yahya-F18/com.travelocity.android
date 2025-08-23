package com.expedia.bookings.sdui.dialog;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsDialogDismissObserverImpl_Factory implements InterfaceC86007c<TripsDialogDismissObserverImpl> {

    public static final class InstanceHolder {
        private static final TripsDialogDismissObserverImpl_Factory INSTANCE = new TripsDialogDismissObserverImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsDialogDismissObserverImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsDialogDismissObserverImpl newInstance() {
        return new TripsDialogDismissObserverImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsDialogDismissObserverImpl get() {
        return newInstance();
    }
}
