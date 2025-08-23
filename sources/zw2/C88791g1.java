package zw2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ir1.EnumC35430a;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu2.AbstractC53214a;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;
import zw2.C88791g1;

/* compiled from: TripsStaticMapView.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u000e0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0013\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0010\u001a'\u0010\u0015\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0010\u001a!\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00160\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0010\" \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u001a\u0010#\u001a\u00020\u000e8\u0000X\u0080D¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006(²\u0006\f\u0010%\u001a\u00020$8\nX\u008a\u0084\u0002²\u0006\f\u0010'\u001a\u00020&8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lzw2/d;", "viewModel", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "fullScreenMapConfig", "", "e", "(Lzw2/d;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/android/maps/api/MarkerFactory;", "markerFactory", "m", "(Lcom/expedia/android/maps/api/MarkerFactory;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "", "", "", "", "t", "()Ljava/util/Map;", "", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnSelect;", "s", "Lcom/expedia/android/maps/api/MapIdentifiable$ActionOnDeselect;", "r", "", "q", "Ln0/i1;", "Lzw2/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "p", "()Ln0/i1;", "tripCardDetail", "b", "I", "getCAMERA_PADDING", "()I", "CAMERA_PADDING", "Lzw2/x;", "mapData", "", "showDialog", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zw2.g1 */
/* loaded from: classes2.dex */
public final class C88791g1 {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC53449i1<TripMapCard> f367191a = C53513x2.m167685f(new TripMapCard(null), null, 2, null);

    /* renamed from: b */
    public static final int f367192b = 64;

    /* compiled from: TripsStaticMapView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripsMap.TripsStaticMapViewKt$FullScreenMapDialog$1$1", m123675f = "TripsStaticMapView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zw2.g1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f367193d;

        /* renamed from: e */
        public final /* synthetic */ C20520z f367194e;

