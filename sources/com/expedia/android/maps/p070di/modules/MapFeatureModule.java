package com.expedia.android.maps.p070di.modules;

import com.expedia.android.egdirections.DirectionsAPIManager;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.markers.MapFeatureManager;
import com.expedia.android.maps.p070di.scopes.MapFeatureScope;
import com.expedia.android.maps.presenter.EGMapEvent;
import com.expedia.android.maps.presenter.EGMapPresenter;
import com.expedia.android.maps.presenter.EGMapPresenterImpl;
import com.expedia.android.maps.routes.RouteManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapFeatureModule.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\r\u001a\u00020\bH\u0007¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/android/maps/di/modules/MapFeatureModule;", "", "<init>", "()V", "providesEGMapPresenter", "Lcom/expedia/android/maps/presenter/EGMapPresenter;", "Lcom/expedia/android/maps/presenter/EGMapEvent;", "directionsAPIManager", "Lcom/expedia/android/egdirections/DirectionsAPIManager;", "mapFeatureManager", "Lcom/expedia/android/maps/markers/MapFeatureManager;", "routeManager", "Lcom/expedia/android/maps/routes/RouteManager;", "provideDirectionsAPIManager", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapFeatureModule {
    public static final int $stable = 0;

    @MapFeatureScope
    @NotNull
    public final DirectionsAPIManager provideDirectionsAPIManager() {
        return new DirectionsAPIManager();
    }

    @NotNull
    public final EGMapPresenter<EGMapEvent> providesEGMapPresenter(@NotNull DirectionsAPIManager directionsAPIManager, @NotNull MapFeatureManager mapFeatureManager, @NotNull RouteManager routeManager) {
        Intrinsics.checkNotNullParameter(directionsAPIManager, "directionsAPIManager");
        Intrinsics.checkNotNullParameter(mapFeatureManager, "mapFeatureManager");
        Intrinsics.checkNotNullParameter(routeManager, "routeManager");
        EGMapPresenterImpl eGMapPresenterImpl = new EGMapPresenterImpl(directionsAPIManager, mapFeatureManager, routeManager);
        mapFeatureManager.initDelegate$com_expedia_android_maps(eGMapPresenterImpl);
        routeManager.setDelegate$com_expedia_android_maps(eGMapPresenterImpl);
        return eGMapPresenterImpl;
    }
}
