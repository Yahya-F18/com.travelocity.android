package com.expedia.packages.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackageCalendarTracking_Factory implements InterfaceC86007c<PackageCalendarTracking> {

    public static final class InstanceHolder {
        private static final PackageCalendarTracking_Factory INSTANCE = new PackageCalendarTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static PackageCalendarTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackageCalendarTracking newInstance() {
        return new PackageCalendarTracking();
    }

    @Override // xt3.InterfaceC83974a
    public PackageCalendarTracking get() {
        return newInstance();
    }
}
