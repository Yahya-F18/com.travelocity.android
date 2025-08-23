package com.expedia.bookingservicing.ntti;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingKeyComponents_Factory implements InterfaceC86007c<BookingServicingKeyComponents> {

    public static final class InstanceHolder {
        private static final BookingServicingKeyComponents_Factory INSTANCE = new BookingServicingKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static BookingServicingKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BookingServicingKeyComponents newInstance() {
        return new BookingServicingKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public BookingServicingKeyComponents get() {
        return newInstance();
    }
}
