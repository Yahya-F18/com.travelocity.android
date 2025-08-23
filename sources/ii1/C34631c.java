package ii1;

import android.content.Context;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fh1.C27276a;
import ir1.EnumC35430a;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ke.EgdsBasicMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import mi1.C52292t;
import org.jetbrains.annotations.NotNull;
import yq1.DynamicMapData;
import yq1.DynamicMapMarkers;

/* compiled from: ActivitesMapUtil.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a!\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000b\u001a'\u0010\u0010\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000b\u001a!\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\u00110\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000b\u001a\u001d\u0010\u0017\u001a\u00020\u0016*\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Landroid/content/Context;", "context", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "d", "", "", "", "", "j", "()Ljava/util/Map;", "", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnSelect;", "i", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnDeselect;", "h", "", "g", "Lke/n0;", "", "isStaticMap", "Lyq1/a;", "k", "(Lke/n0;Z)Lyq1/a;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ii1.c */
/* loaded from: classes18.dex */
public final class C34631c {
    @NotNull
    /* renamed from: c */
    public static final EGMapConfiguration m103239c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new EGMapConfiguration(8.0f, null, null, true, false, 0, 0, 0, 0, 0, 0, 3.0f, 8.0f, 0, null, new C27276a(context), C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new EGMapFeatureConfiguration(null, null, m103245i(), m103244h(), null, null, null, null, null, null, null, null, null, m103246j(), null, null, null, 122867, null), new EGMapFeatureConfiguration(null, null, m103245i(), m103244h(), null, null, null, null, null, null, null, null, null, m103246j(), null, null, null, 122867, null), new EGMapGesturesConfiguration(false, false, false, false), new EGMapStyleConfiguration(false, false, false, false, false, "7cd4dc3ebb1872ab", null, "118c6da97bb90846", null, null, 862, null), null, null, -104474, 391, null);
    }

    @NotNull
    /* renamed from: d */
    public static final EGMapConfiguration m103240d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new EGMapConfiguration(12.0f, null, null, true, false, 0, 0, 100, 100, 100, 100, 5.0f, 18.0f, 0, null, new C27276a(context), C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED), null, null, new EGMapFeatureClickedListener() { // from class: ii1.a
            @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
            public final void onMapFeatureClick(MapFeature mapFeature) {
                C34631c.m103241e(mapFeature);
            }
        }, null, new EGMapClickedListener() { // from class: ii1.b
            @Override // com.expedia.android.maps.api.EGMapClickedListener
            public final void onMapClick(EGLatLng eGLatLng) {
                C34631c.m103242f(eGLatLng);
            }
        }, null, null, null, null, null, null, null, null, null, null, null, null, null, new EGMapFeatureConfiguration(null, null, m103245i(), m103244h(), null, m103243g(), null, null, null, null, null, null, null, m103246j(), null, null, null, 122835, null), new EGMapFeatureConfiguration(null, null, m103245i(), m103244h(), null, m103243g(), null, null, null, null, null, null, null, m103246j(), null, null, null, 122835, null), null, new EGMapStyleConfiguration(false, false, false, false, false, "7cd4dc3ebb1872ab", null, "118c6da97bb90846", null, null, 862, null), null, null, -2727834, 423, null);
    }

    /* renamed from: e */
    public static final void m103241e(MapFeature it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C52292t.m164412A().setValue(it);
    }

    /* renamed from: f */
    public static final void m103242f(EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C52292t.m164412A().setValue(null);
    }

    /* renamed from: g */
    public static final Map<Set<String>, Float> m103243g() {
        String value = EnumC35430a.f135354o.getValue();
        EnumC35430a enumC35430a = EnumC35430a.f135352m;
        Set setM123634j = C41081x.m123634j(value, enumC35430a.getValue());
        Float fValueOf = Float.valueOf(20.0f);
        return C41077t.m123594n(TuplesKt.m122991a(setM123634j, fValueOf), TuplesKt.m122991a(C41081x.m123634j(EnumC35430a.f135346g.getValue(), enumC35430a.getValue()), fValueOf));
    }

    /* renamed from: h */
    public static final Map<Set<String>, List<MapIdentifiable.ActionOnDeselect>> m103244h() {
        Set setM123628d = C41080w.m123628d(EnumC35430a.f135346g.getValue());
        MapIdentifiable.ActionOnDeselect actionOnDeselect = MapIdentifiable.ActionOnDeselect.UNKNOWN;
        return C41077t.m123594n(TuplesKt.m122991a(setM123628d, C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135352m.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135354o.getValue()), C41062e.m123518e(actionOnDeselect)));
    }

    /* renamed from: i */
    public static final Map<Set<String>, List<MapIdentifiable.ActionOnSelect>> m103245i() {
        Set setM123628d = C41080w.m123628d(EnumC35430a.f135346g.getValue());
        MapIdentifiable.ActionOnSelect actionOnSelect = MapIdentifiable.ActionOnSelect.UNKNOWN;
        return C41077t.m123594n(TuplesKt.m122991a(setM123628d, C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135352m.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135354o.getValue()), C41062e.m123518e(actionOnSelect)));
    }

    /* renamed from: j */
    public static final Map<Set<String>, Integer> m103246j() {
        EnumC35430a enumC35430a = EnumC35430a.f135352m;
        Pair pairM122991a = TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), 3);
        EnumC35430a enumC35430a2 = EnumC35430a.f135346g;
        return C41077t.m123594n(pairM122991a, TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a2.getValue(), enumC35430a.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(EnumC35430a.f135354o.getValue(), enumC35430a.getValue()), 3));
    }

    @NotNull
    /* renamed from: k */
    public static final DynamicMapData m103247k(@NotNull EgdsBasicMap egdsBasicMap, boolean z14) {
        Intrinsics.checkNotNullParameter(egdsBasicMap, "<this>");
        EgdsBasicMap.Bounds bounds = egdsBasicMap.getBounds();
        EgdsBasicMap.Center center = egdsBasicMap.getCenter();
        Integer zoom = egdsBasicMap.getZoom();
        EgdsBasicMap.Config config = egdsBasicMap.getConfig();
        String label = egdsBasicMap.getLabel();
        return new DynamicMapData(bounds, center, null, egdsBasicMap.getInitialViewport(), zoom, new DynamicMapMarkers(egdsBasicMap.m120770i()), config, label, z14, null, 516, null);
    }

    /* renamed from: l */
    public static /* synthetic */ DynamicMapData m103248l(EgdsBasicMap egdsBasicMap, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m103247k(egdsBasicMap, z14);
    }
}
