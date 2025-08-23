package com.expedia.android.maps.routes;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class RouteManager_Factory implements InterfaceC86007c<RouteManager> {

    public static final class InstanceHolder {
        private static final RouteManager_Factory INSTANCE = new RouteManager_Factory();

        private InstanceHolder() {
        }
    }

    public static RouteManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RouteManager newInstance() {
        return new RouteManager();
    }

    @Override // xt3.InterfaceC83974a
    public RouteManager get() {
        return newInstance();
    }
}
