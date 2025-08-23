package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.clustering.EGMapCluster;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ListenersAndCallbacks.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J@\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGMapLifecycleEventListener;", "", "onMapLoaded", "", "cameraState", "Lcom/expedia/android/maps/api/EGCameraState;", "onMapContentPresented", "visibleFeatures", "", "Lcom/expedia/android/maps/api/MapFeature;", "visibleClusters", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "visibleBounds", "Lcom/expedia/android/maps/api/Bounds;", "visibleZoom", "", "Lcom/expedia/android/maps/api/ZoomLevel;", "visibleCenter", "Lcom/expedia/android/maps/api/EGLatLng;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGMapLifecycleEventListener {
    void onMapContentPresented(@NotNull List<MapFeature> visibleFeatures, @NotNull List<EGMapCluster> visibleClusters, @NotNull Bounds visibleBounds, float visibleZoom, @NotNull EGLatLng visibleCenter);

    void onMapLoaded(@NotNull EGCameraState cameraState);
}
