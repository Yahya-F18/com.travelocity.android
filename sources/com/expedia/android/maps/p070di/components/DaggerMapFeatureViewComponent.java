package com.expedia.android.maps.p070di.components;

import com.expedia.android.maps.presenter.EGMapPresenter;
import com.expedia.android.maps.view.EGMapView;
import com.expedia.android.maps.view.EGMapView_MembersInjector;
import yr3.C86010f;

/* loaded from: classes3.dex */
public final class DaggerMapFeatureViewComponent {

    public static final class Builder {
        private MapFeatureComponent mapFeatureComponent;

        public MapFeatureViewComponent build() {
            C86010f.m270118a(this.mapFeatureComponent, MapFeatureComponent.class);
            return new MapFeatureViewComponentImpl(this.mapFeatureComponent);
        }

        public Builder mapFeatureComponent(MapFeatureComponent mapFeatureComponent) {
            this.mapFeatureComponent = (MapFeatureComponent) C86010f.m270119b(mapFeatureComponent);
            return this;
        }

        private Builder() {
        }
    }

    public static final class MapFeatureViewComponentImpl implements MapFeatureViewComponent {
        private final MapFeatureComponent mapFeatureComponent;
        private final MapFeatureViewComponentImpl mapFeatureViewComponentImpl;

        private EGMapView injectEGMapView(EGMapView eGMapView) {
            EGMapView_MembersInjector.injectPresenter(eGMapView, (EGMapPresenter) C86010f.m270121d(this.mapFeatureComponent.providesEGMapPresenter()));
            return eGMapView;
        }

        @Override // com.expedia.android.maps.p070di.components.MapFeatureViewComponent
        public void inject(EGMapView eGMapView) {
            injectEGMapView(eGMapView);
        }

        private MapFeatureViewComponentImpl(MapFeatureComponent mapFeatureComponent) {
            this.mapFeatureViewComponentImpl = this;
            this.mapFeatureComponent = mapFeatureComponent;
        }
    }

    private DaggerMapFeatureViewComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }
}
