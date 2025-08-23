package com.expedia.android.maps.clustering.algorithm;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapFeature;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClusteringAlgorithm.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0016\u0010\u0016\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0018H&J\b\u0010\u0019\u001a\u00020\u001aH&J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0016\u0010\u001d\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0018H&J\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00182\n\u0010 \u001a\u00060\u0007j\u0002`!H&J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u0018H&J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u0018H&J\b\u0010$\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006&"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/algorithm/ClusteringAlgorithm;", "", "minimumClusteringPoint", "", "getMinimumClusteringPoint", "()I", "minimumZoomLevel", "", "getMinimumZoomLevel", "()F", "maximumZoomLevel", "getMaximumZoomLevel", "maxDistance", "getMaxDistance", "clusterType", "Lcom/expedia/android/maps/api/MapFeature$Type;", "getClusterType", "()Lcom/expedia/android/maps/api/MapFeature$Type;", "addItem", "", "mapFeature", "Lcom/expedia/android/maps/api/MapFeature;", "addItems", "mapFeatures", "", "clearItems", "", "removeItem", "updateItem", "removeItems", "getClusters", "Lcom/expedia/android/maps/clustering/algorithm/Cluster;", "zoomLevel", "Lcom/expedia/android/maps/api/ZoomLevel;", "getItems", "getNonClusteredItems", "itemCount", "contains", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ClusteringAlgorithm {
    boolean addItem(@NotNull MapFeature mapFeature);

    boolean addItems(@NotNull List<MapFeature> mapFeatures);

    void clearItems();

    boolean contains(@NotNull MapFeature mapFeature);

    @NotNull
    MapFeature.Type getClusterType();

    @NotNull
    List<Cluster> getClusters(float zoomLevel);

    @NotNull
    List<MapFeature> getItems();

    int getMaxDistance();

    float getMaximumZoomLevel();

    int getMinimumClusteringPoint();

    float getMinimumZoomLevel();

    @NotNull
    List<MapFeature> getNonClusteredItems();

    int itemCount();

    boolean removeItem(@NotNull MapFeature mapFeature);

    boolean removeItems(@NotNull List<MapFeature> mapFeatures);

    boolean updateItem(@NotNull MapFeature mapFeature);
}
