package com.expedia.util;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AppInitializerChecker_Factory implements InterfaceC86007c<AppInitializerChecker> {

    public static final class InstanceHolder {
        private static final AppInitializerChecker_Factory INSTANCE = new AppInitializerChecker_Factory();

        private InstanceHolder() {
        }
    }

    public static AppInitializerChecker_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppInitializerChecker newInstance() {
        return new AppInitializerChecker();
    }

    @Override // xt3.InterfaceC83974a
    public AppInitializerChecker get() {
        return newInstance();
    }
}
