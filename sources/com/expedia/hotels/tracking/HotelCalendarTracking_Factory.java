package com.expedia.hotels.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class HotelCalendarTracking_Factory implements InterfaceC86007c<HotelCalendarTracking> {

    public static final class InstanceHolder {
        private static final HotelCalendarTracking_Factory INSTANCE = new HotelCalendarTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static HotelCalendarTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HotelCalendarTracking newInstance() {
        return new HotelCalendarTracking();
    }

    @Override // xt3.InterfaceC83974a
    public HotelCalendarTracking get() {
        return newInstance();
    }
}
