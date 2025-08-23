package com.expedia.android.maps.clustering.animation;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.BoundsKt;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.android.maps.common.EGMapFeatureInformationRelay;
import com.expedia.android.maps.presenter.EGMapEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClusterAnimationManager.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\b\u0012\"\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007`\b\u0012\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u0005j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n`\b¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\u0006\u0010\u001a\u001a\u00020\u001bJ2\u0010\u001c\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0002J@\u0010\u001e\u001a\u00020\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002J \u0010 \u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0002J \u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010$\u001a\u00020\n2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010\u00072\u0006\u0010&\u001a\u00020\nH\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010\u00072\u0006\u0010&\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u0005j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006'"}, m122960d2 = {"Lcom/expedia/android/maps/clustering/animation/ClusterAnimationManager;", "", "delegate", "Lcom/expedia/android/maps/common/EGMapFeatureInformationRelay;", "mapFeatureToEgMarker", "Ljava/util/LinkedHashMap;", "Lcom/expedia/android/maps/api/MapFeature;", "Lcom/expedia/android/maps/api/EGMarker;", "Lkotlin/collections/LinkedHashMap;", "clusterToEgMarker", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "idToCluster", "", "<init>", "(Lcom/expedia/android/maps/common/EGMapFeatureInformationRelay;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;)V", "currentVisibleBound", "Lcom/expedia/android/maps/api/Bounds;", "getCurrentVisibleBound", "()Lcom/expedia/android/maps/api/Bounds;", "setCurrentVisibleBound", "(Lcom/expedia/android/maps/api/Bounds;)V", "createClusterAndMarker", "", "newClustersList", "", "newMapFeaturesList", "zoomType", "Lcom/expedia/android/maps/clustering/animation/ZoomType;", "pushDataForZoomInEvent", "oldClustersList", "pushDataForZoomOutEvent", "oldMapFeaturesList", "findRootClusterForMapFeature", "mapFeature", "clusterList", "findRootCluster", "cluster", "generateEGMarker", "item", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ClusterAnimationManager {
    public static final int $stable = 8;

    @NotNull
    private final LinkedHashMap<EGMapCluster, EGMarker> clusterToEgMarker;

    @NotNull
    private Bounds currentVisibleBound;

    @NotNull
    private final EGMapFeatureInformationRelay delegate;

    @NotNull
    private final LinkedHashMap<String, EGMapCluster> idToCluster;

    @NotNull
    private final LinkedHashMap<MapFeature, EGMarker> mapFeatureToEgMarker;

    /* compiled from: ClusterAnimationManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ZoomType.values().length];
            try {
                iArr[ZoomType.ZOOM_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ZoomType.ZOOM_OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ClusterAnimationManager(@NotNull EGMapFeatureInformationRelay delegate, @NotNull LinkedHashMap<MapFeature, EGMarker> mapFeatureToEgMarker, @NotNull LinkedHashMap<EGMapCluster, EGMarker> clusterToEgMarker, @NotNull LinkedHashMap<String, EGMapCluster> idToCluster) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(mapFeatureToEgMarker, "mapFeatureToEgMarker");
        Intrinsics.checkNotNullParameter(clusterToEgMarker, "clusterToEgMarker");
        Intrinsics.checkNotNullParameter(idToCluster, "idToCluster");
        this.delegate = delegate;
        this.mapFeatureToEgMarker = mapFeatureToEgMarker;
        this.clusterToEgMarker = clusterToEgMarker;
        this.idToCluster = idToCluster;
        this.currentVisibleBound = Bounds.INSTANCE.world();
    }

    private final EGMapCluster findRootCluster(EGMapCluster cluster, List<EGMapCluster> clusterList) {
        EGMapCluster eGMapCluster = null;
        if (BoundsKt.contains(this.currentVisibleBound, cluster.getCenter())) {
            float f14 = 0.0f;
            for (EGMapCluster eGMapCluster2 : clusterList) {
                float size = CollectionsKt.m123296A0(eGMapCluster2.getMapFeatures(), CollectionsKt.m123362v1(cluster.getMapFeatures())).size() / cluster.getMapFeatures().size();
                if (size > f14) {
                    eGMapCluster = eGMapCluster2;
                    f14 = size;
                }
            }
        }
        return eGMapCluster;
    }

    private final EGMapCluster findRootClusterForMapFeature(MapFeature mapFeature, List<EGMapCluster> clusterList) {
        if (mapFeature.getLatLng() != null && BoundsKt.contains(this.currentVisibleBound, mapFeature.getLatLng())) {
            for (EGMapCluster eGMapCluster : clusterList) {
                if (Intrinsics.m123810e(mapFeature.getConfiguration$com_expedia_android_maps().getMarkerConfiguration().getClusterID(), eGMapCluster.getClusterID()) && eGMapCluster.getMapFeatures().contains(mapFeature)) {
                    return eGMapCluster;
                }
            }
        }
        return null;
    }

    private final EGMarker generateEGMarker(EGMapCluster item) {
        EGMarker eGMarkerGenerateClusterMarker;
        MarkerFactory markerFactory = this.delegate.getMarkerFactory();
        if (markerFactory == null || (eGMarkerGenerateClusterMarker = markerFactory.generateClusterMarker(item)) == null) {
            return null;
        }
        this.clusterToEgMarker.put(item, eGMarkerGenerateClusterMarker);
        this.idToCluster.put(item.getId(), item);
        return eGMarkerGenerateClusterMarker;
    }

    private final void pushDataForZoomInEvent(List<MapFeature> newMapFeaturesList, List<EGMapCluster> newClustersList, List<EGMapCluster> oldClustersList) {
        if (this.delegate.getMarkerFactory() == null) {
            return;
        }
        EGMapFeatureInformationRelay eGMapFeatureInformationRelay = this.delegate;
        Collection<EGMarker> collectionValues = this.mapFeatureToEgMarker.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List listQ1 = CollectionsKt.m123352q1(collectionValues);
        Collection<EGMarker> collectionValues2 = this.clusterToEgMarker.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        eGMapFeatureInformationRelay.sendEventToView(new EGMapEvent.RemoveFeatureData(CollectionsKt.m123319V0(listQ1, CollectionsKt.m123352q1(collectionValues2)), C41063f.m123527n()));
        this.clusterToEgMarker.clear();
        this.mapFeatureToEgMarker.clear();
        this.idToCluster.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (EGMapCluster eGMapCluster : newClustersList) {
            EGMarker eGMarkerGenerateEGMarker = generateEGMarker(eGMapCluster);
            if (eGMarkerGenerateEGMarker != null) {
                EGMapCluster eGMapClusterFindRootCluster = findRootCluster(eGMapCluster, oldClustersList);
                if (eGMapClusterFindRootCluster != null) {
                    arrayList2.add(new MarkerAnimation(eGMarkerGenerateEGMarker, eGMapClusterFindRootCluster.getCenter(), eGMapCluster.getCenter(), false, 8, null));
                } else {
                    arrayList.add(eGMarkerGenerateEGMarker);
                }
            }
        }
        for (MapFeature mapFeature : newMapFeaturesList) {
            EGMarker eGMarkerGenerateEGMarker2 = generateEGMarker(mapFeature);
            if (eGMarkerGenerateEGMarker2 != null) {
                EGMapCluster eGMapClusterFindRootClusterForMapFeature = findRootClusterForMapFeature(mapFeature, oldClustersList);
                if (eGMapClusterFindRootClusterForMapFeature != null) {
                    arrayList2.add(new MarkerAnimation(eGMarkerGenerateEGMarker2, eGMapClusterFindRootClusterForMapFeature.getCenter(), eGMarkerGenerateEGMarker2.getLatLng(), false, 8, null));
                } else {
                    arrayList.add(eGMarkerGenerateEGMarker2);
                }
            }
        }
        this.delegate.sendEventToView(new EGMapEvent.Animate(ZoomType.ZOOM_IN, arrayList2));
        this.delegate.sendEventToView(new EGMapEvent.MergeFeatureData(arrayList, C41063f.m123527n()));
    }

    private final void pushDataForZoomOutEvent(List<MapFeature> oldMapFeaturesList, List<EGMapCluster> oldClustersList, List<EGMapCluster> newClustersList, List<MapFeature> newMapFeaturesList) {
        if (this.delegate.getMarkerFactory() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (MapFeature mapFeature : oldMapFeaturesList) {
            EGMapCluster eGMapClusterFindRootClusterForMapFeature = findRootClusterForMapFeature(mapFeature, newClustersList);
            EGMarker eGMarker = this.mapFeatureToEgMarker.get(mapFeature);
            if (eGMarker != null && eGMapClusterFindRootClusterForMapFeature != null) {
                arrayList.add(new MarkerAnimation(eGMarker, eGMarker.getLatLng(), eGMapClusterFindRootClusterForMapFeature.getCenter(), true));
            } else if (eGMarker != null) {
                arrayList2.add(eGMarker);
            }
        }
        for (EGMapCluster eGMapCluster : oldClustersList) {
            EGMapCluster eGMapClusterFindRootCluster = findRootCluster(eGMapCluster, newClustersList);
            EGMarker eGMarker2 = this.clusterToEgMarker.get(eGMapCluster);
            if (eGMapClusterFindRootCluster != null && !Intrinsics.m123810e(eGMapClusterFindRootCluster.getCenter(), eGMapCluster.getCenter()) && eGMarker2 != null) {
                arrayList.add(new MarkerAnimation(eGMarker2, eGMapCluster.getCenter(), eGMapClusterFindRootCluster.getCenter(), true));
            } else if (eGMarker2 != null) {
                arrayList2.add(eGMarker2);
            }
        }
        this.mapFeatureToEgMarker.clear();
        this.clusterToEgMarker.clear();
        this.idToCluster.clear();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = newClustersList.iterator();
        while (it.hasNext()) {
            EGMarker eGMarkerGenerateEGMarker = generateEGMarker((EGMapCluster) it.next());
            if (eGMarkerGenerateEGMarker != null) {
                arrayList3.add(eGMarkerGenerateEGMarker);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it4 = newMapFeaturesList.iterator();
        while (it4.hasNext()) {
            EGMarker eGMarkerGenerateEGMarker2 = generateEGMarker((MapFeature) it4.next());
            if (eGMarkerGenerateEGMarker2 != null) {
                arrayList4.add(eGMarkerGenerateEGMarker2);
            }
        }
        List listV0 = CollectionsKt.m123319V0(arrayList3, arrayList4);
        this.delegate.sendEventToView(new EGMapEvent.RemoveFeatureData(arrayList2, C41063f.m123527n()));
        this.delegate.sendEventToView(new EGMapEvent.Animate(ZoomType.ZOOM_OUT, arrayList));
        this.delegate.sendEventToView(new EGMapEvent.MergeFeatureData(listV0, C41063f.m123527n()));
    }

    public final void createClusterAndMarker(@NotNull List<EGMapCluster> newClustersList, @NotNull List<MapFeature> newMapFeaturesList, @NotNull ZoomType zoomType) {
        Intrinsics.checkNotNullParameter(newClustersList, "newClustersList");
        Intrinsics.checkNotNullParameter(newMapFeaturesList, "newMapFeaturesList");
        Intrinsics.checkNotNullParameter(zoomType, "zoomType");
        int i14 = WhenMappings.$EnumSwitchMapping$0[zoomType.ordinal()];
        if (i14 == 1) {
            Set<EGMapCluster> setKeySet = this.clusterToEgMarker.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            pushDataForZoomInEvent(newMapFeaturesList, newClustersList, CollectionsKt.m123352q1(setKeySet));
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Set<MapFeature> setKeySet2 = this.mapFeatureToEgMarker.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            List<MapFeature> listQ1 = CollectionsKt.m123352q1(setKeySet2);
            Set<EGMapCluster> setKeySet3 = this.clusterToEgMarker.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet3, "<get-keys>(...)");
            pushDataForZoomOutEvent(listQ1, CollectionsKt.m123352q1(setKeySet3), newClustersList, newMapFeaturesList);
        }
    }

    @NotNull
    public final Bounds getCurrentVisibleBound() {
        return this.currentVisibleBound;
    }

    public final void setCurrentVisibleBound(@NotNull Bounds bounds) {
        Intrinsics.checkNotNullParameter(bounds, "<set-?>");
        this.currentVisibleBound = bounds;
    }

    private final EGMarker generateEGMarker(MapFeature item) {
        MarkerFactory markerFactory;
        EGMarker eGMarkerGenerateEGMarker;
        if (item.getLatLng() == null || (markerFactory = this.delegate.getMarkerFactory()) == null || (eGMarkerGenerateEGMarker = markerFactory.generateEGMarker(item)) == null) {
            return null;
        }
        this.mapFeatureToEgMarker.put(item, eGMarkerGenerateEGMarker);
        return eGMarkerGenerateEGMarker;
    }
}
