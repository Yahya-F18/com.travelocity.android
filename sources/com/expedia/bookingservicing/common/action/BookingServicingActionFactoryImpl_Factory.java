package com.expedia.bookingservicing.common.action;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class BookingServicingActionFactoryImpl_Factory implements InterfaceC86007c<BookingServicingActionFactoryImpl> {

    public static final class InstanceHolder {
        private static final BookingServicingActionFactoryImpl_Factory INSTANCE = new BookingServicingActionFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static BookingServicingActionFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BookingServicingActionFactoryImpl newInstance() {
        return new BookingServicingActionFactoryImpl();
    }

    @Override // xt3.InterfaceC83974a
    public BookingServicingActionFactoryImpl get() {
        return newInstance();
    }
}
