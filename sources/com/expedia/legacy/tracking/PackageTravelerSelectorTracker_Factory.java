package com.expedia.legacy.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PackageTravelerSelectorTracker_Factory implements InterfaceC86007c<PackageTravelerSelectorTracker> {

    public static final class InstanceHolder {
        private static final PackageTravelerSelectorTracker_Factory INSTANCE = new PackageTravelerSelectorTracker_Factory();

        private InstanceHolder() {
        }
    }

    public static PackageTravelerSelectorTracker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackageTravelerSelectorTracker newInstance() {
        return new PackageTravelerSelectorTracker();
    }

    @Override // xt3.InterfaceC83974a
    public PackageTravelerSelectorTracker get() {
        return newInstance();
    }
}
