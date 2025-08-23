package com.expedia.bookings.androidcommon.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AppStateManager_Factory implements InterfaceC86007c<AppStateManager> {

    public static final class InstanceHolder {
        private static final AppStateManager_Factory INSTANCE = new AppStateManager_Factory();

        private InstanceHolder() {
        }
    }

    public static AppStateManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppStateManager newInstance() {
        return new AppStateManager();
    }

    @Override // xt3.InterfaceC83974a
    public AppStateManager get() {
        return newInstance();
    }
}
