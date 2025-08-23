package hr1;

import android.content.Context;
import android.graphics.Color;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.EGMapPolygon;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapPolygonConfiguration;
import com.expedia.android.maps.compose.MapStates;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import gr1.C30610u;
import gr1.ProximityData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Settings;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import rz2.C66903q;
import sw3.AbstractC70099b;
import sw3.C70105e;
import sw3.C70116k;
import sw3.C70127v;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;
import yq1.DynamicMapEventMetadata;

/* compiled from: ProximityUtils.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001ao\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a+\u0010\u001c\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00040\u0005*\u00020\u0018H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u001bH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010$\u001a\u00020!*\u00020!2\u0006\u0010#\u001a\u00020\"H\u0000¢\u0006\u0004\b$\u0010%\"!\u0010-\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010,\u001a\u0004\b)\u0010*¨\u0006."}, m122960d2 = {"", "Lcom/expedia/android/maps/api/EGMapPolygon;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Lcom/expedia/android/maps/api/EGMapPolygon;", "", "Lkotlin/Pair;", "tnlFields", "Landroidx/compose/material/h3;", "snackbarHostState", "Ltz2/v;", "tracking", "Lyq1/b;", "eventMetadata", "Lkotlin/Function1;", "Lcom/expedia/android/maps/compose/MapStates$CameraState;", "", "requestNewCamera", "Lkotlin/Function0;", "forceMapRefresh", "Lgr1/u;", "j", "(Ljava/util/List;Landroidx/compose/material/h3;Ltz2/v;Lyq1/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Lgr1/u;", "", "tnLFieldsMap", "Lgr1/p;", "e", "(Ljava/util/Map;)Lgr1/p;", "Lcom/expedia/android/maps/api/MapFeature;", "m", "(Lgr1/p;)Lkotlin/Pair;", "Lcom/expedia/android/maps/compose/MapStates$CameraState$CameraBounds;", "l", "(Lcom/expedia/android/maps/api/MapFeature;)Lcom/expedia/android/maps/compose/MapStates$CameraState$CameraBounds;", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "Landroid/content/Context;", "context", "d", "(Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Landroid/content/Context;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "Lsw3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", "g", "()Lsw3/b;", "getJson$annotations", "()V", TypeaheadConstants.RESPONSE_FORMAT, "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hr1.i */
/* loaded from: classes18.dex */
public final class C32768i {

