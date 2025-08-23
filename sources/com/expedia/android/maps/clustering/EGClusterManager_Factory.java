package com.expedia.android.maps.clustering;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class EGClusterManager_Factory implements InterfaceC86007c<EGClusterManager> {

    public static final class InstanceHolder {
        private static final EGClusterManager_Factory INSTANCE = new EGClusterManager_Factory();

        private InstanceHolder() {
        }
    }

    public static EGClusterManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EGClusterManager newInstance() {
        return new EGClusterManager();
    }

    @Override // xt3.InterfaceC83974a
    public EGClusterManager get() {
        return newInstance();
    }
}
