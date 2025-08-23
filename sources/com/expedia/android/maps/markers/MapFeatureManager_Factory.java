package com.expedia.android.maps.markers;

import com.expedia.android.maps.clustering.EGClusterManager;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MapFeatureManager_Factory implements InterfaceC86007c<MapFeatureManager> {
    private final InterfaceC83974a<EGClusterManager> _clusterManagerProvider;

    public MapFeatureManager_Factory(InterfaceC83974a<EGClusterManager> interfaceC83974a) {
        this._clusterManagerProvider = interfaceC83974a;
    }

    public static MapFeatureManager_Factory create(InterfaceC83974a<EGClusterManager> interfaceC83974a) {
        return new MapFeatureManager_Factory(interfaceC83974a);
    }

    public static MapFeatureManager newInstance(EGClusterManager eGClusterManager) {
        return new MapFeatureManager(eGClusterManager);
    }

    @Override // xt3.InterfaceC83974a
    public MapFeatureManager get() {
        return newInstance(this._clusterManagerProvider.get());
    }
}
