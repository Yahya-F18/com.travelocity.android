package yq1;

import android.content.Context;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.compose.MapStates;
import com.expedia.android.maps.view.MapProviderConfig;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hr1.C32768i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jr1.C37911b;
import ke.EgdsBasicMap;
import ke.EgdsDynamicMapConfig;
import ke.EgdsMapFeature;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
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
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u0004\u0018\u00010\u0013*\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0004*\u00020\u001aH\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u0013*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u0004\u0018\u00010\u000f*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\u0011J\u0013\u0010#\u001a\u00020\"*\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010'\u001a\u00020&*\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010+\u001a\u00020**\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010/\u001a\u00020.*\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u001b\u00102\u001a\u00020\u0006*\u0002012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Lyq1/i0;", "", "<init>", "()V", "Lyq1/a;", "map", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "referenceConfig", "Landroid/content/Context;", "context", "", "proximityFeatureEnabled", "b", "(Lyq1/a;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Landroid/content/Context;Z)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "animateCameraMove", "Lcom/expedia/android/maps/compose/MapStates$CameraState;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyq1/a;Z)Lcom/expedia/android/maps/compose/MapStates$CameraState;", "", "Lcom/expedia/android/maps/api/MapFeature;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyq1/a;)Ljava/util/List;", "", "initialSelectedFeature", "d", "(Ljava/util/List;Ljava/lang/String;)Lcom/expedia/android/maps/api/MapFeature;", "Lke/n0;", PhoneLaunchActivity.TAG, "(Lke/n0;)Lyq1/a;", "Lke/d1;", "i", "(Lke/d1;)Lcom/expedia/android/maps/api/MapFeature;", "e", "Lmd0/nn0;", "Lcom/expedia/android/maps/api/MapFeature$Type;", "k", "(Lmd0/nn0;)Lcom/expedia/android/maps/api/MapFeature$Type;", "Lmd0/qn0;", "Lcom/expedia/android/maps/api/MapIdentifiable$Status;", "j", "(Lmd0/qn0;)Lcom/expedia/android/maps/api/MapIdentifiable$Status;", "Lzj/n;", "Lcom/expedia/android/maps/api/EGLatLng;", "g", "(Lzj/n;)Lcom/expedia/android/maps/api/EGLatLng;", "Lmd0/sn0;", "Lcom/expedia/android/maps/view/MapProviderConfig;", "l", "(Lmd0/sn0;)Lcom/expedia/android/maps/view/MapProviderConfig;", "Lke/b1;", "h", "(Lke/b1;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yq1.i0 */
/* loaded from: classes18.dex */
public final class C85926i0 {

    /* renamed from: a */
    @NotNull
    public static final C85926i0 f354368a = new C85926i0();

    /* compiled from: MapDataFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yq1.i0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f354369a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f354370b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f354371c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f354372d;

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
            try {
                iArr[on0.f197149i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f354369a = iArr;
            int[] iArr2 = new int[nn0.values().length];
            try {
                iArr2[nn0.f196485g.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            f354370b = iArr2;
            int[] iArr3 = new int[qn0.values().length];
            try {
                iArr3[qn0.f198493g.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[qn0.f198494h.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[qn0.f198495i.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f354371c = iArr3;
            int[] iArr4 = new int[sn0.values().length];
            try {
                iArr4[sn0.f200916g.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            f354372d = iArr4;
        }
    }

    /* renamed from: a */
    public final MapStates.CameraState m269842a(@NotNull DynamicMapData map, boolean animateCameraMove) {
        Intrinsics.checkNotNullParameter(map, "map");
        return m269846e(map, animateCameraMove);
    }

