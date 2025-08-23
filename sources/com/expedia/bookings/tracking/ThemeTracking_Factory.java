package com.expedia.bookings.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ThemeTracking_Factory implements InterfaceC86007c<ThemeTracking> {

    public static final class InstanceHolder {
        private static final ThemeTracking_Factory INSTANCE = new ThemeTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static ThemeTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ThemeTracking newInstance() {
        return new ThemeTracking();
    }

    @Override // xt3.InterfaceC83974a
    public ThemeTracking get() {
        return newInstance();
    }
}
