package com.expedia.bookingservicing.navigation;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingNavigator_Factory implements InterfaceC86007c<BookingServicingNavigator> {

    public static final class InstanceHolder {
        private static final BookingServicingNavigator_Factory INSTANCE = new BookingServicingNavigator_Factory();

        private InstanceHolder() {
        }
    }

    public static BookingServicingNavigator_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BookingServicingNavigator newInstance() {
        return new BookingServicingNavigator();
    }

    @Override // xt3.InterfaceC83974a
    public BookingServicingNavigator get() {
        return newInstance();
    }
}