        /* renamed from: f */
        public final /* synthetic */ FullScreenDialogData f367195f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f367196g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C20520z c20520z, FullScreenDialogData fullScreenDialogData, InterfaceC53426d3<Boolean> interfaceC53426d3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f367194e = c20520z;
            this.f367195f = fullScreenDialogData;
            this.f367196g = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f367194e, this.f367195f, this.f367196g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f367193d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C88791g1.m279034g(this.f367196g)) {
                this.f367194e.m59848h(this.f367195f);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsStaticMapView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zw2.g1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGMapConfiguration f367197d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f367198e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<TripsFullScreenMapData> f367199f;

        public b(EGMapConfiguration eGMapConfiguration, Function0<Unit> function0, InterfaceC53426d3<TripsFullScreenMapData> interfaceC53426d3) {
            this.f367197d = eGMapConfiguration;
            this.f367198e = function0;
            this.f367199f = interfaceC53426d3;
        }

        /* renamed from: h */
        public static final Unit m279049h(Function0 function0, AbstractC53214a.a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m279050g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1363531475, i14, -1, "com.eg.shareduicomponents.trips.tripsMap.FullScreenMapDialog.<anonymous> (TripsStaticMapView.kt:40)");
            }
            Resources resources = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
            TripsFullScreenMapData tripsFullScreenMapDataM279033f = C88791g1.m279033f(this.f367199f);
            Intrinsics.m123812g(resources);
            MarkerFactory markerFactoryM279020e = C88789g.m279020e(resources, tripsFullScreenMapDataM279033f, null, 4, null);
            TripsFullScreenMapData tripsFullScreenMapDataM279033f2 = C88791g1.m279033f(this.f367199f);
            EGMapConfiguration eGMapConfigurationM279040m = this.f367197d;
            if (eGMapConfigurationM279040m == null) {
                eGMapConfigurationM279040m = C88791g1.m279040m(markerFactoryM279020e);
            }
            EGMapConfiguration eGMapConfiguration = eGMapConfigurationM279040m;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), "TripsFullScreenMapView");
            interfaceC3048a.mo12271u(1209019095);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f367198e);
            final Function0<Unit> function0 = this.f367198e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zw2.h1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88791g1.b.m279049h(function0, (AbstractC53214a.a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C88806n0.m279106c(tripsFullScreenMapDataM279033f2, eGMapConfiguration, modifierM15206a, (Function1) objMo12199O, C88791g1.m279043p(), interfaceC3048a, 24960, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m279050g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279032e(@org.jetbrains.annotations.NotNull final zw2.C88780d r26, com.expedia.android.maps.api.configuration.EGMapConfiguration r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zw2.C88791g1.m279032e(zw2.d, com.expedia.android.maps.api.configuration.EGMapConfiguration, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final TripsFullScreenMapData m279033f(InterfaceC53426d3<TripsFullScreenMapData> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: g */
    public static final boolean m279034g(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: h */
    public static final Unit m279035h(C88780d c88780d, C20520z c20520z) {
        c88780d.m279012q3();
        c20520z.m59847g();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m279036i(C88780d c88780d, EGMapConfiguration eGMapConfiguration, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279032e(c88780d, eGMapConfiguration, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final EGMapConfiguration m279040m(MarkerFactory markerFactory) {
        return new EGMapConfiguration(12.0f, null, null, true, false, 0, f367192b, 0, 0, 0, 0, 5.0f, 18.0f, 0, null, markerFactory, C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED), null, null, new EGMapFeatureClickedListener() { // from class: zw2.e1
            @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
            public final void onMapFeatureClick(MapFeature mapFeature) {
                C88791g1.m279041n(mapFeature);
            }
        }, null, new EGMapClickedListener() { // from class: zw2.f1
            @Override // com.expedia.android.maps.api.EGMapClickedListener
            public final void onMapClick(EGLatLng eGLatLng) {
                C88791g1.m279042o(eGLatLng);
            }
        }, null, null, null, null, null, null, null, null, null, null, null, null, null, new EGMapFeatureConfiguration(null, null, m279046s(), m279045r(), null, m279044q(), null, null, null, null, null, null, null, m279047t(), null, null, null, 122835, null), new EGMapFeatureConfiguration(null, null, m279046s(), m279045r(), null, m279044q(), null, null, null, null, null, null, null, m279047t(), null, null, null, 122835, null), null, new EGMapStyleConfiguration(false, false, false, false, false, "7cd4dc3ebb1872ab", null, "76182d82a84913d", null, null, 862, null), null, null, -2725978, 423, null);
    }

    /* renamed from: n */
    public static final void m279041n(MapFeature it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f367191a.setValue(new TripMapCard(it));
    }

    /* renamed from: o */
    public static final void m279042o(EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f367191a.setValue(new TripMapCard(null));
    }

    @NotNull
    /* renamed from: p */
    public static final InterfaceC53449i1<TripMapCard> m279043p() {
        return f367191a;
    }

    /* renamed from: q */
    public static final Map<Set<String>, Float> m279044q() {
        String value = EnumC35430a.f135354o.getValue();
        EnumC35430a enumC35430a = EnumC35430a.f135352m;
        Set setM123634j = C41081x.m123634j(value, enumC35430a.getValue());
        Float fValueOf = Float.valueOf(20.0f);
        Pair pairM122991a = TuplesKt.m122991a(setM123634j, fValueOf);
        EnumC35430a enumC35430a2 = EnumC35430a.f135355p;
        Pair pairM122991a2 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a2.getValue(), enumC35430a.getValue()), fValueOf);
        Pair pairM122991a3 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a2.getValue(), enumC35430a.getValue()), fValueOf);
        Pair pairM122991a4 = TuplesKt.m122991a(C41081x.m123634j(EnumC35430a.f135346g.getValue(), enumC35430a.getValue()), fValueOf);
        EnumC35430a enumC35430a3 = EnumC35430a.f135353n;
        Pair pairM122991a5 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a3.getValue(), enumC35430a.getValue()), fValueOf);
        Pair pairM122991a6 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a3.getValue(), enumC35430a.getValue()), fValueOf);
        EnumC35430a enumC35430a4 = EnumC35430a.f135347h;
        return C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a.getValue()), fValueOf), TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a.getValue()), fValueOf), TuplesKt.m122991a(C41081x.m123634j(EnumC35430a.f135349j.getValue(), enumC35430a.getValue()), fValueOf));
    }

    /* renamed from: r */
    public static final Map<Set<String>, List<MapIdentifiable.ActionOnDeselect>> m279045r() {
        Set setM123628d = C41080w.m123628d(EnumC35430a.f135354o.getValue());
        MapIdentifiable.ActionOnDeselect actionOnDeselect = MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT;
        return C41077t.m123594n(TuplesKt.m122991a(setM123628d, C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135363x.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135355p.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135346g.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135347h.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135350k.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135349j.getValue()), C41062e.m123518e(actionOnDeselect)));
    }

    /* renamed from: s */
    public static final Map<Set<String>, List<MapIdentifiable.ActionOnSelect>> m279046s() {
        Set setM123628d = C41080w.m123628d(EnumC35430a.f135354o.getValue());
        MapIdentifiable.ActionOnSelect actionOnSelect = MapIdentifiable.ActionOnSelect.HIGHLIGHT;
        return C41077t.m123594n(TuplesKt.m122991a(setM123628d, C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135363x.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135355p.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135346g.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135347h.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135350k.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135349j.getValue()), C41062e.m123518e(actionOnSelect)));
    }

    /* renamed from: t */
    public static final Map<Set<String>, Integer> m279047t() {
        EnumC35430a enumC35430a = EnumC35430a.f135363x;
        Pair pairM122991a = TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), 3);
        EnumC35430a enumC35430a2 = EnumC35430a.f135355p;
        Pair pairM122991a2 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), 3);
        EnumC35430a enumC35430a3 = EnumC35430a.f135354o;
        Pair pairM122991a3 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), 3);
        EnumC35430a enumC35430a4 = EnumC35430a.f135346g;
        Pair pairM122991a4 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), 3);
        EnumC35430a enumC35430a5 = EnumC35430a.f135353n;
        Pair pairM122991a5 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), 3);
        EnumC35430a enumC35430a6 = EnumC35430a.f135347h;
        Pair pairM122991a6 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), 3);
        EnumC35430a enumC35430a7 = EnumC35430a.f135349j;
        Pair pairM122991a7 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a7.getValue()), 3);
        String value = enumC35430a5.getValue();
        EnumC35430a enumC35430a8 = EnumC35430a.f135365z;
        Pair pairM122991a8 = TuplesKt.m122991a(C41081x.m123634j(value, enumC35430a8.getValue()), 3);
        Pair pairM122991a9 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a6.getValue(), enumC35430a8.getValue()), 3);
        Pair pairM122991a10 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a8.getValue()), 3);
        Pair pairM122991a11 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a.getValue(), enumC35430a8.getValue()), 3);
        Pair pairM122991a12 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a3.getValue(), enumC35430a8.getValue()), 3);
        Pair pairM122991a13 = TuplesKt.m122991a(C41081x.m123634j(enumC35430a7.getValue(), enumC35430a8.getValue()), 3);
        String value2 = enumC35430a2.getValue();
        EnumC35430a enumC35430a9 = EnumC35430a.f135352m;
        return C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, pairM122991a6, pairM122991a7, pairM122991a8, pairM122991a9, pairM122991a10, pairM122991a11, pairM122991a12, pairM122991a13, TuplesKt.m122991a(C41081x.m123634j(value2, enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a3.getValue(), enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a5.getValue(), enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a6.getValue(), enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a2.getValue(), enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a7.getValue(), enumC35430a9.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a3.getValue(), enumC35430a9.getValue(), enumC35430a8.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a4.getValue(), enumC35430a9.getValue(), enumC35430a8.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a6.getValue(), enumC35430a9.getValue(), enumC35430a8.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a7.getValue(), enumC35430a9.getValue(), enumC35430a8.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a2.getValue(), enumC35430a9.getValue(), enumC35430a8.getValue()), 3), TuplesKt.m122991a(C41081x.m123634j(enumC35430a.getValue(), enumC35430a9.getValue(), enumC35430a8.getValue()), 3));
    }
}
