package com.expedia.android.maps.externalConfig;

import android.graphics.Color;
import au3.C5427b;
import com.expedia.android.egdirections.ModeOfTravel;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMapLogger;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.Route;
import com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.android.maps.api.configuration.EGMapRoutesConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.clustering.ActionOnClusterClick;
import com.expedia.android.maps.externalConfig.ConfigResolver;
import com.expedia.cars.utils.ReqResponseLog;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import sw3.AbstractC70099b;
import sw3.C70105e;
import sw3.C70127v;

/* compiled from: ConfigResolver.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJG\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\n2\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00160\n2\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0010\u0018\u00010\n\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(JY\u0010,\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0*\u0012\u0004\u0012\u00020+0\n2\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nH\u0002¢\u0006\u0004\b,\u0010-Jm\u00104\u001a\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0*2\b\u0010/\u001a\u0004\u0018\u00010)2\b\u00100\u001a\u0004\u0018\u00010)2\u001e\u00103\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0*\u0012\n\u0012\b\u0012\u0004\u0012\u000202010\n2\u001a\u0010\r\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0*\u0012\u0004\u0012\u00020\f\u0018\u00010\nH\u0002¢\u0006\u0004\b4\u00105J#\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002060\n2\u0006\u0010\u0007\u001a\u00020&H\u0002¢\u0006\u0004\b7\u00108JS\u0010;\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0*\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u00109*\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0*\u0012\u0004\u0012\u00028\u00000\n2\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nH\u0002¢\u0006\u0004\b;\u0010<J7\u0010=\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0*\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u00109*\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\nH\u0002¢\u0006\u0004\b=\u0010\u0018J\u001f\u0010A\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0019H\u0000¢\u0006\u0004\b?\u0010@R\u001a\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bC\u0010D\u0012\u0004\bE\u0010\u0003¨\u0006F"}, m122960d2 = {"Lcom/expedia/android/maps/externalConfig/ConfigResolver;", "", "<init>", "()V", "Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "referenceConfig", "Lcom/expedia/android/maps/externalConfig/FeatureConfig;", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/android/maps/externalConfig/ClusterActionConfig;", "clusterAction", "", "", "", "zIndex", "generateEGMapFeatureConfig", "(Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;Lcom/expedia/android/maps/externalConfig/FeatureConfig;Lcom/expedia/android/maps/externalConfig/ClusterActionConfig;Ljava/util/Map;)Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "Lcom/expedia/android/maps/externalConfig/ObfuscateMarkerBackgroundConfig;", "style", "type", "", "generateObfuscateMarkerColor", "(Ljava/util/Map;Ljava/lang/String;)Ljava/util/Map;", "Ll2/h;", "generateObfuscateMarkerBorderWidth", "(Ljava/util/Map;)Ljava/util/Map;", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "Lcom/expedia/android/maps/externalConfig/ConfigResponse;", "generateConfigFromResponse", "(Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Lcom/expedia/android/maps/externalConfig/ConfigResponse;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "Lcom/expedia/android/maps/api/configuration/EGMapGesturesConfiguration;", "Lcom/expedia/android/maps/externalConfig/GestureConfig;", "generateEGMapGestureConfig", "(Lcom/expedia/android/maps/api/configuration/EGMapGesturesConfiguration;Lcom/expedia/android/maps/externalConfig/GestureConfig;)Lcom/expedia/android/maps/api/configuration/EGMapGesturesConfiguration;", "Lcom/expedia/android/maps/api/configuration/EGMapStyleConfiguration;", "Lcom/expedia/android/maps/externalConfig/StyleConfig;", "generateEGMapStyleConfig", "(Lcom/expedia/android/maps/api/configuration/EGMapStyleConfiguration;Lcom/expedia/android/maps/externalConfig/StyleConfig;)Lcom/expedia/android/maps/api/configuration/EGMapStyleConfiguration;", "Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration;", "Lcom/expedia/android/maps/externalConfig/RoutesConfig;", "generateEGMapRoutesConfig", "(Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration;Lcom/expedia/android/maps/externalConfig/RoutesConfig;)Lcom/expedia/android/maps/api/configuration/EGMapRoutesConfiguration;", "Lcom/expedia/android/maps/externalConfig/ClusterFeatureConfig;", "", "Lcom/expedia/android/maps/api/configuration/EGMapClusteringConfiguration;", "generateMapClusterConfig", "(Ljava/util/Map;Lcom/expedia/android/maps/externalConfig/ClusterActionConfig;Ljava/util/Map;)Ljava/util/Map;", "clusterName", "fallbackConfig", "defaultResponse", "", "Lcom/expedia/android/maps/clustering/ActionOnClusterClick;", "actionConfig", "generateEGMapClusteringConfiguration", "(Ljava/util/Set;Lcom/expedia/android/maps/externalConfig/ClusterFeatureConfig;Lcom/expedia/android/maps/externalConfig/ClusterFeatureConfig;Ljava/util/Map;Ljava/util/Map;)Lcom/expedia/android/maps/api/configuration/EGMapClusteringConfiguration;", "Lcom/expedia/android/maps/externalConfig/RoutesFeatureConfig;", "generateRouteMap", "(Lcom/expedia/android/maps/externalConfig/RoutesConfig;)Ljava/util/Map;", "T", "override", "combineMaps", "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "toQualifierMap", "configContent", "resolveConfiguration$com_expedia_android_maps", "(Ljava/lang/String;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "resolveConfiguration", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lsw3/b;", "getJson$annotations", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ConfigResolver {

    @NotNull
    public static final ConfigResolver INSTANCE = new ConfigResolver();

    @NotNull
    private static final AbstractC70099b json = C70127v.m218836b(null, new Function1() { // from class: p53.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ConfigResolver.json$lambda$0((C70105e) obj);
        }
    }, 1, null);
    public static final int $stable = 8;

    private ConfigResolver() {
    }

    private final <T> Map<Set<String>, T> combineMaps(Map<Set<String>, ? extends T> map, Map<String, ? extends T> map2) {
        Map<Set<String>, T> mapM123590j;
        if (map2 == null || (mapM123590j = toQualifierMap(map2)) == null) {
            mapM123590j = C41077t.m123590j();
        }
        Set setM123637m = C41082y.m123637m(map.keySet(), mapM123590j.keySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(setM123637m, 10)), 16));
        for (T t14 : setM123637m) {
            Set set = (Set) t14;
            T t15 = mapM123590j.get(set);
            if (t15 == null) {
                t15 = map.get(set);
            }
            Intrinsics.m123812g(t15);
            linkedHashMap.put(t14, t15);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.expedia.android.maps.api.configuration.EGMapConfiguration generateConfigFromResponse(com.expedia.android.maps.api.configuration.EGMapConfiguration r47, com.expedia.android.maps.externalConfig.ConfigResponse r48) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.maps.externalConfig.ConfigResolver.generateConfigFromResponse(com.expedia.android.maps.api.configuration.EGMapConfiguration, com.expedia.android.maps.externalConfig.ConfigResponse):com.expedia.android.maps.api.configuration.EGMapConfiguration");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[PHI: r3
  0x002b: PHI (r3v24 java.lang.Integer) = (r3v4 java.lang.Integer), (r3v26 java.lang.Integer) binds: [B:16:0x0039, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0046 A[PHI: r3
  0x0046: PHI (r3v21 java.lang.Integer) = (r3v9 java.lang.Integer), (r3v23 java.lang.Integer) binds: [B:27:0x0054, B:21:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c A[PHI: r4
  0x007c: PHI (r4v12 java.lang.Float) = (r4v1 java.lang.Float), (r4v14 java.lang.Float) binds: [B:46:0x008a, B:41:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096 A[PHI: r4
  0x0096: PHI (r4v9 java.lang.Float) = (r4v4 java.lang.Float), (r4v11 java.lang.Float) binds: [B:57:0x00a4, B:51:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4 A[PHI: r0
  0x00b4: PHI (r0v10 java.lang.Float) = (r0v2 java.lang.Float), (r0v12 java.lang.Float) binds: [B:68:0x00c8, B:62:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration generateEGMapClusteringConfiguration(java.util.Set<java.lang.String> r18, com.expedia.android.maps.externalConfig.ClusterFeatureConfig r19, com.expedia.android.maps.externalConfig.ClusterFeatureConfig r20, java.util.Map<java.util.Set<java.lang.String>, ? extends java.util.List<? extends com.expedia.android.maps.clustering.ActionOnClusterClick>> r21, java.util.Map<java.util.Set<java.lang.String>, java.lang.Float> r22) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.maps.externalConfig.ConfigResolver.generateEGMapClusteringConfiguration(java.util.Set, com.expedia.android.maps.externalConfig.ClusterFeatureConfig, com.expedia.android.maps.externalConfig.ClusterFeatureConfig, java.util.Map, java.util.Map):com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration");
    }

    private final EGMapFeatureConfiguration generateEGMapFeatureConfig(EGMapFeatureConfiguration referenceConfig, FeatureConfig response, ClusterActionConfig clusterAction, Map<String, Float> zIndex) {
        Map mapCombineMaps = combineMaps(referenceConfig.getShow(), response.getShow());
        Map mapCombineMaps2 = combineMaps(referenceConfig.getMarkerType(), response.getMarkerType());
        Map mapCombineMaps3 = combineMaps(referenceConfig.getZIndex(), response.getZIndex());
        Map<Set<String>, Double> obfuscateMarkerRadius = referenceConfig.getObfuscateMarkerRadius();
        ObfuscateMarkerConfig obfuscateMarkers = response.getObfuscateMarkers();
        Map mapCombineMaps4 = combineMaps(obfuscateMarkerRadius, obfuscateMarkers != null ? obfuscateMarkers.getRadiusInM() : null);
        Map mapCombineMaps5 = combineMaps(referenceConfig.getActionOnClick(), response.getActionOnClick());
        Map mapCombineMaps6 = combineMaps(referenceConfig.getActionOnFeatureSelect(), response.getActionOnFeatureSelect());
        Map mapCombineMaps7 = combineMaps(referenceConfig.getActionOnFeatureDeselect(), response.getActionOnFeatureDeselect());
        Map mapCombineMaps8 = combineMaps(referenceConfig.getThreshold(), response.getThreshold());
        Map mapCombineMaps9 = combineMaps(referenceConfig.getMaxZoomForCount(), response.getMaxZoomForCount());
        Map mapCombineMaps10 = combineMaps(referenceConfig.getMinZoomForDisplay(), response.getMinZoomForDisplay());
        Map<Set<String>, MapIdentifiable.PopupPosition> popupPosition = referenceConfig.getPopupPosition();
        PopupConfig popup = response.getPopup();
        Map mapCombineMaps11 = combineMaps(popupPosition, popup != null ? popup.getPosition() : null);
        Map<Set<String>, EGMapClusteringConfiguration> mapGenerateMapClusterConfig = generateMapClusterConfig(response.getClustering(), clusterAction, zIndex);
        Map<Set<String>, Integer> obfuscateMarkerColor = referenceConfig.getObfuscateMarkerColor();
        ObfuscateMarkerConfig obfuscateMarkers2 = response.getObfuscateMarkers();
        Map mapCombineMaps12 = combineMaps(obfuscateMarkerColor, generateObfuscateMarkerColor(obfuscateMarkers2 != null ? obfuscateMarkers2.getStyle() : null, "fill"));
        Map<Set<String>, Integer> obfuscateMarkerBorderColor = referenceConfig.getObfuscateMarkerBorderColor();
        ObfuscateMarkerConfig obfuscateMarkers3 = response.getObfuscateMarkers();
        Map mapCombineMaps13 = combineMaps(obfuscateMarkerBorderColor, generateObfuscateMarkerColor(obfuscateMarkers3 != null ? obfuscateMarkers3.getStyle() : null, "line"));
        Map<Set<String>, C42759h> obfuscateMarkerBorderWidth = referenceConfig.getObfuscateMarkerBorderWidth();
        ObfuscateMarkerConfig obfuscateMarkers4 = response.getObfuscateMarkers();
        return EGMapFeatureConfiguration.copy$default(referenceConfig, mapCombineMaps2, mapCombineMaps5, mapCombineMaps6, mapCombineMaps7, mapCombineMaps, mapCombineMaps3, null, mapCombineMaps12, mapCombineMaps13, combineMaps(obfuscateMarkerBorderWidth, generateObfuscateMarkerBorderWidth(obfuscateMarkers4 != null ? obfuscateMarkers4.getStyle() : null)), mapCombineMaps4, mapCombineMaps8, mapCombineMaps9, mapCombineMaps10, mapCombineMaps11, mapGenerateMapClusterConfig, null, 65600, null);
    }

    private final EGMapGesturesConfiguration generateEGMapGestureConfig(EGMapGesturesConfiguration referenceConfig, GestureConfig response) {
        Boolean mapZoom = response.getMapZoom();
        boolean zBooleanValue = mapZoom != null ? mapZoom.booleanValue() : referenceConfig.getZoomEnabled();
        Boolean mapRotation = response.getMapRotation();
        boolean zBooleanValue2 = mapRotation != null ? mapRotation.booleanValue() : referenceConfig.getRotationEnabled();
        Boolean mapScroll = response.getMapScroll();
        boolean zBooleanValue3 = mapScroll != null ? mapScroll.booleanValue() : referenceConfig.getScrollEnabled();
        Boolean mapTilt = response.getMapTilt();
        return referenceConfig.copy(zBooleanValue2, zBooleanValue3, mapTilt != null ? mapTilt.booleanValue() : referenceConfig.getTiltEnabled(), zBooleanValue);
    }

    private final EGMapRoutesConfiguration generateEGMapRoutesConfig(EGMapRoutesConfiguration referenceConfig, RoutesConfig response) {
        Pair pairM122991a;
        Map<String, RoutesFeatureConfig> mapGenerateRouteMap = generateRouteMap(response);
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, RoutesFeatureConfig>> it = mapGenerateRouteMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, RoutesFeatureConfig> next = it.next();
            String key = next.getKey();
            Route.LineStyle lineStyle = next.getValue().getLineStyle();
            Pair pairM122991a2 = lineStyle != null ? TuplesKt.m122991a(key, lineStyle) : null;
            if (pairM122991a2 != null) {
                arrayList.add(pairM122991a2);
            }
        }
        Map mapM123602v = C41077t.m123602v(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, RoutesFeatureConfig> entry : mapGenerateRouteMap.entrySet()) {
            String key2 = entry.getKey();
            Float width = entry.getValue().getWidth();
            Pair pairM122991a3 = width != null ? TuplesKt.m122991a(key2, Float.valueOf(width.floatValue())) : null;
            if (pairM122991a3 != null) {
                arrayList2.add(pairM122991a3);
            }
        }
        Map mapM123602v2 = C41077t.m123602v(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry<String, RoutesFeatureConfig> entry2 : mapGenerateRouteMap.entrySet()) {
            String key3 = entry2.getKey();
            RoutesFeatureConfig value = entry2.getValue();
            String color = value.getColor();
            if (color != null) {
                int color2 = Color.parseColor(color);
                pairM122991a = TuplesKt.m122991a(key3, Integer.valueOf(Color.argb(value.getOpacity(), Color.red(color2), Color.green(color2), Color.blue(color2))));
            } else {
                pairM122991a = null;
            }
            if (pairM122991a != null) {
                arrayList3.add(pairM122991a);
            }
        }
        Map mapM123602v3 = C41077t.m123602v(arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Map.Entry<String, RoutesFeatureConfig> entry3 : mapGenerateRouteMap.entrySet()) {
            String key4 = entry3.getKey();
            Float zIndex = entry3.getValue().getZIndex();
            Pair pairM122991a4 = zIndex != null ? TuplesKt.m122991a(key4, Float.valueOf(zIndex.floatValue())) : null;
            if (pairM122991a4 != null) {
                arrayList4.add(pairM122991a4);
            }
        }
        Map mapM123602v4 = C41077t.m123602v(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        for (Map.Entry<String, RoutesFeatureConfig> entry4 : mapGenerateRouteMap.entrySet()) {
            String key5 = entry4.getKey();
            Boolean show = entry4.getValue().getShow();
            Pair pairM122991a5 = show != null ? TuplesKt.m122991a(key5, show) : null;
            if (pairM122991a5 != null) {
                arrayList5.add(pairM122991a5);
            }
        }
        Map mapM123602v5 = C41077t.m123602v(arrayList5);
        ArrayList arrayList6 = new ArrayList();
        for (Map.Entry<String, RoutesFeatureConfig> entry5 : mapGenerateRouteMap.entrySet()) {
            String key6 = entry5.getKey();
            Float dashLength = entry5.getValue().getDashLength();
            Pair pairM122991a6 = dashLength != null ? TuplesKt.m122991a(key6, Float.valueOf(dashLength.floatValue())) : null;
            if (pairM122991a6 != null) {
                arrayList6.add(pairM122991a6);
            }
        }
        Map mapM123602v6 = C41077t.m123602v(arrayList6);
        ArrayList arrayList7 = new ArrayList();
        for (Map.Entry<String, RoutesFeatureConfig> entry6 : mapGenerateRouteMap.entrySet()) {
            String key7 = entry6.getKey();
            Float gapLength = entry6.getValue().getGapLength();
            Pair pairM122991a7 = gapLength != null ? TuplesKt.m122991a(key7, Float.valueOf(gapLength.floatValue())) : null;
            if (pairM122991a7 != null) {
                arrayList7.add(pairM122991a7);
            }
        }
        Map mapM123602v7 = C41077t.m123602v(arrayList7);
        ArrayList arrayList8 = new ArrayList();
        for (Map.Entry<String, RoutesFeatureConfig> entry7 : mapGenerateRouteMap.entrySet()) {
            String key8 = entry7.getKey();
            Route.LineType lineType = entry7.getValue().getLineType();
            Pair pairM122991a8 = lineType != null ? TuplesKt.m122991a(key8, lineType) : null;
            if (pairM122991a8 != null) {
                arrayList8.add(pairM122991a8);
            }
        }
        return EGMapRoutesConfiguration.copy$default(referenceConfig, null, null, null, combineMaps(referenceConfig.getLineStyle(), mapM123602v), combineMaps(referenceConfig.getLineType(), C41077t.m123602v(arrayList8)), combineMaps(referenceConfig.getColor(), mapM123602v3), combineMaps(referenceConfig.getWidth(), mapM123602v2), combineMaps(referenceConfig.getDashLength(), mapM123602v6), combineMaps(referenceConfig.getDashLength(), mapM123602v7), combineMaps(referenceConfig.getZIndex(), mapM123602v4), combineMaps(referenceConfig.getShow(), mapM123602v5), 7, null);
    }

    private final EGMapStyleConfiguration generateEGMapStyleConfig(EGMapStyleConfiguration referenceConfig, StyleConfig response) {
        Boolean boolIsBuildingEnabled = response.isBuildingEnabled();
        boolean zBooleanValue = boolIsBuildingEnabled != null ? boolIsBuildingEnabled.booleanValue() : referenceConfig.getBuildingsEnabled();
        Boolean boolIsCompassEnabled = response.isCompassEnabled();
        boolean zBooleanValue2 = boolIsCompassEnabled != null ? boolIsCompassEnabled.booleanValue() : referenceConfig.getCompassEnabled();
        Boolean boolIsIndoorEnabled = response.isIndoorEnabled();
        boolean zBooleanValue3 = boolIsIndoorEnabled != null ? boolIsIndoorEnabled.booleanValue() : referenceConfig.getIndoorEnabled();
        Boolean boolIsLocationButtonEnabled = response.isLocationButtonEnabled();
        boolean zBooleanValue4 = boolIsLocationButtonEnabled != null ? boolIsLocationButtonEnabled.booleanValue() : referenceConfig.getUserLocationButtonEnabled();
        Boolean boolIsUserLocationEnabled = response.isUserLocationEnabled();
        return EGMapStyleConfiguration.copy$default(referenceConfig, zBooleanValue2, zBooleanValue3, boolIsUserLocationEnabled != null ? boolIsUserLocationEnabled.booleanValue() : referenceConfig.getUserLocationEnabled(), zBooleanValue4, zBooleanValue, null, null, null, null, null, 992, null);
    }

    private final Map<Set<String>, EGMapClusteringConfiguration> generateMapClusterConfig(Map<String, ClusterFeatureConfig> response, ClusterActionConfig clusterAction, Map<String, Float> zIndex) {
        Map mapM123590j;
        Map<Set<String>, ? extends List<? extends ActionOnClusterClick>> mapM123590j2;
        Map<Set<String>, Float> mapM123590j3;
        Map<String, List<ActionOnClusterClick>> actionOnClick;
        ClusterFeatureConfig clusterFeatureConfig = response != null ? response.get("default") : null;
        if (response == null || (mapM123590j = toQualifierMap(response)) == null) {
            mapM123590j = C41077t.m123590j();
        }
        if (clusterAction == null || (actionOnClick = clusterAction.getActionOnClick()) == null || (mapM123590j2 = toQualifierMap(actionOnClick)) == null) {
            mapM123590j2 = C41077t.m123590j();
        }
        Map<Set<String>, ? extends List<? extends ActionOnClusterClick>> map = mapM123590j2;
        if (zIndex == null || (mapM123590j3 = toQualifierMap(zIndex)) == null) {
            mapM123590j3 = C41077t.m123590j();
        }
        Map<Set<String>, Float> map2 = mapM123590j3;
        Set setKeySet = mapM123590j.keySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(setKeySet, 10)), 16));
        for (Object obj : setKeySet) {
            Set<String> set = (Set) obj;
            linkedHashMap.put(obj, INSTANCE.generateEGMapClusteringConfiguration(set, (ClusterFeatureConfig) mapM123590j.get(set), clusterFeatureConfig, map, map2));
        }
        return linkedHashMap;
    }

    private final Map<String, C42759h> generateObfuscateMarkerBorderWidth(Map<String, ? extends Map<String, ObfuscateMarkerBackgroundConfig>> style) {
        ObfuscateMarkerBackgroundConfig obfuscateMarkerBackgroundConfig;
        Integer weight;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (style != null) {
            for (Map.Entry<String, ? extends Map<String, ObfuscateMarkerBackgroundConfig>> entry : style.entrySet()) {
                String key = entry.getKey();
                Map<String, ObfuscateMarkerBackgroundConfig> value = entry.getValue();
                linkedHashMap.put(key, C42759h.m134760k(C42759h.m134762p((value == null || (obfuscateMarkerBackgroundConfig = value.get("line")) == null || (weight = obfuscateMarkerBackgroundConfig.getWeight()) == null) ? 1 : weight.intValue())));
            }
        }
        return linkedHashMap;
    }

    private final Map<String, Integer> generateObfuscateMarkerColor(Map<String, ? extends Map<String, ObfuscateMarkerBackgroundConfig>> style, String type) {
        ObfuscateMarkerBackgroundConfig obfuscateMarkerBackgroundConfig;
        String color;
        Float opacity;
        ObfuscateMarkerBackgroundConfig obfuscateMarkerBackgroundConfig2;
        String color2;
        Float opacity2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (style != null) {
            for (Map.Entry<String, ? extends Map<String, ObfuscateMarkerBackgroundConfig>> entry : style.entrySet()) {
                String key = entry.getKey();
                Map<String, ObfuscateMarkerBackgroundConfig> value = entry.getValue();
                float fFloatValue = 1.0f;
                if (Intrinsics.m123810e(type, "fill")) {
                    if (value != null && (obfuscateMarkerBackgroundConfig = value.get("fill")) != null && (color = obfuscateMarkerBackgroundConfig.getColor()) != null) {
                        int color3 = Color.parseColor(color);
                        ObfuscateMarkerBackgroundConfig obfuscateMarkerBackgroundConfig3 = value.get("fill");
                        if (obfuscateMarkerBackgroundConfig3 != null && (opacity = obfuscateMarkerBackgroundConfig3.getOpacity()) != null) {
                            fFloatValue = opacity.floatValue();
                        }
                        linkedHashMap.put(key, Integer.valueOf(Color.argb(fFloatValue, Color.red(color3), Color.green(color3), Color.blue(color3))));
                    }
                } else if (Intrinsics.m123810e(type, "line") && value != null && (obfuscateMarkerBackgroundConfig2 = value.get("line")) != null && (color2 = obfuscateMarkerBackgroundConfig2.getColor()) != null) {
                    int color4 = Color.parseColor(color2);
                    ObfuscateMarkerBackgroundConfig obfuscateMarkerBackgroundConfig4 = value.get("line");
                    if (obfuscateMarkerBackgroundConfig4 != null && (opacity2 = obfuscateMarkerBackgroundConfig4.getOpacity()) != null) {
                        fFloatValue = opacity2.floatValue();
                    }
                    linkedHashMap.put(key, Integer.valueOf(Color.argb(fFloatValue, Color.red(color4), Color.green(color4), Color.blue(color4))));
                }
            }
        }
        return linkedHashMap;
    }

    private final Map<String, RoutesFeatureConfig> generateRouteMap(RoutesConfig response) {
        Map<ModeOfTravel, RoutesFeatureConfig> style = response.getStyle();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(style.size()));
        Iterator<T> it = style.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), (RoutesFeatureConfig) entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(((ModeOfTravel) entry2.getKey()).getQualifierLabel(), entry2.getValue());
        }
        return C41077t.m123589B(linkedHashMap2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(C70105e Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m218767e(true);
        Json.m218766d(true);
        Json.m218765c(true);
        return Unit.f159932a;
    }

    private final <T> Map<Set<String>, T> toQualifierMap(Map<String, ? extends T> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(Intrinsics.m123810e(entry.getKey(), "default") ? C41081x.m123629e() : CollectionsKt.m123362v1(StringsKt.split$default((CharSequence) entry.getKey(), new String[]{"#"}, false, 0, 6, null)), entry.getValue());
        }
        return linkedHashMap;
    }

    @NotNull
    public final EGMapConfiguration resolveConfiguration$com_expedia_android_maps(@NotNull String configContent, @NotNull EGMapConfiguration referenceConfig) {
        Intrinsics.checkNotNullParameter(configContent, "configContent");
        Intrinsics.checkNotNullParameter(referenceConfig, "referenceConfig");
        try {
            AbstractC70099b abstractC70099b = json;
            abstractC70099b.getSerializersModule();
            return generateConfigFromResponse(referenceConfig, (ConfigResponse) abstractC70099b.mo175548b(ConfigResponse.INSTANCE.serializer(), configContent));
        } catch (Exception e14) {
            EGMapLogger mapLogger = referenceConfig.getMapLogger();
            Pair pairM122991a = TuplesKt.m122991a("configContent", configContent);
            String message = e14.getMessage();
            if (message == null) {
                message = "";
            }
            mapLogger.log("EGMaps_ConfigService", C41077t.m123594n(pairM122991a, TuplesKt.m122991a("errorMessage", message), TuplesKt.m122991a("errorStackTrace", C5427b.m25158c(e14))));
            return referenceConfig;
        }
    }

    private static /* synthetic */ void getJson$annotations() {
    }
}
