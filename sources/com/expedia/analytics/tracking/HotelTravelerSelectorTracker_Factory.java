package com.expedia.analytics.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class HotelTravelerSelectorTracker_Factory implements InterfaceC86007c<HotelTravelerSelectorTracker> {

    public static final class InstanceHolder {
        private static final HotelTravelerSelectorTracker_Factory INSTANCE = new HotelTravelerSelectorTracker_Factory();

        private InstanceHolder() {
        }
    }

    public static HotelTravelerSelectorTracker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HotelTravelerSelectorTracker newInstance() {
        return new HotelTravelerSelectorTracker();
    }

    @Override // xt3.InterfaceC83974a
    public HotelTravelerSelectorTracker get() {
        return newInstance();
    }
}
