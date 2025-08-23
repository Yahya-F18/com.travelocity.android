package com.expedia.packages.psr.common.sharedUI.compose.map;

import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.compose.MapStates;
import com.expedia.android.maps.view.MapProviderConfig;
import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import ke.EgdsBasicMap;
import ke.EgdsDynamicMapConfig;
import ke.EgdsMapFeature;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.nn0;
import md0.on0;
import md0.qn0;
import md0.sn0;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p813zj.Coordinates;

/* compiled from: MapDataFactory.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010!\u001a\u00020\u001f*\u00020\u001e2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010&\u001a\u00020\t2\u0006\u0010#\u001a\u00020\bH\u0000¢\u0006\u0004\b$\u0010%J#\u0010)\u001a\u0004\u0018\u00010\u001f2\u0006\u0010#\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u0004\u0018\u00010\u000b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b*\u0010\rJ\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050,2\u0006\u0010#\u001a\u00020\bH\u0000¢\u0006\u0004\b-\u0010.¨\u00060"}, m122960d2 = {"Lcom/expedia/packages/psr/common/sharedUI/compose/map/MapDataFactory;", "", "<init>", "()V", "Lke/d1;", "Lcom/expedia/android/maps/api/MapFeature;", "toMapFeature", "(Lke/d1;)Lcom/expedia/android/maps/api/MapFeature;", "Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapData;", "", "animateCameraMove", "Lcom/expedia/android/maps/compose/MapStates$CameraState;", "toCameraState", "(Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapData;Z)Lcom/expedia/android/maps/compose/MapStates$CameraState;", "Lmd0/nn0;", "Lcom/expedia/android/maps/api/MapFeature$Type;", "toMapFeatureType", "(Lmd0/nn0;)Lcom/expedia/android/maps/api/MapFeature$Type;", "Lmd0/qn0;", "Lcom/expedia/android/maps/api/MapIdentifiable$Status;", "toMapFeatureStatus", "(Lmd0/qn0;)Lcom/expedia/android/maps/api/MapIdentifiable$Status;", "Lzj/n;", "Lcom/expedia/android/maps/api/EGLatLng;", "toEGLatLng", "(Lzj/n;)Lcom/expedia/android/maps/api/EGLatLng;", "Lmd0/sn0;", "Lcom/expedia/android/maps/view/MapProviderConfig;", "toMapProvider", "(Lmd0/sn0;)Lcom/expedia/android/maps/view/MapProviderConfig;", "Lke/b1;", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "referenceConfig", "toEGMapConfig", "(Lke/b1;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "map", "containsConfigResponse$packages_release", "(Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapData;)Z", "containsConfigResponse", "getMapConfiguration$packages_release", "(Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapData;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "getMapConfiguration", "getCameraState$packages_release", "getCameraState", "", "getMarkerList$packages_release", "(Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapData;)Ljava/util/List;", "getMarkerList", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class MapDataFactory {
    public static final int $stable = 0;

    @NotNull
    public static final MapDataFactory INSTANCE = new MapDataFactory();

    /* compiled from: MapDataFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[on0.values().length];
            try {
                iArr[on0.f197147g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[on0.f197148h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[on0.f197151k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[nn0.values().length];
            try {
                iArr2[nn0.f196485g.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[qn0.values().length];
            try {
                iArr3[qn0.f198493g.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[qn0.f198494h.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[qn0.f198495i.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[sn0.values().length];
            try {
                iArr4[sn0.f200916g.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    private MapDataFactory() {
    }

    private final MapStates.CameraState toCameraState(DynamicMapData dynamicMapData, boolean z14) {
        on0 initialViewport = dynamicMapData.getInitialViewport();
        int i14 = initialViewport == null ? -1 : WhenMappings.$EnumSwitchMapping$0[initialViewport.ordinal()];
        if (i14 == 1) {
            EgdsBasicMap.Bounds bounds = dynamicMapData.getBounds();
            if (bounds == null) {
                return null;
            }
            MapDataFactory mapDataFactory = INSTANCE;
            return new MapStates.CameraState.CameraBounds(new Bounds(mapDataFactory.toEGLatLng(bounds.getSouthwest().getCoordinates()), mapDataFactory.toEGLatLng(bounds.getNortheast().getCoordinates())), Boolean.valueOf(z14), null, null, 12, null);
        }
        if (i14 != 2) {
            if (i14 != 3) {
                return null;
            }
            return new MapStates.CameraState.VisibleMapIdentifiables(false, false, false, false, false, false, null, null, null, 511, null);
        }
        EgdsBasicMap.Center center = dynamicMapData.getCenter();
        if (center == null) {
            return null;
        }
        return new MapStates.CameraState.CenterAndZoomLatLng(new EGLatLng(center.getCoordinates().getLatitude(), center.getCoordinates().getLongitude()), Boolean.valueOf(z14), null, null, null, dynamicMapData.getZoom() != null ? Float.valueOf(r14.intValue()) : null, 28, null);
    }

    private final EGLatLng toEGLatLng(Coordinates coordinates) {
        return new EGLatLng(coordinates.getLatitude(), coordinates.getLongitude());
    }

    private final EGMapConfiguration toEGMapConfig(EgdsDynamicMapConfig egdsDynamicMapConfig, EGMapConfiguration eGMapConfiguration) {
        MapProviderConfig mapProvider = toMapProvider(egdsDynamicMapConfig.getEgdsMapProvider());
        String mapId = egdsDynamicMapConfig.getMapId();
        if (mapId == null) {
            mapId = mapProvider == MapProviderConfig.GOOGLE ? eGMapConfiguration.getStyleConfiguration().getGoogleMapStyleId() : eGMapConfiguration.getStyleConfiguration().getMapboxStyleId();
        }
        EGMapStyleConfiguration styleConfiguration = eGMapConfiguration.getStyleConfiguration();
        String googleMapStyleId = mapProvider == MapProviderConfig.GOOGLE ? mapId : eGMapConfiguration.getStyleConfiguration().getGoogleMapStyleId();
        if (mapProvider != MapProviderConfig.MAPBOX) {
            mapId = eGMapConfiguration.getStyleConfiguration().getMapboxStyleId();
        }
        return eGMapConfiguration.copy(((-269189137) & 1) != 0 ? eGMapConfiguration.defaultZoomLevel : 0.0f, ((-269189137) & 2) != 0 ? eGMapConfiguration._mapProvider : mapProvider, ((-269189137) & 4) != 0 ? eGMapConfiguration.defaultPushDataAction : null, ((-269189137) & 8) != 0 ? eGMapConfiguration.centerCamera : false, ((-269189137) & 16) != 0 ? eGMapConfiguration.animateCameraMoves : false, ((-269189137) & 32) != 0 ? eGMapConfiguration.cameraAnimationDuration : 0, ((-269189137) & 64) != 0 ? eGMapConfiguration.cameraPadding : 0, ((-269189137) & 128) != 0 ? eGMapConfiguration._mapPaddingLeft : 0, ((-269189137) & 256) != 0 ? eGMapConfiguration._mapPaddingTop : 0, ((-269189137) & 512) != 0 ? eGMapConfiguration._mapPaddingRight : 0, ((-269189137) & 1024) != 0 ? eGMapConfiguration._mapPaddingBottom : 0, ((-269189137) & 2048) != 0 ? eGMapConfiguration._minZoomLevel : 0.0f, ((-269189137) & 4096) != 0 ? eGMapConfiguration._maxZoomLevel : 0.0f, ((-269189137) & Segment.SIZE) != 0 ? eGMapConfiguration.navigationWalkingLimit : 0, ((-269189137) & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? eGMapConfiguration._externalConfigEndpoint : null, ((-269189137) & 32768) != 0 ? eGMapConfiguration.markerFactory : null, ((-269189137) & 65536) != 0 ? eGMapConfiguration.actionOnMapClick : null, ((-269189137) & 131072) != 0 ? eGMapConfiguration.popupFactory : null, ((-269189137) & 262144) != 0 ? eGMapConfiguration.pointOfInterestClickedListener : null, ((-269189137) & 524288) != 0 ? eGMapConfiguration.mapFeatureClickedListener : null, ((-269189137) & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? eGMapConfiguration.polygonClickedListener : null, ((-269189137) & 2097152) != 0 ? eGMapConfiguration.mapClickListener : null, ((-269189137) & 4194304) != 0 ? eGMapConfiguration.routeClickedListener : null, ((-269189137) & 8388608) != 0 ? eGMapConfiguration.clusterClickedListener : null, ((-269189137) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? eGMapConfiguration.popupClickedListener : null, ((-269189137) & 33554432) != 0 ? eGMapConfiguration.cameraMoveStartedListener : null, ((-269189137) & 67108864) != 0 ? eGMapConfiguration.cameraMoveListener : null, ((-269189137) & 134217728) != 0 ? eGMapConfiguration.cameraMoveEndedListener : null, ((-269189137) & 268435456) != 0 ? eGMapConfiguration.zoomChangeListener : null, ((-269189137) & 536870912) != 0 ? eGMapConfiguration.tiltChangeListener : null, ((-269189137) & 1073741824) != 0 ? eGMapConfiguration.bearingChangeListener : null, ((-269189137) & Integer.MIN_VALUE) != 0 ? eGMapConfiguration.centerChangeListener : null, (407 & 1) != 0 ? eGMapConfiguration.mapLifecycleEventListener : null, (407 & 2) != 0 ? eGMapConfiguration.externalActionProvider : null, (407 & 4) != 0 ? eGMapConfiguration.mapLogger : null, (407 & 8) != 0 ? eGMapConfiguration._placeFeatureConfiguration : null, (407 & 16) != 0 ? eGMapConfiguration._propertyFeatureConfiguration : null, (407 & 32) != 0 ? eGMapConfiguration._gesturesConfiguration : null, (407 & 64) != 0 ? eGMapConfiguration._styleConfiguration : EGMapStyleConfiguration.copy$default(styleConfiguration, false, false, false, false, false, googleMapStyleId, mapId, null, null, null, 927, null), (407 & 128) != 0 ? eGMapConfiguration._routesConfiguration : null, (407 & 256) != 0 ? eGMapConfiguration._tileServerConfiguration : null);
    }

    private final MapFeature toMapFeature(EgdsMapFeature egdsMapFeature) {
        MapFeature.Type mapFeatureType;
        MapIdentifiable.Status mapFeatureStatus;
        String id4 = egdsMapFeature.getId();
        if (id4 == null) {
            id4 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(id4, "toString(...)");
        }
        String str = id4;
        nn0 type = egdsMapFeature.getType();
        if (type == null || (mapFeatureType = toMapFeatureType(type)) == null) {
            mapFeatureType = MapFeature.Type.PLACE;
        }
        MapFeature.Type type2 = mapFeatureType;
        EGLatLng eGLatLng = toEGLatLng(egdsMapFeature.getMarkerPosition().getCoordinates());
        String strValueOf = String.valueOf(egdsMapFeature.getText());
        String strValueOf2 = String.valueOf(egdsMapFeature.getName());
        qn0 markerStatus = egdsMapFeature.getMarkerStatus();
        if (markerStatus == null || (mapFeatureStatus = toMapFeatureStatus(markerStatus)) == null) {
            mapFeatureStatus = MapIdentifiable.Status.Unknown.INSTANCE;
        }
        return new MapFeature(str, eGLatLng, null, mapFeatureStatus, CollectionsKt.m123362v1(egdsMapFeature.m120575j()), type2, strValueOf, strValueOf2, null, false, 772, null);
    }

    private final MapIdentifiable.Status toMapFeatureStatus(qn0 qn0Var) {
        int i14 = WhenMappings.$EnumSwitchMapping$2[qn0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? MapIdentifiable.Status.Unknown.INSTANCE : MapIdentifiable.Status.Unavailable.INSTANCE : MapIdentifiable.Status.Filtered.INSTANCE : MapIdentifiable.Status.Available.INSTANCE;
    }

    private final MapFeature.Type toMapFeatureType(nn0 nn0Var) {
        return WhenMappings.$EnumSwitchMapping$1[nn0Var.ordinal()] == 1 ? MapFeature.Type.PLACE : MapFeature.Type.PROPERTY;
    }

    private final MapProviderConfig toMapProvider(sn0 sn0Var) {
        return WhenMappings.$EnumSwitchMapping$3[sn0Var.ordinal()] == 1 ? MapProviderConfig.GOOGLE : MapProviderConfig.MAPBOX;
    }

    public final boolean containsConfigResponse$packages_release(@NotNull DynamicMapData map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return map.getConfig().getEgdsDynamicMapConfig() != null;
    }

    public final MapStates.CameraState getCameraState$packages_release(@NotNull DynamicMapData map, boolean animateCameraMove) {
        Intrinsics.checkNotNullParameter(map, "map");
        return toCameraState(map, animateCameraMove);
    }

    public final EGMapConfiguration getMapConfiguration$packages_release(@NotNull DynamicMapData map, EGMapConfiguration referenceConfig) {
        Intrinsics.checkNotNullParameter(map, "map");
        EgdsDynamicMapConfig egdsDynamicMapConfig = map.getConfig().getEgdsDynamicMapConfig();
        if (egdsDynamicMapConfig != null) {
            return toEGMapConfig(egdsDynamicMapConfig, referenceConfig == null ? new EGMapConfiguration(0.0f, null, null, false, false, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 511, null) : referenceConfig);
        }
        return null;
    }

    @NotNull
    public final List<MapFeature> getMarkerList$packages_release(@NotNull DynamicMapData map) {
        EgdsMapFeature egdsMapFeature;
        Intrinsics.checkNotNullParameter(map, "map");
        List<EgdsBasicMap.Marker> markers = map.getMarkerList().getMarkers();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = markers.iterator();
        while (it.hasNext()) {
            EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature = ((EgdsBasicMap.Marker) it.next()).getOnEGDSMapFeature();
            MapFeature mapFeature = (onEGDSMapFeature == null || (egdsMapFeature = onEGDSMapFeature.getEgdsMapFeature()) == null) ? null : INSTANCE.toMapFeature(egdsMapFeature);
            if (mapFeature != null) {
                arrayList.add(mapFeature);
            }
        }
        return arrayList;
    }
}
