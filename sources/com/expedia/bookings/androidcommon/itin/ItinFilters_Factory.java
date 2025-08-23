package com.expedia.bookings.androidcommon.itin;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ItinFilters_Factory implements InterfaceC86007c<ItinFilters> {

    public static final class InstanceHolder {
        private static final ItinFilters_Factory INSTANCE = new ItinFilters_Factory();

        private InstanceHolder() {
        }
    }

    public static ItinFilters_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ItinFilters newInstance() {
        return new ItinFilters();
    }

    @Override // xt3.InterfaceC83974a
    public ItinFilters get() {
        return newInstance();
    }
}
