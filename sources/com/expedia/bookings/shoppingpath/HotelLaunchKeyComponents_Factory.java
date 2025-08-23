package com.expedia.bookings.shoppingpath;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelLaunchKeyComponents_Factory implements InterfaceC86007c<HotelLaunchKeyComponents> {

    public static final class InstanceHolder {
        private static final HotelLaunchKeyComponents_Factory INSTANCE = new HotelLaunchKeyComponents_Factory();

        private InstanceHolder() {
        }
    }

    public static HotelLaunchKeyComponents_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HotelLaunchKeyComponents newInstance() {
        return new HotelLaunchKeyComponents();
    }

    @Override // xt3.InterfaceC83974a
    public HotelLaunchKeyComponents get() {
        return newInstance();
    }
}
