package com.expedia.android.maps.p070di.modules;

import com.expedia.android.egdirections.DirectionsAPIManager;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MapFeatureModule_ProvideDirectionsAPIManagerFactory implements InterfaceC86007c<DirectionsAPIManager> {
    private final MapFeatureModule module;

    public MapFeatureModule_ProvideDirectionsAPIManagerFactory(MapFeatureModule mapFeatureModule) {
        this.module = mapFeatureModule;
    }

    public static MapFeatureModule_ProvideDirectionsAPIManagerFactory create(MapFeatureModule mapFeatureModule) {
        return new MapFeatureModule_ProvideDirectionsAPIManagerFactory(mapFeatureModule);
    }

    public static DirectionsAPIManager provideDirectionsAPIManager(MapFeatureModule mapFeatureModule) {
        return (DirectionsAPIManager) C86010f.m270122e(mapFeatureModule.provideDirectionsAPIManager());
    }

    @Override // xt3.InterfaceC83974a
    public DirectionsAPIManager get() {
        return provideDirectionsAPIManager(this.module);
    }
}
