package com.expedia.android.maps.p070di.modules;

import com.expedia.android.egdirections.DirectionsAPIManager;
import com.expedia.android.maps.markers.MapFeatureManager;
import com.expedia.android.maps.presenter.EGMapEvent;
import com.expedia.android.maps.presenter.EGMapPresenter;
import com.expedia.android.maps.routes.RouteManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class MapFeatureModule_ProvidesEGMapPresenterFactory implements InterfaceC86007c<EGMapPresenter<EGMapEvent>> {
    private final InterfaceC83974a<DirectionsAPIManager> directionsAPIManagerProvider;
    private final InterfaceC83974a<MapFeatureManager> mapFeatureManagerProvider;
    private final MapFeatureModule module;
    private final InterfaceC83974a<RouteManager> routeManagerProvider;

    public MapFeatureModule_ProvidesEGMapPresenterFactory(MapFeatureModule mapFeatureModule, InterfaceC83974a<DirectionsAPIManager> interfaceC83974a, InterfaceC83974a<MapFeatureManager> interfaceC83974a2, InterfaceC83974a<RouteManager> interfaceC83974a3) {
        this.module = mapFeatureModule;
        this.directionsAPIManagerProvider = interfaceC83974a;
        this.mapFeatureManagerProvider = interfaceC83974a2;
        this.routeManagerProvider = interfaceC83974a3;
    }

    public static MapFeatureModule_ProvidesEGMapPresenterFactory create(MapFeatureModule mapFeatureModule, InterfaceC83974a<DirectionsAPIManager> interfaceC83974a, InterfaceC83974a<MapFeatureManager> interfaceC83974a2, InterfaceC83974a<RouteManager> interfaceC83974a3) {
        return new MapFeatureModule_ProvidesEGMapPresenterFactory(mapFeatureModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static EGMapPresenter<EGMapEvent> providesEGMapPresenter(MapFeatureModule mapFeatureModule, DirectionsAPIManager directionsAPIManager, MapFeatureManager mapFeatureManager, RouteManager routeManager) {
        return (EGMapPresenter) C86010f.m270122e(mapFeatureModule.providesEGMapPresenter(directionsAPIManager, mapFeatureManager, routeManager));
    }

    @Override // xt3.InterfaceC83974a
    public EGMapPresenter<EGMapEvent> get() {
        return providesEGMapPresenter(this.module, this.directionsAPIManagerProvider.get(), this.mapFeatureManagerProvider.get(), this.routeManagerProvider.get());
    }
}
