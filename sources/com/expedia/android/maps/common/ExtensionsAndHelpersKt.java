package com.expedia.android.maps.common;

import android.content.res.TypedArray;
import android.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.C9764R;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.PushDataAction;
import com.expedia.android.maps.api.configuration.DefaultEGMapStyleConfiguration;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.common.ExtensionsAndHelpersKt;
import com.expedia.android.maps.extensions.style.MapThemeConfig;
import com.expedia.android.maps.view.MapProviderConfig;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExtensionsAndHelpers.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0000\u001a0\u0010\u0004\u001a\u0002H\u0005\"\u0010\b\u0000\u0010\u0005\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00050\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u0002H\u0005H\u0086\b¢\u0006\u0002\u0010\n\u001a<\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u0002H\u00050\r0\f\"\u0004\b\u0000\u0010\u0005*\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u0002H\u00050\u0010H\u0000\u001aI\u0010\u0011\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u001e\u0010\u0013\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u0002H\u00050\r0\f2\u0006\u0010\u0014\u001a\u0002H\u0005H\u0000¢\u0006\u0002\u0010\u0015\u001aD\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\"\u0004\b\u0000\u0010\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u001e\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u0002H\u00050\r0\fH\u0000\u001a\u0011\u0010\u0018\u001a\u00020\u0019*\u00020\u001aH\u0000¢\u0006\u0002\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"toEGMapConfiguration", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "Landroid/content/res/TypedArray;", "defaultConfiguration", "valueOfOrDefault", "T", "", "rawValue", "", "defaultValue", "(ILjava/lang/Enum;)Ljava/lang/Enum;", "toSortedPairList", "", "Lkotlin/Pair;", "", "", "", "getMostMatchingConfiguration", "qualifiers", "configuration", "default", "(Ljava/util/Set;Ljava/util/List;Ljava/lang/Object;)Ljava/lang/Object;", "getMostMatchingConfigurationKey", "configurations", "toComposeColor", "Landroidx/compose/ui/graphics/Color;", "Landroid/graphics/Color;", "(Landroid/graphics/Color;)J", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ExtensionsAndHelpersKt {
    public static final <T> T getMostMatchingConfiguration(@NotNull Set<String> qualifiers, @NotNull List<? extends Pair<? extends Set<String>, ? extends T>> configuration, T t14) {
        T next;
        T t15;
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Iterator<T> it = configuration.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = (T) null;
                break;
            }
            next = it.next();
            if (qualifiers.containsAll((Set) ((Pair) next).m122967a())) {
                break;
            }
        }
        Pair pair = next;
        return (pair == null || (t15 = (T) pair.m122971f()) == null) ? t14 : t15;
    }

    public static final <T> Set<String> getMostMatchingConfigurationKey(@NotNull Set<String> qualifiers, @NotNull List<? extends Pair<? extends Set<String>, ? extends T>> configurations) {
        T next;
        Set set;
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        Intrinsics.checkNotNullParameter(configurations, "configurations");
        Iterator<T> it = configurations.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = (T) null;
                break;
            }
            next = it.next();
            if (qualifiers.containsAll((Set) ((Pair) next).m122967a())) {
                break;
            }
        }
        Pair pair = next;
        if (pair == null || (set = (Set) pair.m122970e()) == null) {
            return null;
        }
        return CollectionsKt.m123362v1(set);
    }

    public static final long toComposeColor(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "<this>");
        return ColorKt.Color(color.toArgb());
    }

    @NotNull
    public static final EGMapConfiguration toEGMapConfiguration(@NotNull TypedArray typedArray, EGMapConfiguration eGMapConfiguration) {
        MapProviderConfig mapProviderConfig;
        PushDataAction pushDataAction;
        MapThemeConfig mapThemeConfig;
        Intrinsics.checkNotNullParameter(typedArray, "<this>");
        EGMapConfiguration eGMapConfiguration2 = eGMapConfiguration == null ? new EGMapConfiguration(0.0f, null, null, false, false, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 511, null) : eGMapConfiguration;
        float f14 = typedArray.getFloat(C9764R.styleable.EGMapView_defaultZoom, eGMapConfiguration2.getDefaultZoomLevel());
        int i14 = typedArray.getInt(C9764R.styleable.EGMapView_mapProvider, eGMapConfiguration2.getMapProvider().ordinal());
        MapProviderConfig mapProvider = eGMapConfiguration2.getMapProvider();
        MapProviderConfig[] mapProviderConfigArrValues = MapProviderConfig.values();
        int length = mapProviderConfigArrValues.length;
        int i15 = 0;
        while (true) {
            if (i15 >= length) {
                mapProviderConfig = null;
                break;
            }
            mapProviderConfig = mapProviderConfigArrValues[i15];
            if (mapProviderConfig.ordinal() == i14) {
                break;
            }
            i15++;
        }
        MapProviderConfig mapProviderConfig2 = mapProviderConfig == null ? mapProvider : mapProviderConfig;
        int i16 = typedArray.getInt(C9764R.styleable.EGMapView_defaultPushDataAction, eGMapConfiguration2.getDefaultPushDataAction().ordinal());
        PushDataAction defaultPushDataAction = eGMapConfiguration2.getDefaultPushDataAction();
        PushDataAction[] pushDataActionArrValues = PushDataAction.values();
        int length2 = pushDataActionArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length2) {
                pushDataAction = null;
                break;
            }
            pushDataAction = pushDataActionArrValues[i17];
            if (pushDataAction.ordinal() == i16) {
                break;
            }
            i17++;
        }
        if (pushDataAction != null) {
            defaultPushDataAction = pushDataAction;
        }
        boolean z14 = typedArray.getBoolean(C9764R.styleable.EGMapView_animateCameraMoves, eGMapConfiguration2.getAnimateCameraMoves());
        int i18 = typedArray.getInt(C9764R.styleable.EGMapView_cameraAnimationDuration, eGMapConfiguration2.getCameraAnimationDuration());
        int i19 = typedArray.getInt(C9764R.styleable.EGMapView_cameraPadding, eGMapConfiguration2.getCameraPadding());
        int i24 = typedArray.getInt(C9764R.styleable.EGMapView_mapPaddingLeft, eGMapConfiguration2.getMapPaddingLeft());
        int i25 = typedArray.getInt(C9764R.styleable.EGMapView_mapPaddingTop, eGMapConfiguration2.getMapPaddingTop());
        int i26 = typedArray.getInt(C9764R.styleable.EGMapView_mapPaddingRight, eGMapConfiguration2.getMapPaddingRight());
        int i27 = typedArray.getInt(C9764R.styleable.EGMapView_mapPaddingBottom, eGMapConfiguration2.getMapPaddingBottom());
        float f15 = typedArray.getFloat(C9764R.styleable.EGMapView_minZoomLevel, eGMapConfiguration2.getMinZoomLevel());
        float f16 = typedArray.getFloat(C9764R.styleable.EGMapView_maxZoomLevel, eGMapConfiguration2.getMaxZoomLevel());
        EGMapConfiguration eGMapConfiguration3 = eGMapConfiguration2;
        EGMapGesturesConfiguration eGMapGesturesConfiguration = new EGMapGesturesConfiguration(typedArray.getBoolean(C9764R.styleable.EGMapView_rotationEnabled, true), typedArray.getBoolean(C9764R.styleable.EGMapView_scrollEnabled, true), typedArray.getBoolean(C9764R.styleable.EGMapView_tiltEnabled, true), typedArray.getBoolean(C9764R.styleable.EGMapView_zoomEnabled, true));
        boolean z15 = typedArray.getBoolean(C9764R.styleable.EGMapView_compassEnabled, true);
        int i28 = 0;
        boolean z16 = typedArray.getBoolean(C9764R.styleable.EGMapView_indoorEnabled, false);
        boolean z17 = typedArray.getBoolean(C9764R.styleable.EGMapView_userLocationEnabled, false);
        boolean z18 = typedArray.getBoolean(C9764R.styleable.EGMapView_userLocationButtonEnabled, false);
        boolean z19 = typedArray.getBoolean(C9764R.styleable.EGMapView_buildingsEnabled, false);
        String string = typedArray.getString(C9764R.styleable.EGMapView_googleMapStyleId);
        if (string == null) {
            string = DefaultEGMapStyleConfiguration.googleMapStyleId;
        }
        String str = string;
        String string2 = typedArray.getString(C9764R.styleable.EGMapView_mapboxStyleId);
        if (string2 == null) {
            string2 = DefaultEGMapStyleConfiguration.mapboxStyleId;
        }
        String str2 = string2;
        String string3 = typedArray.getString(C9764R.styleable.EGMapView_googleMapDarkStyleId);
        if (string3 == null) {
            string3 = DefaultEGMapStyleConfiguration.googleMapDarkModeStyleId;
        }
        String str3 = string3;
        String string4 = typedArray.getString(C9764R.styleable.EGMapView_mapboxDarkStyleId);
        if (string4 == null) {
            string4 = DefaultEGMapStyleConfiguration.mapboxDarkModeStyleId;
        }
        String str4 = string4;
        int i29 = typedArray.getInt(C9764R.styleable.EGMapView_mapTheme, eGMapConfiguration3.getStyleConfiguration().getMapTheme().ordinal());
        MapThemeConfig mapTheme = eGMapConfiguration3.getStyleConfiguration().getMapTheme();
        MapThemeConfig[] mapThemeConfigArrValues = MapThemeConfig.values();
        int length3 = mapThemeConfigArrValues.length;
        while (true) {
            if (i28 >= length3) {
                mapThemeConfig = null;
                break;
            }
            MapThemeConfig mapThemeConfig2 = mapThemeConfigArrValues[i28];
            int i34 = i28;
            if (mapThemeConfig2.ordinal() == i29) {
                mapThemeConfig = mapThemeConfig2;
                break;
            }
            i28 = i34 + 1;
        }
        EGMapStyleConfiguration eGMapStyleConfiguration = new EGMapStyleConfiguration(z15, z16, z17, z18, z19, str, str2, str3, str4, mapThemeConfig == null ? mapTheme : mapThemeConfig);
        String string5 = typedArray.getString(C9764R.styleable.EGMapView_externalConfigEndpoint);
        if (string5 == null) {
            string5 = eGMapConfiguration3.getExternalConfigEndpoint();
        }
        return new EGMapConfiguration(f14, mapProviderConfig2, defaultPushDataAction, false, z14, i18, i19, i24, i25, i26, i27, f15, f16, 0, string5, eGMapConfiguration3.getMarkerFactory(), null, null, null, eGMapConfiguration3.getMapFeatureClickedListener(), null, eGMapConfiguration3.getMapClickListener(), null, null, null, eGMapConfiguration3.getCameraMoveStartedListener(), eGMapConfiguration3.getCameraMoveListener(), eGMapConfiguration3.getCameraMoveEndedListener(), eGMapConfiguration3.getZoomChangeListener(), eGMapConfiguration3.getTiltChangeListener(), eGMapConfiguration3.getBearingChangeListener(), eGMapConfiguration3.getCenterChangeListener(), null, null, null, eGMapConfiguration3.getPlaceFeatureConfiguration(), eGMapConfiguration3.getPropertyFeatureConfiguration(), eGMapGesturesConfiguration, eGMapStyleConfiguration, null, null, 30875656, 391, null);
    }

    @NotNull
    public static final <T> List<Pair<Set<String>, T>> toSortedPairList(@NotNull Map<Set<String>, ? extends T> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        List<Map.Entry> listF1 = CollectionsKt.m123330f1(map.entrySet(), C20691b.m60629b(new Function1() { // from class: o53.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExtensionsAndHelpersKt.toSortedPairList$lambda$1((Map.Entry) obj);
            }
        }, new Function1() { // from class: o53.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExtensionsAndHelpersKt.toSortedPairList$lambda$2((Map.Entry) obj);
            }
        }, new Function1() { // from class: o53.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExtensionsAndHelpersKt.toSortedPairList$lambda$3((Map.Entry) obj);
            }
        }, new Function1() { // from class: o53.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExtensionsAndHelpersKt.toSortedPairList$lambda$4((Map.Entry) obj);
            }
        }, new Function1() { // from class: o53.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExtensionsAndHelpersKt.toSortedPairList$lambda$5((Map.Entry) obj);
            }
        }));
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listF1, 10));
        for (Map.Entry entry : listF1) {
            arrayList.add(TuplesKt.m122991a(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable toSortedPairList$lambda$1(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!((Set) it.getKey()).contains(MapIdentifiable.HIGHLIGHTED_LABEL));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable toSortedPairList$lambda$2(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!((Set) it.getKey()).contains(MapIdentifiable.DARK_MODE_LABEL));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable toSortedPairList$lambda$3(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(-((Set) it.getKey()).size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable toSortedPairList$lambda$4(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!CollectionsKt.m123296A0(MapIdentifiable.Status.INSTANCE.getStatusOptions$com_expedia_android_maps(), (Iterable) it.getKey()).isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable toSortedPairList$lambda$5(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.m123328e1((Iterable) it.getKey()).toString();
    }

    public static final /* synthetic */ <T extends Enum<T>> T valueOfOrDefault(int i14, T defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.m123818m(5, "T");
        return defaultValue;
    }
}