    @NotNull
    /* renamed from: b */
    public final EGMapConfiguration m269843b(@NotNull DynamicMapData map, @NotNull EGMapConfiguration referenceConfig, @NotNull Context context, boolean proximityFeatureEnabled) {
        String externalConfigContent;
        EGMapConfiguration eGMapConfigurationFromJson;
        EGMapConfiguration eGMapConfigurationM269849h;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(referenceConfig, "referenceConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        EgdsDynamicMapConfig egdsDynamicMapConfig = map.getConfig().getEgdsDynamicMapConfig();
        if (egdsDynamicMapConfig != null && (eGMapConfigurationM269849h = m269849h(egdsDynamicMapConfig, referenceConfig)) != null) {
            referenceConfig = eGMapConfigurationM269849h;
        }
        EgdsDynamicMapConfig egdsDynamicMapConfig2 = map.getConfig().getEgdsDynamicMapConfig();
        if (egdsDynamicMapConfig2 != null && (externalConfigContent = egdsDynamicMapConfig2.getExternalConfigContent()) != null && (eGMapConfigurationFromJson = EGMapConfiguration.INSTANCE.fromJson(referenceConfig, externalConfigContent)) != null) {
            referenceConfig = eGMapConfigurationFromJson;
        }
        return proximityFeatureEnabled ? C32768i.m97250d(referenceConfig, context) : referenceConfig;
    }

    @NotNull
    /* renamed from: c */
    public final List<MapFeature> m269844c(@NotNull DynamicMapData map) {
        EgdsMapFeature egdsMapFeature;
        Intrinsics.checkNotNullParameter(map, "map");
        List<EgdsBasicMap.Marker> listM269836a = map.getMarkerList().m269836a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM269836a.iterator();
        while (it.hasNext()) {
            EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature = ((EgdsBasicMap.Marker) it.next()).getOnEGDSMapFeature();
            MapFeature mapFeatureM269850i = (onEGDSMapFeature == null || (egdsMapFeature = onEGDSMapFeature.getEgdsMapFeature()) == null) ? null : f354368a.m269850i(egdsMapFeature);
            if (mapFeatureM269850i != null) {
                arrayList.add(mapFeatureM269850i);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public final MapFeature m269845d(@NotNull List<MapFeature> list, String str) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((MapFeature) next).getId(), str)) {
                break;
            }
        }
        return (MapFeature) next;
    }

    /* renamed from: e */
    public final MapStates.CameraState m269846e(DynamicMapData dynamicMapData, boolean z14) {
        EgdsBasicMap.CenteredBoundsOptions centeredBoundsOptions;
        on0 initialViewport = dynamicMapData.getInitialViewport();
        int i14 = initialViewport == null ? -1 : a.f354369a[initialViewport.ordinal()];
        if (i14 == 1) {
            EgdsBasicMap.Bounds bounds = dynamicMapData.getBounds();
            if (bounds == null) {
                return null;
            }
            C85926i0 c85926i0 = f354368a;
            return new MapStates.CameraState.CameraBounds(new Bounds(c85926i0.m269848g(bounds.getSouthwest().getCoordinates()), c85926i0.m269848g(bounds.getNortheast().getCoordinates())), Boolean.valueOf(z14), null, null, 12, null);
        }
        if (i14 != 2) {
            if (i14 == 3) {
                return new MapStates.CameraState.VisibleMapIdentifiables(false, false, false, false, false, false, null, null, null, 511, null);
            }
            if (i14 == 4 && (centeredBoundsOptions = dynamicMapData.getCenteredBoundsOptions()) != null) {
                return new MapStates.CameraState.CameraBounds(C37911b.m113592a(centeredBoundsOptions.getCenteredOn().getCoordinates(), centeredBoundsOptions.m120778b()), Boolean.valueOf(z14), null, null, 12, null);
            }
            return null;
        }
        EgdsBasicMap.Center center = dynamicMapData.getCenter();
        if (center == null) {
            return null;
        }
        return new MapStates.CameraState.CenterAndZoomLatLng(new EGLatLng(center.getCoordinates().getLatitude(), center.getCoordinates().getLongitude()), Boolean.valueOf(z14), null, null, null, dynamicMapData.getZoom() != null ? Float.valueOf(r0.intValue()) : null, 28, null);
    }

