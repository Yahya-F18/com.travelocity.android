package sb2;

import android.content.Context;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.EGMapLogger;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ir1.EnumC35430a;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import tz2.InterfaceC74589u;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: LodgingPDPEGMapConfiguration.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001d\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010 \u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001b0\u0019H\u0002¢\u0006\u0004\b \u0010\u001eJ!\u0010\"\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a\u0012\u0004\u0012\u00020!0\u0019H\u0002¢\u0006\u0004\b\"\u0010\u001eJ\u0019\u0010#\u001a\u00020\u00162\b\b\u0002\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010$J1\u0010%\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u00192\b\b\u0002\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J'\u0010'\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001b0\u0019H\u0002¢\u0006\u0004\b'\u0010\u001eJ!\u0010(\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a\u0012\u0004\u0012\u00020!0\u0019H\u0002¢\u0006\u0004\b(\u0010\u001eJ-\u0010+\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0)0\u0019H\u0002¢\u0006\u0004\b+\u0010\u001eJ\u0017\u0010,\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lsb2/e;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ltz2/u;", "telemetryProvider", "Lcom/expedia/android/maps/api/MarkerFactory;", "markerFactory", "", "isCameraMovesAnimated", "isMapOpenedOnSRP", "Lkotlin/Function1;", "", "", "onMapFeatureClickListener", "Lkotlin/Function0;", "onMapClickListener", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "e", "(Landroid/content/Context;Ltz2/u;Lcom/expedia/android/maps/api/MarkerFactory;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "i", "()Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "", "", "", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnSelect;", "h", "()Ljava/util/Map;", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnDeselect;", "g", "", "j", "m", "(Z)Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "l", "(Z)Ljava/util/Map;", "k", "o", "Lkotlin/Pair;", "", "n", "p", "(Landroid/content/Context;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sb2.e */
/* loaded from: classes19.dex */
public final class C68174e {

    /* renamed from: a */
    @NotNull
    public static final C68174e f272700a = new C68174e();

    /* compiled from: LodgingPDPEGMapConfiguration.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lsb2/e$a;", "Lcom/expedia/android/maps/api/EGMapLogger;", "Ltz2/u;", "telemetryProvider", "<init>", "(Ltz2/u;)V", "", GrowthMobileProviderImpl.MESSAGE, "", "eventData", "", "log", "(Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sb2.e$a */
    public static final class a implements EGMapLogger {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC74589u telemetryProvider;

        public a(@NotNull InterfaceC74589u telemetryProvider) {
            Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
            this.telemetryProvider = telemetryProvider;
        }

        @Override // com.expedia.android.maps.api.EGMapLogger
        public void log(@NotNull String message, Map<String, String> eventData) {
            Intrinsics.checkNotNullParameter(message, "message");
            if (eventData != null) {
                InterfaceC74589u.a.m234666c(this.telemetryProvider, new SystemEvent("EGMapMemoryEvent", EnumC86408b.f356599d), eventData, null, null, 12, null);
            }
        }
    }

    /* renamed from: c */
    public static final void m213886c(Function0 function0, EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
    }

    /* renamed from: d */
    public static final void m213887d(Function1 function1, MapFeature it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it.getId());
    }

    /* renamed from: f */
    public static /* synthetic */ EGMapConfiguration m213888f(C68174e c68174e, Context context, InterfaceC74589u interfaceC74589u, MarkerFactory markerFactory, boolean z14, boolean z15, Function1 function1, Function0 function0, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        if ((i14 & 16) != 0) {
            z15 = false;
        }
        return c68174e.m213889e(context, interfaceC74589u, markerFactory, z14, z15, function1, function0);
    }

    @NotNull
    /* renamed from: e */
    public final EGMapConfiguration m213889e(@NotNull Context context, @NotNull InterfaceC74589u telemetryProvider, MarkerFactory markerFactory, boolean isCameraMovesAnimated, boolean isMapOpenedOnSRP, @NotNull final Function1<? super String, Unit> onMapFeatureClickListener, @NotNull final Function0<Unit> onMapClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(onMapFeatureClickListener, "onMapFeatureClickListener");
        Intrinsics.checkNotNullParameter(onMapClickListener, "onMapClickListener");
        a aVar = new a(telemetryProvider);
        EGMapClickedListener eGMapClickedListener = new EGMapClickedListener() { // from class: sb2.c
            @Override // com.expedia.android.maps.api.EGMapClickedListener
            public final void onMapClick(EGLatLng eGLatLng) {
                C68174e.m213886c(onMapClickListener, eGLatLng);
            }
        };
        Set setM123628d = C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED);
        EGMapFeatureClickedListener eGMapFeatureClickedListener = new EGMapFeatureClickedListener() { // from class: sb2.d
            @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
            public final void onMapFeatureClick(MapFeature mapFeature) {
                C68174e.m213887d(onMapFeatureClickListener, mapFeature);
            }
        };
        EGMapFeatureConfiguration eGMapFeatureConfigurationM213892i = m213892i();
        EGMapStyleConfiguration eGMapStyleConfiguration = new EGMapStyleConfiguration(false, false, false, m213899p(context), false, null, null, null, null, null, 1014, null);
        return new EGMapConfiguration(15.0f, null, null, false, isCameraMovesAnimated, 0, 0, 0, 0, 0, 0, 10.0f, 0.0f, 0, null, markerFactory, setM123628d, null, null, eGMapFeatureClickedListener, null, eGMapClickedListener, null, null, null, null, null, null, null, null, null, null, null, null, aVar, eGMapFeatureConfigurationM213892i, m213896m(isMapOpenedOnSRP), new EGMapGesturesConfiguration(false, false, false, false, 11, null), eGMapStyleConfiguration, null, null, -2721818, 387, null);
    }

    /* renamed from: g */
    public final Map<Set<String>, List<MapIdentifiable.ActionOnDeselect>> m213890g() {
        Set setM123628d = C41080w.m123628d(EnumC35430a.f135354o.getValue());
        MapIdentifiable.ActionOnDeselect actionOnDeselect = MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT;
        return C41077t.m123594n(TuplesKt.m122991a(setM123628d, C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135337D.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135336C.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135363x.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135355p.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135347h.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135353n.getValue()), C41062e.m123518e(actionOnDeselect)));
    }

    /* renamed from: h */
    public final Map<Set<String>, List<MapIdentifiable.ActionOnSelect>> m213891h() {
        Set setM123628d = C41080w.m123628d(EnumC35430a.f135354o.getValue());
        MapIdentifiable.ActionOnSelect actionOnSelect = MapIdentifiable.ActionOnSelect.HIGHLIGHT;
        return C41077t.m123594n(TuplesKt.m122991a(setM123628d, C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135337D.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135336C.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135363x.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135347h.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135353n.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135355p.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnSelect.UNKNOWN)));
    }

    /* renamed from: i */
    public final EGMapFeatureConfiguration m213892i() {
        Map<Set<String>, List<MapIdentifiable.ActionOnSelect>> mapM213891h = m213891h();
        Map<Set<String>, List<MapIdentifiable.ActionOnDeselect>> mapM213890g = m213890g();
        Map<Set<String>, Integer> mapM213893j = m213893j();
        Map mapM123594n = C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(MapIdentifiable.HIGHLIGHTED_LABEL), Float.valueOf(20.0f)), TuplesKt.m122991a(C41080w.m123628d(MapIdentifiable.Status.Available.INSTANCE.getLabel()), Float.valueOf(10.0f)));
        Set setM123628d = C41080w.m123628d(EnumC35430a.f135354o.getValue());
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(0.5f);
        Pair pairM122991a = TuplesKt.m122991a(setM123628d, new Pair(fValueOf, fValueOf2));
        Pair pairM122991a2 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135337D.getValue()), new Pair(fValueOf, fValueOf2));
        Pair pairM122991a3 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135336C.getValue()), new Pair(fValueOf, fValueOf2));
        Pair pairM122991a4 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135347h.getValue()), new Pair(fValueOf, fValueOf2));
        Set setM123628d2 = C41080w.m123628d(EnumC35430a.f135363x.getValue());
        Float fValueOf3 = Float.valueOf(0.75f);
        return new EGMapFeatureConfiguration(null, null, mapM213891h, mapM213890g, null, mapM123594n, C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, TuplesKt.m122991a(setM123628d2, new Pair(fValueOf, fValueOf3)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135353n.getValue()), new Pair(fValueOf, fValueOf3)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135355p.getValue()), new Pair(fValueOf, fValueOf3))), null, null, null, null, null, null, mapM213893j, null, null, null, 122771, null);
    }

    /* renamed from: j */
    public final Map<Set<String>, Integer> m213893j() {
        Pair pairM122991a = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135363x.getValue()), 3);
        Pair pairM122991a2 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135355p.getValue()), 3);
        EnumC35430a enumC35430a = EnumC35430a.f135354o;
        Pair pairM122991a3 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), 3);
        EnumC35430a enumC35430a2 = EnumC35430a.f135337D;
        Pair pairM122991a4 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), 3);
        EnumC35430a enumC35430a3 = EnumC35430a.f135336C;
        Pair pairM122991a5 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), 3);
        String value = enumC35430a.getValue();
        EnumC35430a enumC35430a4 = EnumC35430a.f135352m;
        Pair pairM122991a6 = TuplesKt.m122991a(C41081x.m123634j(value, enumC35430a4.getValue()), 3);
        Pair pairM122991a7 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a2.getValue(), enumC35430a4.getValue()), 3);
        Pair pairM122991a8 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a3.getValue(), enumC35430a4.getValue()), 3);
        Pair pairM122991a9 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a.getValue()), 3);
        Pair pairM122991a10 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a2.getValue()), 3);
        Pair pairM122991a11 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a3.getValue()), 3);
        Pair pairM122991a12 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135347h.getValue()), 3);
        Pair pairM122991a13 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135353n.getValue()), 3);
        EnumC35430a enumC35430a5 = EnumC35430a.f135359t;
        return C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, pairM122991a7, pairM122991a8, pairM122991a9, pairM122991a10, pairM122991a11, pairM122991a12, pairM122991a13, TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a.getValue(), enumC35430a5.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a2.getValue(), enumC35430a5.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a3.getValue(), enumC35430a5.getValue()), 3));
    }

    /* renamed from: k */
    public final Map<Set<String>, List<MapIdentifiable.ActionOnDeselect>> m213894k() {
        Set setM123628d = C41080w.m123628d(EnumC35430a.f135354o.getValue());
        MapIdentifiable.ActionOnDeselect actionOnDeselect = MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT;
        return C41077t.m123594n(TuplesKt.m122991a(setM123628d, C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135337D.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135336C.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135363x.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135355p.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135347h.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135353n.getValue()), C41062e.m123518e(actionOnDeselect)));
    }

    /* renamed from: l */
    public final Map<Set<String>, List<MapIdentifiable.ActionOnSelect>> m213895l(boolean isMapOpenedOnSRP) {
        Pair pairM122991a = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135354o.getValue()), isMapOpenedOnSRP ? C41063f.m123527n() : C41062e.m123518e(MapIdentifiable.ActionOnSelect.HIGHLIGHT));
        Set setM123628d = C41080w.m123628d(EnumC35430a.f135337D.getValue());
        MapIdentifiable.ActionOnSelect actionOnSelect = MapIdentifiable.ActionOnSelect.HIGHLIGHT;
        return C41077t.m123594n(pairM122991a, TuplesKt.m122991a(setM123628d, C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135336C.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135363x.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135355p.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnSelect.UNKNOWN)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135347h.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135353n.getValue()), C41062e.m123518e(actionOnSelect)));
    }

    /* renamed from: m */
    public final EGMapFeatureConfiguration m213896m(boolean isMapOpenedOnSRP) {
        return new EGMapFeatureConfiguration(null, null, m213895l(isMapOpenedOnSRP), m213894k(), null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(MapIdentifiable.HIGHLIGHTED_LABEL), Float.valueOf(20.0f)), TuplesKt.m122991a(C41080w.m123628d(MapIdentifiable.Status.Available.INSTANCE.getLabel()), Float.valueOf(10.0f))), m213897n(), null, null, null, C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), Double.valueOf(500.0d))), null, null, m213898o(), null, null, null, 121747, null);
    }

    /* renamed from: n */
    public final Map<Set<String>, Pair<Float, Float>> m213897n() {
        EnumC35430a enumC35430a = EnumC35430a.f135354o;
        Set setM123628d = C41080w.m123628d(enumC35430a.getValue());
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(0.5f);
        Pair pairM122991a = TuplesKt.m122991a(setM123628d, new Pair(fValueOf, fValueOf2));
        EnumC35430a enumC35430a2 = EnumC35430a.f135337D;
        Pair pairM122991a2 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), new Pair(fValueOf, fValueOf2));
        EnumC35430a enumC35430a3 = EnumC35430a.f135336C;
        Pair pairM122991a3 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), new Pair(fValueOf, fValueOf2));
        EnumC35430a enumC35430a4 = EnumC35430a.f135352m;
        Pair pairM122991a4 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a.getValue()), new Pair(fValueOf, fValueOf2));
        Pair pairM122991a5 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a2.getValue()), new Pair(fValueOf, fValueOf2));
        Pair pairM122991a6 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a3.getValue()), new Pair(fValueOf, fValueOf2));
        Pair pairM122991a7 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135347h.getValue()), new Pair(fValueOf, fValueOf2));
        Set setM123628d2 = C41080w.m123628d(EnumC35430a.f135363x.getValue());
        Float fValueOf3 = Float.valueOf(0.75f);
        Pair pairM122991a8 = TuplesKt.m122991a(setM123628d2, new Pair(fValueOf, fValueOf3));
        Pair pairM122991a9 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135353n.getValue()), new Pair(fValueOf, fValueOf3));
        Pair pairM122991a10 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135355p.getValue()), new Pair(fValueOf, fValueOf3));
        String value = enumC35430a4.getValue();
        String value2 = enumC35430a.getValue();
        EnumC35430a enumC35430a5 = EnumC35430a.f135359t;
        return C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, pairM122991a7, pairM122991a8, pairM122991a9, pairM122991a10, TuplesKt.m122991a(C41081x.m123634j(value, value2, enumC35430a5.getValue()), new Pair(fValueOf2, fValueOf2)), TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a2.getValue(), enumC35430a5.getValue()), new Pair(fValueOf2, fValueOf2)), TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a3.getValue(), enumC35430a5.getValue()), new Pair(fValueOf2, fValueOf2)));
    }

    /* renamed from: o */
    public final Map<Set<String>, Integer> m213898o() {
        Pair pairM122991a = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135363x.getValue()), 3);
        Pair pairM122991a2 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135355p.getValue()), 3);
        EnumC35430a enumC35430a = EnumC35430a.f135354o;
        Pair pairM122991a3 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), 3);
        EnumC35430a enumC35430a2 = EnumC35430a.f135337D;
        Pair pairM122991a4 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), 3);
        EnumC35430a enumC35430a3 = EnumC35430a.f135336C;
        Pair pairM122991a5 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), 3);
        EnumC35430a enumC35430a4 = EnumC35430a.f135352m;
        Pair pairM122991a6 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a.getValue()), 3);
        Pair pairM122991a7 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a2.getValue()), 3);
        Pair pairM122991a8 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a3.getValue()), 3);
        Pair pairM122991a9 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135347h.getValue()), 3);
        Pair pairM122991a10 = TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135353n.getValue()), 3);
        EnumC35430a enumC35430a5 = EnumC35430a.f135359t;
        return C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, pairM122991a7, pairM122991a8, pairM122991a9, pairM122991a10, TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a.getValue(), enumC35430a5.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a2.getValue(), enumC35430a5.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a3.getValue(), enumC35430a5.getValue()), 3));
    }

    /* renamed from: p */
    public final boolean m213899p(Context context) {
        return C0149a.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || C0149a.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }
}
