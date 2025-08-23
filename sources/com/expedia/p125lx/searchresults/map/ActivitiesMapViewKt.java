package com.expedia.p125lx.searchresults.map;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGClusterClickedListener;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapCenterChangeListener;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.EGMapZoomChangeListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.clustering.ActionOnClusterClick;
import com.expedia.android.maps.clustering.ClusterAlgorithm;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.PermissionsUtils;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import ir1.EnumC35430a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ke.EgdsBasicMap;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.on0;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p813zj.Coordinates;
import yq1.C85920f0;
import yq1.DynamicMapData;
import yq1.DynamicMapMarkers;

/* compiled from: ActivitiesMapView.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\n\u001ay\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0004\u0012\u00020\u001e0\u001bH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a)\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0$2\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010)\u001a\u0004\u0018\u00010%2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!¢\u0006\u0004\b)\u0010*\u001a/\u00100\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u00020+H\u0002¢\u0006\u0004\b0\u00101\u001a+\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!*\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\u0006\u00102\u001a\u00020+H\u0002¢\u0006\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lcom/expedia/lx/searchresults/map/ActivityMapData;", "activityMapData", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lkotlin/Function0;", "", "zoomChangeListener", "Lkotlin/Function1;", "Lcom/expedia/android/maps/api/EGLatLng;", "centerChangeListener", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeatureClickListener", "clusterClickListener", "mapClickListener", "ActivitiesMapView", "(Lcom/expedia/lx/searchresults/map/ActivityMapData;Landroid/content/Context;Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lyq1/a;", "getEGBasicMapData", "(Lcom/expedia/lx/searchresults/map/ActivityMapData;)Lyq1/a;", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "getEGMapConfiguration", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "getFeatureConfiguration", "()Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "", "", "", "Lcom/expedia/android/maps/api/configuration/EGMapClusteringConfiguration;", "getEGMapClusteringConfiguration", "()Ljava/util/Map;", "", "Lcom/expedia/lx/searchresults/map/ActivityItem;", "activities", "Lkotlin/Pair;", "Lzj/n;", "getSouthWestAndNorthEast", "(Ljava/util/List;)Lkotlin/Pair;", "activityItems", "getCenterCoordinate", "(Ljava/util/List;)Lzj/n;", "", "lat1", "lon1", "lat2", "lon2", "haversineDistance", "(DDDD)D", "maxDistanceKm", "filterCoordinates", "(Ljava/util/List;D)Ljava/util/List;", "lx_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ActivitiesMapViewKt {
    public static final void ActivitiesMapView(@NotNull final ActivityMapData activityMapData, @NotNull final Context context, @NotNull final EGMapMemoryLogger egMapMemoryLogger, @NotNull final Function0<Unit> zoomChangeListener, @NotNull final Function1<? super EGLatLng, Unit> centerChangeListener, @NotNull final Function1<? super MapFeature, Unit> mapFeatureClickListener, @NotNull final Function0<Unit> clusterClickListener, @NotNull final Function0<Unit> mapClickListener, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(activityMapData, "activityMapData");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(egMapMemoryLogger, "egMapMemoryLogger");
        Intrinsics.checkNotNullParameter(zoomChangeListener, "zoomChangeListener");
        Intrinsics.checkNotNullParameter(centerChangeListener, "centerChangeListener");
        Intrinsics.checkNotNullParameter(mapFeatureClickListener, "mapFeatureClickListener");
        Intrinsics.checkNotNullParameter(clusterClickListener, "clusterClickListener");
        Intrinsics.checkNotNullParameter(mapClickListener, "mapClickListener");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(956939902);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(activityMapData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(egMapMemoryLogger) : interfaceC3048aMo12172C.mo12203Q(egMapMemoryLogger) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(zoomChangeListener) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(centerChangeListener) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(mapFeatureClickListener) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clusterClickListener) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(mapClickListener) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(956939902, i15, -1, "com.expedia.lx.searchresults.map.ActivitiesMapView (ActivitiesMapView.kt:52)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "ActivitiesMapViewContainer");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC2006f1 interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48509y5(interfaceC3048aMo12172C, C18518c.f60318b));
            DynamicMapData eGBasicMapData = getEGBasicMapData(activityMapData);
            EGMapConfiguration eGMapConfiguration = getEGMapConfiguration(context, egMapMemoryLogger);
            interfaceC3048aMo12172C.mo12271u(-1294896706);
            boolean z14 = (i15 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new EGMapZoomChangeListener() { // from class: com.expedia.lx.searchresults.map.a
                    @Override // com.expedia.android.maps.api.EGMapZoomChangeListener
                    public final void onZoomChanged(float f14) {
                        zoomChangeListener.invoke();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            EGMapZoomChangeListener eGMapZoomChangeListener = (EGMapZoomChangeListener) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1294894605);
            boolean z15 = (57344 & i15) == 16384;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new EGMapCenterChangeListener() { // from class: com.expedia.lx.searchresults.map.b
                    @Override // com.expedia.android.maps.api.EGMapCenterChangeListener
                    public final void onCenterChanged(EGLatLng eGLatLng, Bounds bounds) {
                        ActivitiesMapViewKt.ActivitiesMapView$lambda$10$lambda$3$lambda$2(centerChangeListener, eGLatLng, bounds);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            EGMapCenterChangeListener eGMapCenterChangeListener = (EGMapCenterChangeListener) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1294891707);
            boolean z16 = (458752 & i15) == 131072;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new EGMapFeatureClickedListener() { // from class: com.expedia.lx.searchresults.map.c
                    @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
                    public final void onMapFeatureClick(MapFeature mapFeature) {
                        ActivitiesMapViewKt.ActivitiesMapView$lambda$10$lambda$5$lambda$4(mapFeatureClickListener, mapFeature);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            EGMapFeatureClickedListener eGMapFeatureClickedListener = (EGMapFeatureClickedListener) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1294889344);
            boolean z17 = (3670016 & i15) == 1048576;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new EGClusterClickedListener() { // from class: com.expedia.lx.searchresults.map.d
                    @Override // com.expedia.android.maps.api.EGClusterClickedListener
                    public final void onClusterClick(EGMapCluster eGMapCluster) {
                        ActivitiesMapViewKt.ActivitiesMapView$lambda$10$lambda$7$lambda$6(clusterClickListener, eGMapCluster);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            EGClusterClickedListener eGClusterClickedListener = (EGClusterClickedListener) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1294887332);
            boolean z18 = (i15 & 29360128) == 8388608;
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z18 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new EGMapClickedListener() { // from class: com.expedia.lx.searchresults.map.e
                    @Override // com.expedia.android.maps.api.EGMapClickedListener
                    public final void onMapClick(EGLatLng eGLatLng) {
                        ActivitiesMapViewKt.ActivitiesMapView$lambda$10$lambda$9$lambda$8(mapClickListener, eGLatLng);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C85920f0.m269832x(eGBasicMapData, null, eGMapConfiguration.copy(((-269189137) & 1) != 0 ? eGMapConfiguration.defaultZoomLevel : 0.0f, ((-269189137) & 2) != 0 ? eGMapConfiguration._mapProvider : null, ((-269189137) & 4) != 0 ? eGMapConfiguration.defaultPushDataAction : null, ((-269189137) & 8) != 0 ? eGMapConfiguration.centerCamera : false, ((-269189137) & 16) != 0 ? eGMapConfiguration.animateCameraMoves : false, ((-269189137) & 32) != 0 ? eGMapConfiguration.cameraAnimationDuration : 0, ((-269189137) & 64) != 0 ? eGMapConfiguration.cameraPadding : 0, ((-269189137) & 128) != 0 ? eGMapConfiguration._mapPaddingLeft : 0, ((-269189137) & 256) != 0 ? eGMapConfiguration._mapPaddingTop : 0, ((-269189137) & 512) != 0 ? eGMapConfiguration._mapPaddingRight : 0, ((-269189137) & 1024) != 0 ? eGMapConfiguration._mapPaddingBottom : 0, ((-269189137) & 2048) != 0 ? eGMapConfiguration._minZoomLevel : 0.0f, ((-269189137) & 4096) != 0 ? eGMapConfiguration._maxZoomLevel : 0.0f, ((-269189137) & Segment.SIZE) != 0 ? eGMapConfiguration.navigationWalkingLimit : 0, ((-269189137) & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? eGMapConfiguration._externalConfigEndpoint : null, ((-269189137) & 32768) != 0 ? eGMapConfiguration.markerFactory : null, ((-269189137) & 65536) != 0 ? eGMapConfiguration.actionOnMapClick : null, ((-269189137) & 131072) != 0 ? eGMapConfiguration.popupFactory : null, ((-269189137) & 262144) != 0 ? eGMapConfiguration.pointOfInterestClickedListener : null, ((-269189137) & 524288) != 0 ? eGMapConfiguration.mapFeatureClickedListener : eGMapFeatureClickedListener, ((-269189137) & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? eGMapConfiguration.polygonClickedListener : null, ((-269189137) & 2097152) != 0 ? eGMapConfiguration.mapClickListener : (EGMapClickedListener) objMo12199O5, ((-269189137) & 4194304) != 0 ? eGMapConfiguration.routeClickedListener : null, ((-269189137) & 8388608) != 0 ? eGMapConfiguration.clusterClickedListener : eGClusterClickedListener, ((-269189137) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? eGMapConfiguration.popupClickedListener : null, ((-269189137) & 33554432) != 0 ? eGMapConfiguration.cameraMoveStartedListener : null, ((-269189137) & 67108864) != 0 ? eGMapConfiguration.cameraMoveListener : null, ((-269189137) & 134217728) != 0 ? eGMapConfiguration.cameraMoveEndedListener : null, ((-269189137) & 268435456) != 0 ? eGMapConfiguration.zoomChangeListener : eGMapZoomChangeListener, ((-269189137) & 536870912) != 0 ? eGMapConfiguration.tiltChangeListener : null, ((-269189137) & 1073741824) != 0 ? eGMapConfiguration.bearingChangeListener : null, ((-269189137) & Integer.MIN_VALUE) != 0 ? eGMapConfiguration.centerChangeListener : eGMapCenterChangeListener, (407 & 1) != 0 ? eGMapConfiguration.mapLifecycleEventListener : null, (407 & 2) != 0 ? eGMapConfiguration.externalActionProvider : null, (407 & 4) != 0 ? eGMapConfiguration.mapLogger : null, (407 & 8) != 0 ? eGMapConfiguration._placeFeatureConfiguration : null, (407 & 16) != 0 ? eGMapConfiguration._propertyFeatureConfiguration : null, (407 & 32) != 0 ? eGMapConfiguration._gesturesConfiguration : null, (407 & 64) != 0 ? eGMapConfiguration._styleConfiguration : null, (407 & 128) != 0 ? eGMapConfiguration._routesConfiguration : null, (407 & 256) != 0 ? eGMapConfiguration._tileServerConfiguration : null), null, true, false, null, null, interfaceC2006f1M7338a, false, null, null, null, null, null, interfaceC3048a2, 24576, 0, 32490);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.lx.searchresults.map.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ActivitiesMapViewKt.ActivitiesMapView$lambda$11(activityMapData, context, egMapMemoryLogger, zoomChangeListener, centerChangeListener, mapFeatureClickListener, clusterClickListener, mapClickListener, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ActivitiesMapView$lambda$10$lambda$3$lambda$2(Function1 function1, EGLatLng latLng, Bounds bounds) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        Intrinsics.checkNotNullParameter(bounds, "<unused var>");
        function1.invoke(latLng);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ActivitiesMapView$lambda$10$lambda$5$lambda$4(Function1 function1, MapFeature it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ActivitiesMapView$lambda$10$lambda$7$lambda$6(Function0 function0, EGMapCluster it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ActivitiesMapView$lambda$10$lambda$9$lambda$8(Function0 function0, EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivitiesMapView$lambda$11(ActivityMapData activityMapData, Context context, EGMapMemoryLogger eGMapMemoryLogger, Function0 function0, Function1 function1, Function1 function12, Function0 function02, Function0 function03, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ActivitiesMapView(activityMapData, context, eGMapMemoryLogger, function0, function1, function12, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final List<ActivityItem> filterCoordinates(List<ActivityItem> list, double d14) {
        Double dValueOf;
        Coordinates coordinates;
        Coordinates coordinates2;
        Coordinates coordinates3;
        Coordinates coordinates4;
        Coordinates coordinates5;
        Coordinates coordinates6;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ActivityItem activityItem = (ActivityItem) obj;
            ActivityItem activityItem2 = (ActivityItem) CollectionsKt.firstOrNull(list);
            double dDoubleValue = MapConstants.DEFAULT_COORDINATE;
            double latitude = (activityItem2 == null || (coordinates6 = activityItem2.getCoordinates()) == null) ? 0.0d : coordinates6.getLatitude();
            ActivityItem activityItem3 = (ActivityItem) CollectionsKt.firstOrNull(list);
            double longitude = (activityItem3 == null || (coordinates5 = activityItem3.getCoordinates()) == null) ? 0.0d : coordinates5.getLongitude();
            double latitude2 = (activityItem == null || (coordinates4 = activityItem.getCoordinates()) == null) ? 0.0d : coordinates4.getLatitude();
            double longitude2 = (activityItem == null || (coordinates3 = activityItem.getCoordinates()) == null) ? 0.0d : coordinates3.getLongitude();
            Double dValueOf2 = null;
            if (list.size() <= 1) {
                dValueOf = Double.valueOf(latitude);
            } else {
                ActivityItem activityItem4 = list.get(1);
                if (activityItem4 == null || (coordinates2 = activityItem4.getCoordinates()) == null) {
                    dValueOf = null;
                } else {
                    latitude = coordinates2.getLatitude();
                    dValueOf = Double.valueOf(latitude);
                }
            }
            if (list.size() > 1) {
                ActivityItem activityItem5 = list.get(1);
                if (activityItem5 != null && (coordinates = activityItem5.getCoordinates()) != null) {
                    dValueOf2 = Double.valueOf(coordinates.getLongitude());
                }
            } else {
                dValueOf2 = Double.valueOf(longitude);
            }
            double dDoubleValue2 = dValueOf != null ? dValueOf.doubleValue() : 0.0d;
            if (dValueOf2 != null) {
                dDoubleValue = dValueOf2.doubleValue();
            }
            if (haversineDistance(dDoubleValue2, dDoubleValue, latitude2, longitude2) <= d14) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final Coordinates getCenterCoordinate(@NotNull List<ActivityItem> activityItems) {
        Coordinates coordinates;
        Coordinates coordinates2;
        Intrinsics.checkNotNullParameter(activityItems, "activityItems");
        if (activityItems.isEmpty()) {
            return null;
        }
        LatLngBounds.Builder builder = LatLngBounds.builder();
        for (ActivityItem activityItem : activityItems) {
            double longitude = MapConstants.DEFAULT_COORDINATE;
            double latitude = (activityItem == null || (coordinates2 = activityItem.getCoordinates()) == null) ? 0.0d : coordinates2.getLatitude();
            if (activityItem != null && (coordinates = activityItem.getCoordinates()) != null) {
                longitude = coordinates.getLongitude();
            }
            builder = builder.include(new LatLng(latitude, longitude));
        }
        LatLngBounds latLngBoundsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(latLngBoundsBuild, "build(...)");
        return new Coordinates(latLngBoundsBuild.getCenter().latitude, latLngBoundsBuild.getCenter().longitude);
    }

    @NotNull
    public static final DynamicMapData getEGBasicMapData(@NotNull ActivityMapData activityMapData) {
        Coordinates coordinates;
        Coordinates coordinates2;
        Intrinsics.checkNotNullParameter(activityMapData, "activityMapData");
        List<ActivityItem> activity = activityMapData.getActivity();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = activity.iterator();
        while (true) {
            Double dValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ActivityItem activityItem = (ActivityItem) next;
            if (((activityItem == null || (coordinates2 = activityItem.getCoordinates()) == null) ? null : Double.valueOf(coordinates2.getLatitude())) == null) {
                if (activityItem != null && (coordinates = activityItem.getCoordinates()) != null) {
                    dValueOf = Double.valueOf(coordinates.getLongitude());
                }
                if (dValueOf != null) {
                }
            }
            arrayList.add(next);
        }
        List<ActivityItem> listFilterCoordinates = filterCoordinates(arrayList, 1000.0d);
        Pair<Coordinates, Coordinates> southWestAndNorthEast = getSouthWestAndNorthEast(listFilterCoordinates);
        Coordinates coordinatesM122967a = southWestAndNorthEast.m122967a();
        Coordinates coordinatesM122968b = southWestAndNorthEast.m122968b();
        on0 on0Var = on0.f197147g;
        EgdsBasicMap.Bounds bounds = new EgdsBasicMap.Bounds(new EgdsBasicMap.Northeast("Coordinates", coordinatesM122968b), new EgdsBasicMap.Southwest("Coordinates", coordinatesM122967a));
        Coordinates centerCoordinate = getCenterCoordinate(activityMapData.getActivity());
        if (centerCoordinate == null) {
            centerCoordinate = new Coordinates(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE);
        }
        return new DynamicMapData(bounds, new EgdsBasicMap.Center("Coordinates", centerCoordinate), null, on0Var, null, new DynamicMapMarkers(ActivityMapDataKt.toMarkerList(listFilterCoordinates)), new EgdsBasicMap.Config("", null, null), "", false, null, 788, null);
    }

    @NotNull
    public static final Map<Set<String>, EGMapClusteringConfiguration> getEGMapClusteringConfiguration() {
        return C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), new EGMapClusteringConfiguration(C41062e.m123518e(ActionOnClusterClick.ZOOM_TO_EXTENT), ClusterAlgorithm.NON_HIERARCHICAL_DISTANCE_BASED, 0.0f, 15.0f, 2, true, 0.0f, null, 75, null, 704, null)));
    }

    @NotNull
    public static final EGMapConfiguration getEGMapConfiguration(@NotNull Context context, @NotNull EGMapMemoryLogger egMapMemoryLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(egMapMemoryLogger, "egMapMemoryLogger");
        return new EGMapConfiguration(0.0f, null, null, true, true, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, 0, null, new ActivitiesListingMapMarkerFactory(context), C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, egMapMemoryLogger, null, getFeatureConfiguration(), new EGMapGesturesConfiguration(false, true, false, true), new EGMapStyleConfiguration(false, false, false, PermissionsUtils.INSTANCE.havePermissionToAccessLocation(context), false, null, null, null, null, null, 1014, null), null, null, -98329, 395, null);
    }

    @NotNull
    public static final EGMapFeatureConfiguration getFeatureConfiguration() {
        EnumC35430a enumC35430a = EnumC35430a.f135346g;
        return new EGMapFeatureConfiguration(C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), MapFeature.MarkerType.PRICE)), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41063f.m123530q(MapIdentifiable.ActionOnClick.SELECT, MapIdentifiable.ActionOnClick.CENTER_CAMERA))), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnSelect.HIGHLIGHT))), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT))), null, null, null, null, null, null, null, null, null, C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), 3)), null, getEGMapClusteringConfiguration(), null, 90096, null);
    }

    @NotNull
    public static final Pair<Coordinates, Coordinates> getSouthWestAndNorthEast(@NotNull List<ActivityItem> activities) {
        Coordinates coordinates;
        Coordinates coordinates2;
        Intrinsics.checkNotNullParameter(activities, "activities");
        if (activities.isEmpty()) {
            return new Pair<>(new Coordinates(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE), new Coordinates(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE));
        }
        LatLngBounds.Builder builder = LatLngBounds.builder();
        for (ActivityItem activityItem : activities) {
            builder = builder.include(new LatLng((activityItem == null || (coordinates2 = activityItem.getCoordinates()) == null) ? 0.0d : coordinates2.getLatitude(), (activityItem == null || (coordinates = activityItem.getCoordinates()) == null) ? 0.0d : coordinates.getLongitude()));
        }
        LatLngBounds latLngBoundsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(latLngBoundsBuild, "build(...)");
        LatLng latLng = latLngBoundsBuild.southwest;
        Coordinates coordinates3 = new Coordinates(latLng.latitude, latLng.longitude);
        LatLng latLng2 = latLngBoundsBuild.northeast;
        return new Pair<>(coordinates3, new Coordinates(latLng2.latitude, latLng2.longitude));
    }

    private static final double haversineDistance(double d14, double d15, double d16, double d17) {
        double radians = Math.toRadians(d16 - d14);
        double radians2 = Math.toRadians(d17 - d15);
        double d18 = 2;
        double dPow = Math.pow(Math.sin(radians / d18), d18) + (Math.cos(Math.toRadians(d14)) * Math.cos(Math.toRadians(d16)) * Math.pow(Math.sin(radians2 / d18), d18));
        return d18 * Math.atan2(Math.sqrt(dPow), Math.sqrt(1 - dPow)) * 6371.0d;
    }
}
