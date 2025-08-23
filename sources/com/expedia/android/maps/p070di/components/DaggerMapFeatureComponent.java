package com.expedia.android.maps.p070di.components;

import com.expedia.android.egdirections.DirectionsAPIManager;
import com.expedia.android.maps.clustering.EGClusterManager;
import com.expedia.android.maps.markers.MapFeatureManager;
import com.expedia.android.maps.p070di.modules.MapFeatureModule;
import com.expedia.android.maps.p070di.modules.MapFeatureModule_ProvideDirectionsAPIManagerFactory;
import com.expedia.android.maps.p070di.modules.MapFeatureModule_ProvidesEGMapPresenterFactory;
import com.expedia.android.maps.presenter.EGMapEvent;
import com.expedia.android.maps.presenter.EGMapPresenter;
import com.expedia.android.maps.routes.RouteManager;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.C86010f;

/* loaded from: classes3.dex */
public final class DaggerMapFeatureComponent {

    public static final class Builder {
        private MapBaseComponent mapBaseComponent;
        private MapFeatureModule mapFeatureModule;

        public MapFeatureComponent build() {
            if (this.mapFeatureModule == null) {
                this.mapFeatureModule = new MapFeatureModule();
            }
            C86010f.m270118a(this.mapBaseComponent, MapBaseComponent.class);
            return new MapFeatureComponentImpl(this.mapFeatureModule, this.mapBaseComponent);
        }

        public Builder mapBaseComponent(MapBaseComponent mapBaseComponent) {
            this.mapBaseComponent = (MapBaseComponent) C86010f.m270119b(mapBaseComponent);
            return this;
        }

        public Builder mapFeatureModule(MapFeatureModule mapFeatureModule) {
            this.mapFeatureModule = (MapFeatureModule) C86010f.m270119b(mapFeatureModule);
            return this;
        }

        private Builder() {
        }
    }

    public static final class MapFeatureComponentImpl implements MapFeatureComponent {
        private final MapFeatureComponentImpl mapFeatureComponentImpl;
        private final MapFeatureModule mapFeatureModule;
        private InterfaceC83974a<DirectionsAPIManager> provideDirectionsAPIManagerProvider;

        private void initialize(MapFeatureModule mapFeatureModule, MapBaseComponent mapBaseComponent) {
            this.provideDirectionsAPIManagerProvider = C86006b.m270110c(MapFeatureModule_ProvideDirectionsAPIManagerFactory.create(mapFeatureModule));
        }

        private MapFeatureManager mapFeatureManager() {
            return new MapFeatureManager(new EGClusterManager());
        }

        @Override // com.expedia.android.maps.p070di.components.MapFeatureComponent
        public EGMapPresenter<EGMapEvent> providesEGMapPresenter() {
            return MapFeatureModule_ProvidesEGMapPresenterFactory.providesEGMapPresenter(this.mapFeatureModule, this.provideDirectionsAPIManagerProvider.get(), mapFeatureManager(), new RouteManager());
        }

        private MapFeatureComponentImpl(MapFeatureModule mapFeatureModule, MapBaseComponent mapBaseComponent) {
            this.mapFeatureComponentImpl = this;
            this.mapFeatureModule = mapFeatureModule;
            initialize(mapFeatureModule, mapBaseComponent);
        }
    }

    private DaggerMapFeatureComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }
}
