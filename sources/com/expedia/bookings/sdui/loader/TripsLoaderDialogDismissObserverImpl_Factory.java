package com.expedia.bookings.sdui.loader;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsLoaderDialogDismissObserverImpl_Factory implements InterfaceC86007c<TripsLoaderDialogDismissObserverImpl> {

    public static final class InstanceHolder {
        private static final TripsLoaderDialogDismissObserverImpl_Factory INSTANCE = new TripsLoaderDialogDismissObserverImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TripsLoaderDialogDismissObserverImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TripsLoaderDialogDismissObserverImpl newInstance() {
        return new TripsLoaderDialogDismissObserverImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TripsLoaderDialogDismissObserverImpl get() {
        return newInstance();
    }
}
