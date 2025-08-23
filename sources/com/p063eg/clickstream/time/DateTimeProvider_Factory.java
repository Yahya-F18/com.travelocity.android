package com.p063eg.clickstream.time;

import yr3.InterfaceC86007c;

/* loaded from: classes13.dex */
public final class DateTimeProvider_Factory implements InterfaceC86007c<DateTimeProvider> {

    public static final class InstanceHolder {
        private static final DateTimeProvider_Factory INSTANCE = new DateTimeProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static DateTimeProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DateTimeProvider newInstance() {
        return new DateTimeProvider();
    }

    @Override // xt3.InterfaceC83974a
    public DateTimeProvider get() {
        return newInstance();
    }
}
