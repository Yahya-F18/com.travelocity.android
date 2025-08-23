package com.expedia.bookings.utils.navigation;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class NavUtilsWrapper_Factory implements InterfaceC86007c<NavUtilsWrapper> {

    public static final class InstanceHolder {
        private static final NavUtilsWrapper_Factory INSTANCE = new NavUtilsWrapper_Factory();

        private InstanceHolder() {
        }
    }

    public static NavUtilsWrapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NavUtilsWrapper newInstance() {
        return new NavUtilsWrapper();
    }

    @Override // xt3.InterfaceC83974a
    public NavUtilsWrapper get() {
        return newInstance();
    }
}