    @NotNull
    /* renamed from: f */
    public final DynamicMapData m269847f(@NotNull EgdsBasicMap egdsBasicMap) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(egdsBasicMap, "<this>");
        EgdsBasicMap.Bounds bounds = egdsBasicMap.getBounds();
        EgdsBasicMap.Center center = egdsBasicMap.getCenter();
        Integer zoom = egdsBasicMap.getZoom();
        EgdsBasicMap.Config config = egdsBasicMap.getConfig();
        String label = egdsBasicMap.getLabel();
        DynamicMapMarkers dynamicMapMarkers = new DynamicMapMarkers(egdsBasicMap.m120770i());
        on0 initialViewport = egdsBasicMap.getInitialViewport();
        EgdsBasicMap.CenteredBoundsOptions centeredBoundsOptions = egdsBasicMap.getCenteredBoundsOptions();
        List<EgdsBasicMap.TnlField> listM120771j = egdsBasicMap.m120771j();
        if (listM120771j != null) {
            List<EgdsBasicMap.TnlField> list = listM120771j;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (EgdsBasicMap.TnlField tnlField : list) {
                listM123527n.add(TuplesKt.m122991a(tnlField.getKey(), tnlField.getValue()));
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new DynamicMapData(bounds, center, centeredBoundsOptions, initialViewport, zoom, dynamicMapMarkers, config, label, false, listM123527n, 256, null);
    }

    /* renamed from: g */
    public final EGLatLng m269848g(Coordinates coordinates) {
        return new EGLatLng(coordinates.getLatitude(), coordinates.getLongitude());
    }

    /* renamed from: h */
    public final EGMapConfiguration m269849h(EgdsDynamicMapConfig egdsDynamicMapConfig, EGMapConfiguration eGMapConfiguration) {
        MapProviderConfig mapProviderConfigM269853l = m269853l(egdsDynamicMapConfig.getEgdsMapProvider());
        String mapId = egdsDynamicMapConfig.getMapId();
        if (mapId == null) {
            mapId = mapProviderConfigM269853l == MapProviderConfig.GOOGLE ? eGMapConfiguration.getStyleConfiguration().getGoogleMapStyleId() : eGMapConfiguration.getStyleConfiguration().getMapboxStyleId();
        }
        String darkThemeMapId = egdsDynamicMapConfig.getDarkThemeMapId();
        if (darkThemeMapId == null) {
            darkThemeMapId = mapProviderConfigM269853l == MapProviderConfig.GOOGLE ? eGMapConfiguration.getStyleConfiguration().getGoogleMapDarkStyleId() : eGMapConfiguration.getStyleConfiguration().getMapboxDarkStyleId();
        }
        EGMapStyleConfiguration styleConfiguration = eGMapConfiguration.getStyleConfiguration();
        MapProviderConfig mapProviderConfig = MapProviderConfig.GOOGLE;
        String googleMapStyleId = mapProviderConfigM269853l == mapProviderConfig ? mapId : eGMapConfiguration.getStyleConfiguration().getGoogleMapStyleId();
        String googleMapDarkStyleId = mapProviderConfigM269853l == mapProviderConfig ? darkThemeMapId : eGMapConfiguration.getStyleConfiguration().getGoogleMapDarkStyleId();
        MapProviderConfig mapProviderConfig2 = MapProviderConfig.MAPBOX;
        if (mapProviderConfigM269853l != mapProviderConfig2) {
            mapId = eGMapConfiguration.getStyleConfiguration().getMapboxStyleId();
        }
        String str = mapId;
        if (mapProviderConfigM269853l != mapProviderConfig2) {
            darkThemeMapId = eGMapConfiguration.getStyleConfiguration().getMapboxDarkStyleId();
        }
        return eGMapConfiguration.copy(((-269189137) & 1) != 0 ? eGMapConfiguration.defaultZoomLevel : 0.0f, ((-269189137) & 2) != 0 ? eGMapConfiguration._mapProvider : mapProviderConfigM269853l, ((-269189137) & 4) != 0 ? eGMapConfiguration.defaultPushDataAction : null, ((-269189137) & 8) != 0 ? eGMapConfiguration.centerCamera : false, ((-269189137) & 16) != 0 ? eGMapConfiguration.animateCameraMoves : false, ((-269189137) & 32) != 0 ? eGMapConfiguration.cameraAnimationDuration : 0, ((-269189137) & 64) != 0 ? eGMapConfiguration.cameraPadding : 0, ((-269189137) & 128) != 0 ? eGMapConfiguration._mapPaddingLeft : 0, ((-269189137) & 256) != 0 ? eGMapConfiguration._mapPaddingTop : 0, ((-269189137) & 512) != 0 ? eGMapConfiguration._mapPaddingRight : 0, ((-269189137) & 1024) != 0 ? eGMapConfiguration._mapPaddingBottom : 0, ((-269189137) & 2048) != 0 ? eGMapConfiguration._minZoomLevel : 0.0f, ((-269189137) & 4096) != 0 ? eGMapConfiguration._maxZoomLevel : 0.0f, ((-269189137) & Segment.SIZE) != 0 ? eGMapConfiguration.navigationWalkingLimit : 0, ((-269189137) & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? eGMapConfiguration._externalConfigEndpoint : null, ((-269189137) & 32768) != 0 ? eGMapConfiguration.markerFactory : null, ((-269189137) & 65536) != 0 ? eGMapConfiguration.actionOnMapClick : null, ((-269189137) & 131072) != 0 ? eGMapConfiguration.popupFactory : null, ((-269189137) & 262144) != 0 ? eGMapConfiguration.pointOfInterestClickedListener : null, ((-269189137) & 524288) != 0 ? eGMapConfiguration.mapFeatureClickedListener : null, ((-269189137) & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? eGMapConfiguration.polygonClickedListener : null, ((-269189137) & 2097152) != 0 ? eGMapConfiguration.mapClickListener : null, ((-269189137) & 4194304) != 0 ? eGMapConfiguration.routeClickedListener : null, ((-269189137) & 8388608) != 0 ? eGMapConfiguration.clusterClickedListener : null, ((-269189137) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? eGMapConfiguration.popupClickedListener : null, ((-269189137) & 33554432) != 0 ? eGMapConfiguration.cameraMoveStartedListener : null, ((-269189137) & 67108864) != 0 ? eGMapConfiguration.cameraMoveListener : null, ((-269189137) & 134217728) != 0 ? eGMapConfiguration.cameraMoveEndedListener : null, ((-269189137) & 268435456) != 0 ? eGMapConfiguration.zoomChangeListener : null, ((-269189137) & 536870912) != 0 ? eGMapConfiguration.tiltChangeListener : null, ((-269189137) & 1073741824) != 0 ? eGMapConfiguration.bearingChangeListener : null, ((-269189137) & Integer.MIN_VALUE) != 0 ? eGMapConfiguration.centerChangeListener : null, (407 & 1) != 0 ? eGMapConfiguration.mapLifecycleEventListener : null, (407 & 2) != 0 ? eGMapConfiguration.externalActionProvider : null, (407 & 4) != 0 ? eGMapConfiguration.mapLogger : null, (407 & 8) != 0 ? eGMapConfiguration._placeFeatureConfiguration : null, (407 & 16) != 0 ? eGMapConfiguration._propertyFeatureConfiguration : null, (407 & 32) != 0 ? eGMapConfiguration._gesturesConfiguration : null, (407 & 64) != 0 ? eGMapConfiguration._styleConfiguration : EGMapStyleConfiguration.copy$default(styleConfiguration, false, false, false, false, false, googleMapStyleId, str, googleMapDarkStyleId, darkThemeMapId, null, 543, null), (407 & 128) != 0 ? eGMapConfiguration._routesConfiguration : null, (407 & 256) != 0 ? eGMapConfiguration._tileServerConfiguration : null);
    }

    /* renamed from: i */
    public final MapFeature m269850i(EgdsMapFeature egdsMapFeature) {
        MapFeature.Type typeM269852k;
        MapIdentifiable.Status statusM269851j;
        String id4 = egdsMapFeature.getId();
        if (id4 == null) {
            id4 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(id4, "toString(...)");
        }
        String str = id4;
        nn0 type = egdsMapFeature.getType();
        if (type == null || (typeM269852k = m269852k(type)) == null) {
            typeM269852k = MapFeature.Type.PLACE;
        }
        MapFeature.Type type2 = typeM269852k;
        EGLatLng eGLatLngM269848g = m269848g(egdsMapFeature.getMarkerPosition().getCoordinates());
        String strValueOf = String.valueOf(egdsMapFeature.getText());
        String strValueOf2 = String.valueOf(egdsMapFeature.getName());
        qn0 markerStatus = egdsMapFeature.getMarkerStatus();
        if (markerStatus == null || (statusM269851j = m269851j(markerStatus)) == null) {
            statusM269851j = MapIdentifiable.Status.Unknown.INSTANCE;
        }
        return new MapFeature(str, eGLatLngM269848g, null, statusM269851j, CollectionsKt.m123362v1(egdsMapFeature.m120575j()), type2, strValueOf, strValueOf2, null, false, 772, null);
    }

    /* renamed from: j */
    public final MapIdentifiable.Status m269851j(qn0 qn0Var) {
        int i14 = a.f354371c[qn0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? MapIdentifiable.Status.Unknown.INSTANCE : MapIdentifiable.Status.Unavailable.INSTANCE : MapIdentifiable.Status.Filtered.INSTANCE : MapIdentifiable.Status.Available.INSTANCE;
    }

    /* renamed from: k */
    public final MapFeature.Type m269852k(nn0 nn0Var) {
        return a.f354370b[nn0Var.ordinal()] == 1 ? MapFeature.Type.PLACE : MapFeature.Type.PROPERTY;
    }

    /* renamed from: l */
    public final MapProviderConfig m269853l(sn0 sn0Var) {
        return a.f354372d[sn0Var.ordinal()] == 1 ? MapProviderConfig.GOOGLE : MapProviderConfig.MAPBOX;
    }
}