    /* renamed from: a */
    @NotNull
    public static final Lazy f123369a = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: hr1.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C32768i.m97254h();
        }
    });

    @NotNull
    /* renamed from: d */
    public static final EGMapConfiguration m97250d(@NotNull EGMapConfiguration eGMapConfiguration, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(eGMapConfiguration, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        EGMapPolygonConfiguration polygonConfiguration = eGMapConfiguration.getPlaceFeatureConfiguration().getPolygonConfiguration();
        EGMapFeatureConfiguration placeFeatureConfiguration = eGMapConfiguration.getPlaceFeatureConfiguration();
        EGMapPolygonConfiguration polygonConfiguration2 = eGMapConfiguration.getPlaceFeatureConfiguration().getPolygonConfiguration();
        Map<Set<String>, C42759h> mapM123597q = C41077t.m123597q(polygonConfiguration.getLineWidth(), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d("proximity_polygon"), C42759h.m134760k(C42759h.m134762p(1)))));
        Map<Set<String>, ? extends Color> mapM123597q2 = C41077t.m123597q(polygonConfiguration.getLineColor(), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d("proximity_polygon"), Color.valueOf(context.getResources().getColor(C18515R.color.map__polygon__default__border_color, context.getTheme())))));
        Map<Set<String>, ? extends Color> mapM123597q3 = C41077t.m123597q(polygonConfiguration.getFillColor(), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d("proximity_polygon"), Color.valueOf(context.getResources().getColor(C18515R.color.map__polygon__default__background_color, context.getTheme())))));
        Map<Set<String>, Boolean> show = polygonConfiguration.getShow();
        Set setM123628d = C41080w.m123628d("proximity_polygon");
        Boolean bool = Boolean.TRUE;
        return eGMapConfiguration.copy(((-269189137) & 1) != 0 ? eGMapConfiguration.defaultZoomLevel : 0.0f, ((-269189137) & 2) != 0 ? eGMapConfiguration._mapProvider : null, ((-269189137) & 4) != 0 ? eGMapConfiguration.defaultPushDataAction : null, ((-269189137) & 8) != 0 ? eGMapConfiguration.centerCamera : false, ((-269189137) & 16) != 0 ? eGMapConfiguration.animateCameraMoves : false, ((-269189137) & 32) != 0 ? eGMapConfiguration.cameraAnimationDuration : 0, ((-269189137) & 64) != 0 ? eGMapConfiguration.cameraPadding : 0, ((-269189137) & 128) != 0 ? eGMapConfiguration._mapPaddingLeft : 0, ((-269189137) & 256) != 0 ? eGMapConfiguration._mapPaddingTop : 0, ((-269189137) & 512) != 0 ? eGMapConfiguration._mapPaddingRight : 0, ((-269189137) & 1024) != 0 ? eGMapConfiguration._mapPaddingBottom : 0, ((-269189137) & 2048) != 0 ? eGMapConfiguration._minZoomLevel : 0.0f, ((-269189137) & 4096) != 0 ? eGMapConfiguration._maxZoomLevel : 0.0f, ((-269189137) & Segment.SIZE) != 0 ? eGMapConfiguration.navigationWalkingLimit : 0, ((-269189137) & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? eGMapConfiguration._externalConfigEndpoint : null, ((-269189137) & 32768) != 0 ? eGMapConfiguration.markerFactory : null, ((-269189137) & 65536) != 0 ? eGMapConfiguration.actionOnMapClick : null, ((-269189137) & 131072) != 0 ? eGMapConfiguration.popupFactory : null, ((-269189137) & 262144) != 0 ? eGMapConfiguration.pointOfInterestClickedListener : null, ((-269189137) & 524288) != 0 ? eGMapConfiguration.mapFeatureClickedListener : null, ((-269189137) & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? eGMapConfiguration.polygonClickedListener : null, ((-269189137) & 2097152) != 0 ? eGMapConfiguration.mapClickListener : null, ((-269189137) & 4194304) != 0 ? eGMapConfiguration.routeClickedListener : null, ((-269189137) & 8388608) != 0 ? eGMapConfiguration.clusterClickedListener : null, ((-269189137) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? eGMapConfiguration.popupClickedListener : null, ((-269189137) & 33554432) != 0 ? eGMapConfiguration.cameraMoveStartedListener : null, ((-269189137) & 67108864) != 0 ? eGMapConfiguration.cameraMoveListener : null, ((-269189137) & 134217728) != 0 ? eGMapConfiguration.cameraMoveEndedListener : null, ((-269189137) & 268435456) != 0 ? eGMapConfiguration.zoomChangeListener : null, ((-269189137) & 536870912) != 0 ? eGMapConfiguration.tiltChangeListener : null, ((-269189137) & 1073741824) != 0 ? eGMapConfiguration.bearingChangeListener : null, ((-269189137) & Integer.MIN_VALUE) != 0 ? eGMapConfiguration.centerChangeListener : null, (407 & 1) != 0 ? eGMapConfiguration.mapLifecycleEventListener : null, (407 & 2) != 0 ? eGMapConfiguration.externalActionProvider : null, (407 & 4) != 0 ? eGMapConfiguration.mapLogger : null, (407 & 8) != 0 ? eGMapConfiguration._placeFeatureConfiguration : EGMapFeatureConfiguration.copy$default(placeFeatureConfiguration, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, polygonConfiguration2.copy(mapM123597q, mapM123597q2, mapM123597q3, C41077t.m123597q(show, C41076s.m123584f(TuplesKt.m122991a(setM123628d, bool))), C41077t.m123597q(polygonConfiguration.getClickable(), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d("proximity_polygon"), Boolean.FALSE))), C41077t.m123597q(polygonConfiguration.getGeodesic(), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d("proximity_polygon"), bool))), C41077t.m123597q(polygonConfiguration.getZIndex(), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d("proximity_polygon"), Float.valueOf(0.0f))))), Settings.DEFAULT_INITIAL_WINDOW_SIZE, null), (407 & 16) != 0 ? eGMapConfiguration._propertyFeatureConfiguration : null, (407 & 32) != 0 ? eGMapConfiguration._gesturesConfiguration : null, (407 & 64) != 0 ? eGMapConfiguration._styleConfiguration : null, (407 & 128) != 0 ? eGMapConfiguration._routesConfiguration : null, (407 & 256) != 0 ? eGMapConfiguration._tileServerConfiguration : null);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    @org.jetbrains.annotations.NotNull
    /* renamed from: e */
    public static final gr1.ProximityData m97251e(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> r28) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hr1.C32768i.m97251e(java.util.Map):gr1.p");
    }

    /* renamed from: f */
    public static final EGMapPolygon m97252f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            String lowerCase = String.valueOf(C70116k.m218806j(AbstractC70099b.INSTANCE.m218743g(str)).get("type")).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.m130301U(lowerCase, "multipolygon", false, 2, null)) {
                AbstractC70099b abstractC70099bM97253g = m97253g();
                abstractC70099bM97253g.getSerializersModule();
                return ((GeoJsonMultiPolygon) abstractC70099bM97253g.mo175548b(GeoJsonMultiPolygon.INSTANCE.serializer(), str)).m97230b();
            }
            AbstractC70099b abstractC70099bM97253g2 = m97253g();
            abstractC70099bM97253g2.getSerializersModule();
            return ((GeoJsonPolygon) abstractC70099bM97253g2.mo175548b(GeoJsonPolygon.INSTANCE.serializer(), str)).m97235b();
        } catch (SerializationException | IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: g */
    public static final AbstractC70099b m97253g() {
        return (AbstractC70099b) f123369a.getValue();
    }

    /* renamed from: h */
    public static final AbstractC70099b m97254h() {
        return C70127v.m218836b(null, new Function1() { // from class: hr1.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C32768i.m97255i((C70105e) obj);
            }
        }, 1, null);
    }

    /* renamed from: i */
    public static final Unit m97255i(C70105e Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m218767e(true);
        Json.m218766d(true);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final C30610u m97256j(@NotNull List<Pair<String, String>> tnlFields, C2749h3 c2749h3, InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, @NotNull Function1<? super MapStates.CameraState, Unit> requestNewCamera, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Function0<Unit> function02;
        Intrinsics.checkNotNullParameter(tnlFields, "tnlFields");
        Intrinsics.checkNotNullParameter(requestNewCamera, "requestNewCamera");
        interfaceC3048a.mo12271u(-718303363);
        C2749h3 c2749h32 = (i15 & 2) != 0 ? null : c2749h3;
        if ((i15 & 4) != 0) {
            interfaceC74590v = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        }
        InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
        if ((i15 & 32) != 0) {
            interfaceC3048a.mo12271u(1072271881);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hr1.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32768i.m97257k();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            function02 = (Function0) objMo12199O;
        } else {
            function02 = function0;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-718303363, i14, -1, "com.eg.shareduicomponents.common.map.proximity.util.rememberProximityState (ProximityUtils.kt:148)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O2 == companion.m12453a()) {
            C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O2 = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
        interfaceC3048a.mo12271u(1072277732);
        boolean zMo12268t = interfaceC3048a.mo12268t(tnlFields);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O3 == companion.m12453a()) {
            List<Pair<String, String>> list = tnlFields;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Pair pairM122991a = TuplesKt.m122991a(pair.m122970e(), pair.m122971f());
                linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
            }
            C30610u c30610u = linkedHashMap.keySet().containsAll(EnumC32764e.INSTANCE.m97246a()) ? new C30610u(m97251e(linkedHashMap), coroutineScope, requestNewCamera, function02, c2749h32, interfaceC74590v2, dynamicMapEventMetadata, interfaceC42755d, context) : null;
            interfaceC3048a.mo12187I(c30610u);
            objMo12199O3 = c30610u;
        }
        C30610u c30610u2 = (C30610u) objMo12199O3;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c30610u2;
    }

    /* renamed from: k */
    public static final Unit m97257k() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073 A[RETURN] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.expedia.android.maps.compose.MapStates.CameraState.CameraBounds m97258l(@org.jetbrains.annotations.NotNull com.expedia.android.maps.api.MapFeature r9) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.expedia.android.maps.api.EGMapPolygon r9 = r9.getPolygon()
            boolean r0 = r9 instanceof com.expedia.android.maps.api.EGMapPolygon.Polygon
            r1 = 0
            if (r0 == 0) goto L22
            com.expedia.android.maps.api.Bounds$Companion r0 = com.expedia.android.maps.api.Bounds.INSTANCE
            com.expedia.android.maps.api.EGMapPolygon$Polygon r9 = (com.expedia.android.maps.api.EGMapPolygon.Polygon) r9
            java.util.List r9 = r9.getPoints()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.List r9 = kotlin.collections.C41064g.m123538A(r9)
            com.expedia.android.maps.api.Bounds r9 = r0.fromLatLngList(r9)
        L20:
            r3 = r9
            goto L65
        L22:
            boolean r0 = r9 instanceof com.expedia.android.maps.api.EGMapPolygon.MultiPolygon
            if (r0 == 0) goto L62
            com.expedia.android.maps.api.Bounds$Companion r0 = com.expedia.android.maps.api.Bounds.INSTANCE
            com.expedia.android.maps.api.EGMapPolygon$MultiPolygon r9 = (com.expedia.android.maps.api.EGMapPolygon.MultiPolygon) r9
            java.util.List r9 = r9.getPolygons()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.C41064g.m123540y(r9, r3)
            r2.<init>(r3)
            java.util.Iterator r9 = r9.iterator()
        L3f:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L59
            java.lang.Object r3 = r9.next()
            com.expedia.android.maps.api.EGMapPolygon$Polygon r3 = (com.expedia.android.maps.api.EGMapPolygon.Polygon) r3
            java.util.List r3 = r3.getPoints()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r3 = kotlin.collections.C41064g.m123538A(r3)
            r2.add(r3)
            goto L3f
        L59:
            java.util.List r9 = kotlin.collections.C41064g.m123538A(r2)
            com.expedia.android.maps.api.Bounds r9 = r0.fromLatLngList(r9)
            goto L20
        L62:
            if (r9 != 0) goto L74
            r3 = r1
        L65:
            if (r3 == 0) goto L73
            com.expedia.android.maps.compose.MapStates$CameraState$CameraBounds r2 = new com.expedia.android.maps.compose.MapStates$CameraState$CameraBounds
            r7 = 14
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
        L73:
            return r1
        L74:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: hr1.C32768i.m97258l(com.expedia.android.maps.api.MapFeature):com.expedia.android.maps.compose.MapStates$CameraState$CameraBounds");
    }

    @NotNull
    /* renamed from: m */
    public static final Pair<List<MapFeature>, List<MapFeature>> m97259m(@NotNull ProximityData proximityData) {
        Intrinsics.checkNotNullParameter(proximityData, "<this>");
        List<String> listM91365w = proximityData.m91365w();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM91365w.iterator();
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            EGMapPolygon eGMapPolygonM97252f = m97252f((String) next);
            MapFeature mapFeature = eGMapPolygonM97252f != null ? new MapFeature("walkPolygon" + i15, null, eGMapPolygonM97252f, null, C41080w.m123628d("proximity_polygon"), MapFeature.Type.PLACE, null, null, null, false, 968, null) : null;
            if (mapFeature != null) {
                arrayList.add(mapFeature);
            }
            i15 = i16;
        }
        List<String> listM91350h = proximityData.m91350h();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM91350h) {
            int i17 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            EGMapPolygon eGMapPolygonM97252f2 = m97252f((String) obj);
            MapFeature mapFeature2 = eGMapPolygonM97252f2 != null ? new MapFeature("drivePolygon" + i14, null, eGMapPolygonM97252f2, null, C41080w.m123628d("proximity_polygon"), MapFeature.Type.PLACE, null, null, null, false, 968, null) : null;
            if (mapFeature2 != null) {
                arrayList2.add(mapFeature2);
            }
            i14 = i17;
        }
        return TuplesKt.m122991a(arrayList, arrayList2);
    }
}
