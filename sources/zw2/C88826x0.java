package zw2;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd0.TripMapResponse;
import bd0.TripUIStaticMap;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapExternalActionProvider;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.api.delegate.EGMapExternalActionsDelegate;
import com.expedia.android.maps.extensions.style.MapThemeConfig;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import du3.C23268a;
import ir1.EnumC35430a;
import iz2.InterfaceC35841c;
import java.util.Map;
import java.util.Set;
import ke.EgdsBasicMap;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http.StatusLine;
import org.jetbrains.annotations.NotNull;
import tv2.C74233d0;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import yq1.DynamicMapData;
import yq1.DynamicMapMarkers;
import zc0.SharedUIAndroid_TabletTripMapQuery;
import zw2.TripsFullScreenMapData;

/* compiled from: TripsFullScreenTabletMapView.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aC\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a7\u0010!\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\f\b\u0002\u0010\u001d\u001a\u00060\u001bj\u0002`\u001c2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\n0\u001e¢\u0006\u0004\b!\u0010\"\"$\u0010)\u001a\u0004\u0018\u00010\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(\" \u00100\u001a\b\u0012\u0004\u0012\u00020+0*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00063²\u0006\u000e\u00101\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00102\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lzc0/a$b;", "state", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "configuration", "Liz2/c;", "forceRefresh", "", "l", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Liz2/c;Landroidx/compose/runtime/a;II)V", "Lzw2/x;", "tripsMapData", "i", "(Landroidx/compose/ui/Modifier;Lzw2/x;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Landroidx/compose/runtime/a;II)V", "Lzc0/a$c;", "fragments", "t", "(Lzc0/a$c;)Lzw2/x;", "Lke/n0;", "Lyq1/a;", "z", "(Lke/n0;)Lyq1/a;", "Lcom/expedia/android/maps/api/MarkerFactory;", "markerFactory", "", "Lcom/expedia/android/maps/api/ZoomLevel;", "zoomLevel", "Lkotlin/Function1;", "Lcom/expedia/android/maps/api/delegate/EGMapExternalActionsDelegate;", "actionsDelegate", "u", "(Lcom/expedia/android/maps/api/MarkerFactory;FLkotlin/jvm/functions/Function1;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/android/maps/api/delegate/EGMapExternalActionsDelegate;", "getDelegate", "()Lcom/expedia/android/maps/api/delegate/EGMapExternalActionsDelegate;", "setDelegate", "(Lcom/expedia/android/maps/api/delegate/EGMapExternalActionsDelegate;)V", "delegate", "Ln0/i1;", "Lzw2/j;", "b", "Ln0/i1;", "y", "()Ln0/i1;", "tripTabletCardDetail", "mapData", "defaultZoomLevel", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zw2.x0 */
/* loaded from: classes2.dex */
public final class C88826x0 {

    /* renamed from: a */
    public static EGMapExternalActionsDelegate f367364a;

    /* renamed from: b */
    @NotNull
    public static final InterfaceC53449i1<TripMapCard> f367365b = C53513x2.m167685f(new TripMapCard(null), null, 2, null);

    /* compiled from: TripsFullScreenTabletMapView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zw2.x0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2021k f367366d;

        /* renamed from: e */
        public final /* synthetic */ TripsFullScreenMapData f367367e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f367368f;

