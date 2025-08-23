package com.expedia.android.maps.clustering.algorithm;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.clustering.utils.PlaneBound;
import com.expedia.android.maps.clustering.utils.Point;
import com.expedia.android.maps.clustering.utils.PointQuadTree;
import com.expedia.android.maps.clustering.utils.SphericalMercatorProjection;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: NonHierarchicalDistanceBasedAlgorithm.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 G2\u00020\u0001:\u0001GB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001aH\u0016J\u0016\u0010\"\u001a\u00020 2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0$H\u0016J\b\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001aH\u0016J\u0016\u0010(\u001a\u00020 2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0$H\u0016J\u0010\u0010)\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001aH\u0016J\u0014\u0010*\u001a\u00020 2\n\u0010+\u001a\u00060\u0005j\u0002`,H\u0007J\b\u0010-\u001a\u00020 H\u0002J\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0003H\u0002J\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002020$2\n\u0010+\u001a\u00060\u0005j\u0002`,H\u0016J\\\u00103\u001a\u00020&2\u0006\u00104\u001a\u00020\u00162\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u0016062\u0006\u00107\u001a\u00020/2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020/092\f\u0010:\u001a\b\u0012\u0004\u0012\u000202062\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020209H\u0002JH\u0010<\u001a\u00020&2\u0006\u0010=\u001a\u00020\u00162\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020/092\u0006\u00104\u001a\u00020\u00162\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u000202092\u0006\u0010>\u001a\u000202H\u0002J\u0018\u0010?\u001a\u00020/2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020AH\u0002J\u000e\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001a0$H\u0016J\u0010\u0010D\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001aH\u0016J\u000e\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001a0$H\u0016J\b\u0010F\u001a\u00020\u0003H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/algorithm/NonHierarchicalDistanceBasedAlgorithm;", "Lcom/expedia/android/maps/clustering/algorithm/ClusteringAlgorithm;", "minimumClusteringPoint", "", "minimumZoomLevel", "", "maximumZoomLevel", "maxDistance", "clusterType", "Lcom/expedia/android/maps/api/MapFeature$Type;", "<init>", "(IFFILcom/expedia/android/maps/api/MapFeature$Type;)V", "getMinimumClusteringPoint", "()I", "getMinimumZoomLevel", "()F", "getMaximumZoomLevel", "getMaxDistance", "getClusterType", "()Lcom/expedia/android/maps/api/MapFeature$Type;", "items", "Ljava/util/LinkedHashSet;", "Lcom/expedia/android/maps/clustering/algorithm/QuadItem;", "Lkotlin/collections/LinkedHashSet;", "nonClusteredItems", "", "Lcom/expedia/android/maps/api/MapFeature;", "quadTree", "Lcom/expedia/android/maps/clustering/utils/PointQuadTree;", "projection", "Lcom/expedia/android/maps/clustering/utils/SphericalMercatorProjection;", "addItem", "", "mapFeature", "addItems", "mapFeatures", "", "clearItems", "", "removeItem", "removeItems", "updateItem", "isZoomLevelInRange", "zoomLevel", "Lcom/expedia/android/maps/api/ZoomLevel;", "hasMinimumClusterPoints", "getZoomSpecificSpan", "", "discreteZoom", "getClusters", "Lcom/expedia/android/maps/clustering/algorithm/Cluster;", "evaluateClusterCandidate", "candidate", "visitedCandidates", "", "zoomSpecificSpan", "distanceToCluster", "", "results", "itemToCluster", "evaluateClusterItemCandidate", "clusterItem", "cluster", "distanceSquared", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/android/maps/clustering/utils/Point;", "b", "getItems", "contains", "getNonClusteredItems", "itemCount", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class NonHierarchicalDistanceBasedAlgorithm implements ClusteringAlgorithm {
    private static final int DEFAULT_MAX_DISTANCE_AT_ZOOM = 100;
    private static final int NUMBER_MAP_TILES_AT_RESOLUTION = 256;

    @NotNull
    private final MapFeature.Type clusterType;

    @NotNull
    private final LinkedHashSet<QuadItem> items;
    private final int maxDistance;
    private final float maximumZoomLevel;
    private final int minimumClusteringPoint;
    private final float minimumZoomLevel;

    @NotNull
    private final List<MapFeature> nonClusteredItems;

    @NotNull
    private final SphericalMercatorProjection projection;

    @NotNull
    private final PointQuadTree quadTree;
    public static final int $stable = 8;

    public NonHierarchicalDistanceBasedAlgorithm(int i14, float f14, float f15, int i15, @NotNull MapFeature.Type clusterType) {
        Intrinsics.checkNotNullParameter(clusterType, "clusterType");
        this.minimumClusteringPoint = i14;
        this.minimumZoomLevel = f14;
        this.maximumZoomLevel = f15;
        this.maxDistance = i15;
        this.clusterType = clusterType;
        this.items = new LinkedHashSet<>();
        this.nonClusteredItems = new ArrayList();
        this.quadTree = new PointQuadTree(MapConstants.DEFAULT_COORDINATE, 1.0d, MapConstants.DEFAULT_COORDINATE, 1.0d, 0, 16, null);
        this.projection = new SphericalMercatorProjection(1.0d);
    }

    private final double distanceSquared(Point a14, Point b14) {
        return ((a14.getX() - b14.getX()) * (a14.getX() - b14.getX())) + ((a14.getY() - b14.getY()) * (a14.getY() - b14.getY()));
    }

    private final void evaluateClusterCandidate(QuadItem candidate, Set<QuadItem> visitedCandidates, double zoomSpecificSpan, Map<QuadItem, Double> distanceToCluster, Set<Cluster> results, Map<QuadItem, Cluster> itemToCluster) {
        if (visitedCandidates.contains(candidate)) {
            return;
        }
        Collection<QuadItem> collectionSearch = this.quadTree.search(PlaneBound.INSTANCE.createBoundFromSpan(candidate.getPoint(), zoomSpecificSpan));
        if (collectionSearch.size() == 1) {
            this.nonClusteredItems.add(candidate.getMapFeature());
            visitedCandidates.add(candidate);
            distanceToCluster.put(candidate, Double.valueOf(MapConstants.DEFAULT_COORDINATE));
        } else {
            Cluster cluster = new Cluster(candidate.getMapFeature());
            results.add(cluster);
            Iterator<QuadItem> it = collectionSearch.iterator();
            while (it.hasNext()) {
                evaluateClusterItemCandidate(it.next(), distanceToCluster, candidate, itemToCluster, cluster);
            }
            visitedCandidates.addAll(collectionSearch);
        }
    }

    private final void evaluateClusterItemCandidate(QuadItem clusterItem, Map<QuadItem, Double> distanceToCluster, QuadItem candidate, Map<QuadItem, Cluster> itemToCluster, Cluster cluster) {
        List<MapFeature> items;
        Double d14 = distanceToCluster.get(clusterItem);
        double dDistanceSquared = distanceSquared(clusterItem.getPoint(), candidate.getPoint());
        if (d14 != null) {
            if (d14.doubleValue() < dDistanceSquared) {
                return;
            }
            Cluster cluster2 = itemToCluster.get(clusterItem);
            if (cluster2 != null && (items = cluster2.getItems()) != null) {
                items.remove(clusterItem.getMapFeature());
            }
        }
        distanceToCluster.put(clusterItem, Double.valueOf(dDistanceSquared));
        cluster.getItems().add(clusterItem.getMapFeature());
        itemToCluster.put(clusterItem, cluster);
    }

    private final double getZoomSpecificSpan(int discreteZoom) {
        return (getMaxDistance() / Math.pow(2.0d, discreteZoom)) / 256;
    }

    private final boolean hasMinimumClusterPoints() {
        return this.items.size() >= getMinimumClusteringPoint();
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public boolean addItem(@NotNull MapFeature mapFeature) {
        boolean zAdd;
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        if (contains(mapFeature) || mapFeature.getLatLng() == null) {
            return false;
        }
        QuadItem quadItem = new QuadItem(mapFeature, this.projection.toPoint(mapFeature.getLatLng()));
        synchronized (this.quadTree) {
            zAdd = this.items.add(quadItem);
            this.quadTree.add(quadItem);
            Unit unit = Unit.f159932a;
        }
        return zAdd;
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public boolean addItems(@NotNull List<MapFeature> mapFeatures) {
        Intrinsics.checkNotNullParameter(mapFeatures, "mapFeatures");
        while (true) {
            boolean z14 = false;
            for (MapFeature mapFeature : mapFeatures) {
                if (!contains(mapFeature)) {
                    if (addItem(mapFeature) || z14) {
                        z14 = true;
                    }
                }
            }
            return z14;
        }
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public void clearItems() {
        synchronized (this.quadTree) {
            this.items.clear();
            this.quadTree.clear();
            Unit unit = Unit.f159932a;
        }
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public boolean contains(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        if (mapFeature.getLatLng() == null) {
            return false;
        }
        return this.items.contains(new QuadItem(mapFeature, this.projection.toPoint(mapFeature.getLatLng())));
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    @NotNull
    public MapFeature.Type getClusterType() {
        return this.clusterType;
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    @NotNull
    public List<Cluster> getClusters(float zoomLevel) {
        NonHierarchicalDistanceBasedAlgorithm nonHierarchicalDistanceBasedAlgorithm;
        this.nonClusteredItems.clear();
        if (!hasMinimumClusterPoints() || !isZoomLevelInRange(zoomLevel)) {
            Iterator<T> it = this.items.iterator();
            while (it.hasNext()) {
                this.nonClusteredItems.add(((QuadItem) it.next()).getMapFeature());
            }
            return C41063f.m123527n();
        }
        double zoomSpecificSpan = getZoomSpecificSpan((int) zoomLevel);
        HashSet hashSet = new HashSet();
        HashSet<Cluster> hashSet2 = new HashSet();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        synchronized (this.quadTree) {
            try {
                Iterator<QuadItem> it4 = this.items.iterator();
                Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                while (it4.hasNext()) {
                    QuadItem next = it4.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    QuadItem quadItem = next;
                    NonHierarchicalDistanceBasedAlgorithm nonHierarchicalDistanceBasedAlgorithm2 = this;
                    nonHierarchicalDistanceBasedAlgorithm2.evaluateClusterCandidate(quadItem, hashSet, zoomSpecificSpan, map, hashSet2, map2);
                    this = nonHierarchicalDistanceBasedAlgorithm2;
                }
                nonHierarchicalDistanceBasedAlgorithm = this;
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Cluster cluster : hashSet2) {
            if (cluster.getItems().size() < nonHierarchicalDistanceBasedAlgorithm.getMinimumClusteringPoint()) {
                nonHierarchicalDistanceBasedAlgorithm.nonClusteredItems.addAll(cluster.getItems());
            } else {
                arrayList.add(cluster);
            }
        }
        return arrayList;
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    @NotNull
    public List<MapFeature> getItems() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.quadTree) {
            try {
                Iterator<T> it = this.items.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((QuadItem) it.next()).getMapFeature());
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return CollectionsKt.m123352q1(linkedHashSet);
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public int getMaxDistance() {
        return this.maxDistance;
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public float getMaximumZoomLevel() {
        return this.maximumZoomLevel;
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public int getMinimumClusteringPoint() {
        return this.minimumClusteringPoint;
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public float getMinimumZoomLevel() {
        return this.minimumZoomLevel;
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    @NotNull
    public List<MapFeature> getNonClusteredItems() {
        return this.nonClusteredItems;
    }

    public final boolean isZoomLevelInRange(float zoomLevel) {
        return zoomLevel <= getMaximumZoomLevel() && getMinimumZoomLevel() <= zoomLevel;
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public int itemCount() {
        return this.items.size();
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public boolean removeItem(@NotNull MapFeature mapFeature) {
        boolean zRemove;
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        if (mapFeature.getLatLng() == null) {
            return false;
        }
        QuadItem quadItem = new QuadItem(mapFeature, this.projection.toPoint(mapFeature.getLatLng()));
        synchronized (this.quadTree) {
            try {
                zRemove = this.items.remove(quadItem) ? this.quadTree.remove(quadItem) : false;
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zRemove;
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public boolean removeItems(@NotNull List<MapFeature> mapFeatures) {
        boolean z14;
        Intrinsics.checkNotNullParameter(mapFeatures, "mapFeatures");
        synchronized (this.quadTree) {
            try {
                z14 = false;
                for (MapFeature mapFeature : mapFeatures) {
                    if (mapFeature.getLatLng() != null) {
                        QuadItem quadItem = new QuadItem(mapFeature, this.projection.toPoint(mapFeature.getLatLng()));
                        if (this.items.remove(quadItem)) {
                            this.quadTree.remove(quadItem);
                            z14 = true;
                        }
                    }
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return z14;
    }

    @Override // com.expedia.android.maps.clustering.algorithm.ClusteringAlgorithm
    public boolean updateItem(@NotNull MapFeature mapFeature) {
        boolean zAddItem;
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        synchronized (this.quadTree) {
            try {
                zAddItem = removeItem(mapFeature) ? addItem(mapFeature) : false;
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zAddItem;
    }

    public /* synthetic */ NonHierarchicalDistanceBasedAlgorithm(int i14, float f14, float f15, int i15, MapFeature.Type type, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, f14, f15, (i16 & 8) != 0 ? 100 : i15, type);
    }
}
