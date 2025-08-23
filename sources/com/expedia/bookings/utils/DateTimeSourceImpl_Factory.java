package com.expedia.bookings.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DateTimeSourceImpl_Factory implements InterfaceC86007c<DateTimeSourceImpl> {

    public static final class InstanceHolder {
        private static final DateTimeSourceImpl_Factory INSTANCE = new DateTimeSourceImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static DateTimeSourceImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DateTimeSourceImpl newInstance() {
        return new DateTimeSourceImpl();
    }

    @Override // xt3.InterfaceC83974a
    public DateTimeSourceImpl get() {
        return newInstance();
    }
}