        public a(InterfaceC2021k interfaceC2021k, TripsFullScreenMapData tripsFullScreenMapData, InterfaceC74590v interfaceC74590v) {
            this.f367366d = interfaceC2021k;
            this.f367367e = tripsFullScreenMapData;
            this.f367368f = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m279184a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1246166621, i14, -1, "com.eg.shareduicomponents.trips.tripsMap.SuccessTripsFullScreenTabletMapView.<anonymous>.<anonymous>.<anonymous> (TripsFullScreenTabletMapView.kt:127)");
            }
            Modifier modifierMo7508d = this.f367366d.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12799b());
            C88800k0.m279098z(this.f367367e.m279150a(), this.f367367e.m279153d(), modifierMo7508d, C88826x0.m279182y().getValue().getMapFeature(), this.f367368f, interfaceC3048a, MapFeature.$stable << 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m279184a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"zw2/x0$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zw2.x0$b */
    public static final class b implements InterfaceC53418c0 {
        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            C88826x0.m279182y().setValue(new TripMapCard(null));
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zw2.x0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f367369d;

        /* renamed from: e */
        public /* synthetic */ Object f367370e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f367371f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f367372g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f367373h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f367374i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f367371f = interfaceC77835d;
            this.f367372g = coroutineContext;
            this.f367373h = function1;
            this.f367374i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f367371f, this.f367372g, this.f367373h, this.f367374i, continuation);
            cVar.f367370e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f367369d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f367370e;
            this.f367371f.subscribe(Reflection.m123839c(C74233d0.class), interfaceC84103o0, this.f367372g, this.f367373h, this.f367374i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279166i(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final zw2.TripsFullScreenMapData r25, com.expedia.android.maps.api.configuration.EGMapConfiguration r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zw2.C88826x0.m279166i(androidx.compose.ui.Modifier, zw2.x, com.expedia.android.maps.api.configuration.EGMapConfiguration, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final InterfaceC53418c0 m279167j(C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new b();
    }

    /* renamed from: k */
    public static final Unit m279168k(Modifier modifier, TripsFullScreenMapData tripsFullScreenMapData, EGMapConfiguration eGMapConfiguration, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279166i(modifier, tripsFullScreenMapData, eGMapConfiguration, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b6  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279169l(androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<zc0.SharedUIAndroid_TabletTripMapQuery.Data>> r23, com.expedia.android.maps.api.configuration.EGMapConfiguration r24, iz2.InterfaceC35841c r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zw2.C88826x0.m279169l(androidx.compose.ui.Modifier, n0.d3, com.expedia.android.maps.api.configuration.EGMapConfiguration, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final TripsFullScreenMapData m279170m(InterfaceC53449i1<TripsFullScreenMapData> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: n */
    public static final Unit m279171n(EGMapExternalActionsDelegate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f367364a = it;
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m279172o(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, EGMapConfiguration eGMapConfiguration, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279169l(modifier, interfaceC53426d3, eGMapConfiguration, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m279173p(InterfaceC53449i1<TripsFullScreenMapData> interfaceC53449i1, TripsFullScreenMapData tripsFullScreenMapData) {
        interfaceC53449i1.setValue(tripsFullScreenMapData);
    }

    /* renamed from: q */
    public static final float m279174q(InterfaceC53429e1 interfaceC53429e1) {
        return interfaceC53429e1.mo12771a();
    }

    /* renamed from: r */
    public static final void m279175r(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
    }

    /* renamed from: s */
    public static final Unit m279176s(InterfaceC35841c interfaceC35841c, C74233d0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final TripsFullScreenMapData m279177t(SharedUIAndroid_TabletTripMapQuery.TripMap tripMap) {
        TripUIStaticMap tripUIStaticMap;
        TripUIStaticMap.OpenMapAction openMapAction;
        TripsFullScreenMapData.Companion companion = TripsFullScreenMapData.INSTANCE;
        TripMapResponse.StaticMap staticMap = tripMap.getTripMapResponse().getStaticMap();
        return companion.m279155b((staticMap == null || (tripUIStaticMap = staticMap.getTripUIStaticMap()) == null || (openMapAction = tripUIStaticMap.getOpenMapAction()) == null) ? null : openMapAction.getTripsUIStaticMapAction());
    }

    @NotNull
    /* renamed from: u */
    public static final EGMapConfiguration m279178u(@NotNull MarkerFactory markerFactory, float f14, @NotNull final Function1<? super EGMapExternalActionsDelegate, Unit> actionsDelegate) {
        Intrinsics.checkNotNullParameter(markerFactory, "markerFactory");
        Intrinsics.checkNotNullParameter(actionsDelegate, "actionsDelegate");
        EGMapExternalActionProvider eGMapExternalActionProvider = new EGMapExternalActionProvider() { // from class: zw2.s0
            @Override // com.expedia.android.maps.api.EGMapExternalActionProvider
            public final void provideActionDelegate(EGMapExternalActionsDelegate eGMapExternalActionsDelegate) {
                C88826x0.m279179v(actionsDelegate, eGMapExternalActionsDelegate);
            }
        };
        Set setM123628d = C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED);
        EGMapFeatureClickedListener eGMapFeatureClickedListener = new EGMapFeatureClickedListener() { // from class: zw2.t0
            @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
            public final void onMapFeatureClick(MapFeature mapFeature) {
                C88826x0.m279180w(mapFeature);
            }
        };
        EGMapClickedListener eGMapClickedListener = new EGMapClickedListener() { // from class: zw2.u0
            @Override // com.expedia.android.maps.api.EGMapClickedListener
            public final void onMapClick(EGLatLng eGLatLng) {
                C88826x0.m279181x(eGLatLng);
            }
        };
        EnumC35430a enumC35430a = EnumC35430a.f135354o;
        Set setM123628d2 = C41080w.m123628d(enumC35430a.getValue());
        MapIdentifiable.ActionOnSelect actionOnSelect = MapIdentifiable.ActionOnSelect.HIGHLIGHT;
        Pair pairM122991a = TuplesKt.m122991a(setM123628d2, C41062e.m123518e(actionOnSelect));
        EnumC35430a enumC35430a2 = EnumC35430a.f135363x;
        Pair pairM122991a2 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), C41062e.m123518e(actionOnSelect));
        EnumC35430a enumC35430a3 = EnumC35430a.f135355p;
        Pair pairM122991a3 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), C41062e.m123518e(actionOnSelect));
        EnumC35430a enumC35430a4 = EnumC35430a.f135346g;
        Pair pairM122991a4 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), C41062e.m123518e(actionOnSelect));
        EnumC35430a enumC35430a5 = EnumC35430a.f135347h;
        Pair pairM122991a5 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), C41062e.m123518e(actionOnSelect));
        EnumC35430a enumC35430a6 = EnumC35430a.f135350k;
        Map mapM123594n = C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, pairM122991a4, pairM122991a5, TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), C41062e.m123518e(actionOnSelect)));
        Set setM123628d3 = C41080w.m123628d(enumC35430a.getValue());
        MapIdentifiable.ActionOnDeselect actionOnDeselect = MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT;
        Map mapM123594n2 = C41077t.m123594n(TuplesKt.m122991a(setM123628d3, C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), C41062e.m123518e(actionOnDeselect)));
        Pair pairM122991a6 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), 3);
        Pair pairM122991a7 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), 3);
        Pair pairM122991a8 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), 3);
        Pair pairM122991a9 = TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), 3);
        EnumC35430a enumC35430a7 = EnumC35430a.f135353n;
        return new EGMapConfiguration(f14, null, null, true, true, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED, 0, 100, 100, 100, 100, 2.0f, 18.0f, 0, null, markerFactory, setM123628d, null, null, eGMapFeatureClickedListener, null, eGMapClickedListener, null, null, null, null, null, null, null, null, null, null, null, eGMapExternalActionProvider, null, new EGMapFeatureConfiguration(null, null, mapM123594n, mapM123594n2, null, null, null, null, null, null, null, null, null, C41077t.m123594n(pairM122991a6, pairM122991a7, pairM122991a8, pairM122991a9, TuplesKt.m122991a(C41080w.m123628d(enumC35430a7.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), 3)), null, null, null, 122867, null), new EGMapFeatureConfiguration(null, null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), C41062e.m123518e(actionOnSelect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), C41062e.m123518e(actionOnSelect))), C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), C41062e.m123518e(actionOnDeselect)), TuplesKt.m122991a(C41080w.m123628d(enumC35430a6.getValue()), C41062e.m123518e(actionOnDeselect))), null, null, null, null, null, null, null, null, null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(enumC35430a2.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a3.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a4.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a7.getValue()), 3), TuplesKt.m122991a(C41080w.m123628d(enumC35430a5.getValue()), 3)), null, null, null, 122867, null), null, new EGMapStyleConfiguration(false, false, false, false, false, "69856582e2cfe6ba", null, "118c6da97bb90846", null, MapThemeConfig.AUTO, 350, null), null, null, -2727866, StatusLine.HTTP_MISDIRECTED_REQUEST, null);
    }

    /* renamed from: v */
    public static final void m279179v(Function1 function1, EGMapExternalActionsDelegate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
    }

    /* renamed from: w */
    public static final void m279180w(MapFeature it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f367365b.setValue(new TripMapCard(it));
    }

    /* renamed from: x */
    public static final void m279181x(EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f367365b.setValue(new TripMapCard(null));
    }

    @NotNull
    /* renamed from: y */
    public static final InterfaceC53449i1<TripMapCard> m279182y() {
        return f367365b;
    }

    /* renamed from: z */
    public static final DynamicMapData m279183z(EgdsBasicMap egdsBasicMap) {
        EgdsBasicMap.Bounds bounds = egdsBasicMap.getBounds();
        EgdsBasicMap.Center center = egdsBasicMap.getCenter();
        Integer zoom = egdsBasicMap.getZoom();
        EgdsBasicMap.Config config = egdsBasicMap.getConfig();
        String label = egdsBasicMap.getLabel();
        return new DynamicMapData(bounds, center, null, egdsBasicMap.getInitialViewport(), zoom, new DynamicMapMarkers(egdsBasicMap.m120770i()), config, label, false, null, 772, null);
    }
}
